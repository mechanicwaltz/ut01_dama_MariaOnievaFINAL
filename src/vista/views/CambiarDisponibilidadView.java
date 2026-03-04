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
 * Vista para cambiar la disponibilidad de una `Pista`.
 * Si una pista tiene reservas futuras, la operación de deshabilitar lanzará una excepción
 * y se mostrará un mensaje al usuario.
 */
@SuppressWarnings({"unused","unchecked"})
public class CambiarDisponibilidadView extends GridPane {
    /**
     * Construye la vista que permite marcar una pista como disponible/no disponible.
     *
     * @param club servicio de negocio que aplica la lógica de validación
     */
    public CambiarDisponibilidadView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        ComboBox<Pista> id = new ComboBox<>();
        // preferir las listas observables compartidas de MainApp para sincronización
        ObservableList<Pista> items;
        if (MainApp.getInstance() != null && MainApp.getInstance().getObsPistas() != null) {
            items = MainApp.getInstance().getObsPistas();
        } else {
            items = FXCollections.observableArrayList(club.getPistas());
        }
        id.setItems(items);
        id.setConverter(new StringConverter<Pista>() {
            @Override
            public String toString(Pista p) {
                if (p == null) return "";
                String dispo = p.isDisponible() ? "Sí" : "No";
                return p.getIdPista() + " - " + (p.getDeporte() == null ? "" : p.getDeporte()) + " (" + dispo + ")";
            }

            @Override
            public Pista fromString(String string) { return null; }
        });

        CheckBox disponible = new CheckBox("Disponible");
        Button cambiar = new Button("Aplicar");

        addRow(0, new Label("Pista"), id);
        addRow(1, new Label("Estado"), disponible);
        add(cambiar, 1, 2);

        id.setOnAction(e -> {
            Pista sel = id.getValue();
            if (sel != null) disponible.setSelected(sel.isDisponible());
        });

        cambiar.setOnAction(e -> {
            Pista sel = id.getValue();
            if (sel == null) { showError("Seleccione una pista"); return; }
            try {
                club.cambiarDisponibilidadPista(sel.getIdPista(), disponible.isSelected());
                // si usamos las listas compartidas, refrescar desde MainApp para asegurar coherencia
                if (MainApp.getInstance() != null) {
                    MainApp.getInstance().refreshLists();
                } else {
                    items.clear(); items.addAll(club.getPistas());
                }
                // volver a seleccionar la misma pista (por id) para reflejar el cambio
                for (Pista p : items) {
                    if (p.getIdPista().equals(sel.getIdPista())) {
                        id.setValue(p);
                        break;
                    }
                }
                club.saveAllBinary();
                if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                showInfo("Disponibilidad actualizada");
            } catch (IllegalStateException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Error: " + ex.getMessage());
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
