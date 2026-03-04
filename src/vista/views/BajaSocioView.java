package vista.views;

import servicio.ClubDeportivo;
import modelo.*;
import vista.MainApp;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;

/**
 * Vista para dar de baja a un socio. Captura `IllegalStateException` lanzada
 * por `ClubDeportivo.bajaSocio` cuando el socio tiene reservas futuras.
 */
@SuppressWarnings({"unused","unchecked"})
public class BajaSocioView extends GridPane {
    /**
     * Construye la vista de baja de socio.
     *
     * @param club servicio de negocio que aplica la validación de existencia de reservas futuras
     */
    public BajaSocioView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        ComboBox<Socio> id = new ComboBox<>();
        // intentar usar las listas compartidas de MainApp para mantener sincronización
        ObservableList<Socio> items;
        if (MainApp.getInstance() != null && MainApp.getInstance().getObsSocios() != null) {
            items = MainApp.getInstance().getObsSocios();
        } else {
            items = FXCollections.observableArrayList(club.getSocios());
        }
        id.setItems(items);

        // Mostrar representación
        id.setConverter(new StringConverter<Socio>() {
            @Override
            public String toString(Socio s) {
                if (s == null) return "";
                return s.getIdSocio() + " - " + (s.getNombre() == null ? "" : s.getNombre());
            }

            @Override
            public Socio fromString(String string) { return null; }
        });

        Button baja = new Button("Dar de baja");

        addRow(0, new Label("Socio"), id);
        add(baja, 1, 1);

        baja.setOnAction(e -> {
            Socio seleccionado = id.getValue();
            if (seleccionado == null) {
                showError("Seleccione un socio.");
                return;
            }
            try {
                club.bajaSocio(seleccionado.getIdSocio());
                items.remove(seleccionado);
                club.saveAllBinary();
                if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                showInfo("Socio dado de baja correctamente.");
            } catch (IllegalStateException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Error al dar de baja: " + ex.getMessage());
            }
        });
    }

    /**
     * Muestra un diálogo de error con el mensaje dado.
     *
     * @param msg mensaje de error
     */
    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Error");
        a.showAndWait();
    }

    /**
     * Muestra un diálogo informativo con el mensaje dado.
     *
     * @param msg mensaje informativo
     */
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
