package vista.views;

import modelo.*;
import servicio.ClubDeportivo;
import vista.MainApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;
import javafx.scene.control.TextFormatter;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Vista para crear reservas. Implementa comprobaciones en UI (formato de precio)
 * y muestra mensajes claros usando las razones devueltas por `ClubDeportivo.validarReserva`.
 */
@SuppressWarnings({"unused","unchecked"})
public class ReservaFormView extends GridPane {
    /**
     * Construye la vista de creación de reservas.
     *
     * @param club servicio de negocio donde se validan y almacenan las reservas
     */
    public ReservaFormView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        TextField id = new TextField();
        ComboBox<Socio> idSocio = new ComboBox<>();
        ComboBox<Pista> idPista = new ComboBox<>();
        DatePicker fecha = new DatePicker(LocalDate.now());
        TextField hora = new TextField("10:00");
        Spinner<Integer> duracion = new Spinner<>(30, 300, 60, 30);
        TextField precio = new TextField("10.0");
        Button crear = new Button("Reservar");

        // TextFormatter para precio: permitir sólo dígitos y un punto decimal, hasta 2 decimales
        precio.setTextFormatter(new TextFormatter<String>(change -> {
            String newText = change.getControlNewText();
            if (newText.isEmpty()) return change;
            // permitir números como 123, 123.4, 123.45
            if (newText.matches("\\d*(\\.\\d{0,2})?")) return change;
            return null;
        }));

        // poblar combos, preferir las ObservableList compartidas de MainApp para sincronización

        ObservableList<Socio> sociosList;
        if (MainApp.getInstance() != null && MainApp.getInstance().getObsSocios() != null) {
            sociosList = MainApp.getInstance().getObsSocios();
        } else {
            sociosList = FXCollections.observableArrayList(club.getSocios());
        }
        idSocio.setItems(sociosList);
        idSocio.setConverter(new StringConverter<Socio>() {
            @Override
            public String toString(Socio s) { return s == null ? "" : s.getIdSocio() + " - " + (s.getNombre()==null?"":s.getNombre()); }
            @Override public Socio fromString(String string) { return null; }
        });

        ObservableList<Pista> pistasList;
        if (MainApp.getInstance() != null && MainApp.getInstance().getObsPistas() != null) {
            pistasList = MainApp.getInstance().getObsPistas();
        } else {
            pistasList = FXCollections.observableArrayList(club.getPistas());
        }
        idPista.setItems(pistasList);
        idPista.setConverter(new StringConverter<Pista>() {
            @Override
            public String toString(Pista p) {
                if (p == null) return "";
                String dispo = p.isDisponible() ? "Sí" : "No";
                return p.getIdPista() + " - " + (p.getDeporte()==null?"":p.getDeporte()) + " (" + dispo + ")";
            }
            @Override public Pista fromString(String string) { return null; }
        });

        addRow(0, new Label("idReserva*"), id);
        addRow(1, new Label("Socio*"), idSocio);
        addRow(2, new Label("Pista*"), idPista);
        addRow(3, new Label("Fecha*"), fecha);
        addRow(4, new Label("Hora inicio* (HH:mm)"), hora);
        addRow(5, new Label("Duración (min)"), duracion);
        addRow(6, new Label("Precio (€)"), precio);
        add(crear, 1, 7);

        crear.setOnAction(e -> {
            try {
                if (id.getText() == null || id.getText().isBlank()) {
                    showError("idReserva obligatorio");
                    return;
                }
                if (idSocio.getValue() == null) { showError("Seleccione un socio"); return; }
                if (idPista.getValue() == null) { showError("Seleccione una pista"); return; }

                LocalTime t = LocalTime.parse(hora.getText());

                // validar precio: parsear y comprobar >= 0
                String precioText = precio.getText() == null ? "" : precio.getText().trim();
                if (precioText.isEmpty()) { showError("Precio obligatorio"); return; }
                double price;
                try {
                    price = Double.parseDouble(precioText);
                } catch (NumberFormatException ex) {
                    showError("Formato de precio inválido");
                    return;
                }
                if (price < 0) { showError("El precio no puede ser negativo"); return; }

                Reserva r = new Reserva(id.getText(), idSocio.getValue().getIdSocio(), idPista.getValue().getIdPista(),
                        fecha.getValue(), t, duracion.getValue(), price);

                // usar la validación de negocio para obtener motivo si falla
                String razon = club.validarReserva(r);
                if (razon != null) {
                    showError("No se pudo crear la reserva: " + razon);
                    return;
                }

                boolean ok = club.crearReserva(r);
                if (ok) {
                    club.saveAllBinary();
                    if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                    showInfo("Reserva creada correctamente");
                    // limpiar
                    id.clear(); fecha.setValue(LocalDate.now()); hora.setText("10:00"); duracion.getValueFactory().setValue(60); precio.setText("10.0");
                } else {
                    showError("No se pudo crear la reserva (razón desconocida).");
                }
            } catch (IdObligatorioException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Error creando reserva: " + ex.getMessage());
            }
        });
    }

    /**
     * Muestra un diálogo de error con el mensaje proporcionado.
     *
     * @param msg texto del error
     */
    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Error");
        a.showAndWait();
    }

    /**
     * Muestra un diálogo informativo con el mensaje proporcionado.
     *
     * @param msg texto informativo
     */
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
