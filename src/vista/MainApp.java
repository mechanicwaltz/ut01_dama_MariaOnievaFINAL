package vista;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import modelo.Pista;
import modelo.Reserva;
import modelo.Socio;
import servicio.ClubDeportivo;
import vista.views.*;

/**
 * Aplicación JavaFX principal: crea el servicio `ClubDeportivo`, expone listas observables
 * y construye la interfaz principal con las distintas vistas del sistema.
 * <p>
 * Las listas `obsSocios`, `obsPistas` y `obsReservas` son compartidas entre vistas para
 * mantener la sincronización automática de los componentes UI.
 */
public class MainApp extends Application {

    private static MainApp instance;

    private ClubDeportivo club;
    private BorderPane root;
    private Label status;

    // ObservableLists compartidas para que las vistas se actualicen automáticamente
    private ObservableList<Socio> obsSocios;
    private ObservableList<Pista> obsPistas;
    private ObservableList<Reserva> obsReservas;

    @Override
    public void start(Stage stage) {
        instance = this;
        club = new ClubDeportivo();

        // inicializar listas observables desde el club
        obsSocios = FXCollections.observableArrayList(club.getSocios());
        obsPistas = FXCollections.observableArrayList(club.getPistas());
        obsReservas = FXCollections.observableArrayList(club.getReservas());

        root = new BorderPane();
        root.setTop(buildMenuBar());
        status = new Label("Listo");
        status.setPadding(new Insets(4));
        root.setBottom(status);

        // Vista por defecto con listas observables
        root.setCenter(new DashboardView(obsSocios, obsPistas, obsReservas));

        updateStatus();

        Scene scene = new Scene(root, 960, 640);
        stage.setTitle("Club DAMA Sports");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Devuelve la instancia singleton de la aplicación (útil para que vistas
     * puedan acceder a las ObservableList compartidas y funciones de UI).
     *
     * @return instancia única de MainApp o null si la app aún no ha arrancado
     */
    public static MainApp getInstance() {
        return instance;
    }

    /**
     * Acceso a la lista observable de socios. La lista es la misma compartida
     * con las vistas para que las actualizaciones se propaguen.
     *
     * @return ObservableList de socios (puede ser null antes de start()).
     */
    public ObservableList<Socio> getObsSocios() {
        return obsSocios;
    }

    /**
     * Acceso a la lista observable de pistas.
     *
     * @return ObservableList de pistas (puede ser null antes de start()).
     */
    public ObservableList<Pista> getObsPistas() {
        return obsPistas;
    }

    /**
     * Acceso a la lista observable de reservas.
     *
     * @return ObservableList de reservas (puede ser null antes de start()).
     */
    public ObservableList<Reserva> getObsReservas() {
        return obsReservas;
    }

    /**
     * Refresca el contenido de las ObservableList desde el modelo `club`.
     * Se usa tras operaciones que modifican los datos para sincronizar la UI.
     */
    public void refreshLists() {
        if (obsSocios != null) {
            obsSocios.setAll(club.getSocios());
        }
        if (obsPistas != null) {
            obsPistas.setAll(club.getPistas());
        }
        if (obsReservas != null) {
            obsReservas.setAll(club.getReservas());
        }
    }

    private MenuBar buildMenuBar() {
        MenuBar mb = new MenuBar();

        Menu socios = new Menu("Socios");
        MenuItem altaSocio = new MenuItem("Alta socio");
        altaSocio.setOnAction(e -> root.setCenter(new SocioFormView(club)));
        MenuItem bajaSocio = new MenuItem("Baja socio");
        bajaSocio.setOnAction(e -> root.setCenter(new BajaSocioView(club)));
        socios.getItems().addAll(altaSocio, bajaSocio);

        Menu pistas = new Menu("Pistas");
        MenuItem altaPista = new MenuItem("Alta pista");
        altaPista.setOnAction(e -> root.setCenter(new PistaFormView(club)));
        MenuItem cambiarDisp = new MenuItem("Cambiar disponibilidad");
        cambiarDisp.setOnAction(e -> root.setCenter(new CambiarDisponibilidadView(club)));
        pistas.getItems().addAll(altaPista, cambiarDisp);

        Menu reservas = new Menu("Reservas");
        MenuItem crearReserva = new MenuItem("Crear reserva");
        crearReserva.setOnAction(e -> root.setCenter(new ReservaFormView(club)));
        MenuItem cancelarReserva = new MenuItem("Cancelar reserva");
        cancelarReserva.setOnAction(e -> root.setCenter(new CancelarReservaView(club)));
        reservas.getItems().addAll(crearReserva, cancelarReserva);

        Menu ver = new Menu("Ver");
        MenuItem dashboard = new MenuItem("Dashboard");
        dashboard.setOnAction(e -> root.setCenter(new DashboardView(obsSocios, obsPistas, obsReservas)));
        ver.getItems().addAll(dashboard);

        Menu archivo = new Menu("Archivo");
        MenuItem guardar = new MenuItem("Guardar (binario)");
        guardar.setOnAction(e -> {
            try {
                // Guardar datos usando la estrategia binaria por defecto
                club.saveAllBinary();
                refreshLists();
                updateStatus();
                showInfo("Datos guardados correctamente.");
            } catch (Exception ex) {
                showError("Error guardando: " + ex.getMessage());
            }
        });

        MenuItem guardarTxt = new MenuItem("Guardar (texto)");
        guardarTxt.setOnAction(e -> {
            try {
                club.saveAllText();
                refreshLists();
                updateStatus();
                showInfo("Datos guardados en texto correctamente.");
            } catch (Exception ex) {
                showError("Error guardando texto: " + ex.getMessage());
            }
        });

        MenuItem guardarXml = new MenuItem("Guardar (XML)");
        guardarXml.setOnAction(e -> {
            try {
                club.saveAllXml();
                refreshLists();
                updateStatus();
                showInfo("Datos guardados en XML correctamente.");
            } catch (Exception ex) {
                showError("Error guardando XML: " + ex.getMessage());
            }
        });

        MenuItem recargar = new MenuItem("Recargar datos");
        recargar.setOnAction(e -> {
            try {
                // recrear ClubDeportivo para forzar recarga desde los ficheros
                club = new ClubDeportivo();
                // reinicializar listas observables
                obsSocios.setAll(club.getSocios());
                obsPistas.setAll(club.getPistas());
                obsReservas.setAll(club.getReservas());
                root.setCenter(new DashboardView(obsSocios, obsPistas, obsReservas));
                updateStatus();
                showInfo("Datos recargados correctamente.");
            } catch (Exception ex) {
                showError("Error recargando: " + ex.getMessage());
            }
        });

        MenuItem salir = new MenuItem("Salir");
        salir.setOnAction(e -> {
            try {
                // Guardar antes de salir
                club.saveAllBinary();
            } catch (Exception ignored) {
            }
            Platform.exit();
        });

        archivo.getItems().addAll(guardar, guardarTxt, guardarXml, new SeparatorMenuItem(), recargar, new SeparatorMenuItem(), salir);

        mb.getMenus().addAll(archivo, socios, pistas, reservas, ver);
        return mb;
    }

    /**
     * Actualiza la etiqueta de estado con los recuentos actuales de socios, pistas y reservas.
     * También refresca las listas antes de calcular los conteos para garantizar coherencia.
     */
    public void updateStatus() {
        // refrescar listas antes de calcular los recuentos
        refreshLists();
        int ns = club.getSocios().size();
        int np = club.getPistas().size();
        int nr = club.getReservas().size();
        status.setText(String.format("Socios: %d   Pistas: %d   Reservas: %d", ns, np, nr));
    }

    /**
     * Muestra un diálogo informativo al usuario.
     *
     * @param msg mensaje a mostrar
     */
    public void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    /**
     * Muestra un diálogo de error al usuario.
     *
     * @param msg mensaje de error a mostrar
     */
    public void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Error");
        a.showAndWait();
    }

    @Override
    public void stop() throws Exception {
        try {
            // Guardar datos al detener la aplicación
            club.saveAllBinary();
        } catch (Exception ignored) {
        }
        super.stop();
    }

    /**
     * Punto de entrada de la aplicación.
     *
     * @param args argumentos de línea de comandos (no usados)
     */
    public static void main(String[] args) {
        launch(args);
    }
}
