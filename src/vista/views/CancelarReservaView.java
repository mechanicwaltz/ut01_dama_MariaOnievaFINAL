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

/**
 * Vista para cancelar reservas existentes.
 *
 * Muestra un ComboBox con las reservas disponibles (usa las ObservableList compartidas
 * de `MainApp` si existen para mantener la UI sincronizada). Al cancelar una reserva
 * se elimina del repositorio en memoria y se solicita a `MainApp` que refresque las listas.
 */
public class CancelarReservaView extends GridPane {
    /**
     * Construye la vista para cancelar reservas.
     *
     * @param club servicio de negocio utilizado para borrar reservas
     */
    public CancelarReservaView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        ComboBox<Reserva> id = new ComboBox<>();
        // Preferir la lista observable compartida de MainApp si existe
        ObservableList<Reserva> items;
        if (MainApp.getInstance() != null && MainApp.getInstance().getObsReservas() != null) {
            items = MainApp.getInstance().getObsReservas();
        } else {
            items = FXCollections.observableArrayList(club.getReservas());
        }
        id.setItems(items);
        id.setConverter(new StringConverter<Reserva>() {
            @Override
            public String toString(Reserva r) { return r == null ? "" : r.getIdReserva() + " - " + r.getIdSocio() + " @ " + r.getIdPista(); }
            @Override public Reserva fromString(String string) { return null; }
        });

        Button cancelar = new Button("Cancelar reserva");

        addRow(0, new Label("Reserva"), id);
        add(cancelar, 1, 1);

        cancelar.setOnAction(e -> {
            Reserva sel = id.getValue();
            if (sel == null) { showError("Seleccione una reserva"); return; }
            try {
                club.cancelarReserva(sel.getIdReserva());
                // actualizar lista: si usamos lista compartida, pedir al MainApp que refresque
                if (MainApp.getInstance() != null && MainApp.getInstance().getObsReservas() != null) {
                    MainApp.getInstance().refreshLists();
                } else {
                    items.remove(sel);
                }
                club.saveAllBinary();
                if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                showInfo("Reserva cancelada");
            } catch (Exception ex) {
                showError("Error cancelando reserva: " + ex.getMessage());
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
     * Muestra un diálogo informativo con el mensaje indicado.
     *
     * @param msg mensaje a mostrar
     */
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
