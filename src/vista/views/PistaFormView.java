package vista.views;

import modelo.*;
import servicio.ClubDeportivo;
import vista.MainApp;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

/**
 * Formulario para dar de alta una nueva `Pista` en el club.
 * Valida en la capa de negocio que el id sea obligatorio y único.
 */
public class PistaFormView extends GridPane {
    /**
     * Construye el formulario de alta de pista.
     *
     * @param club servicio de negocio para persistencia y validaciones
     */
    public PistaFormView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8); setVgap(8);

        TextField id = new TextField();
        TextField deporte = new TextField();
        TextField descripcion = new TextField();
        CheckBox disponible = new CheckBox("Disponible");
        Button crear = new Button("Crear");

        addRow(0, new Label("idPista*"), id);
        addRow(1, new Label("Deporte"), deporte);
        addRow(2, new Label("Descripción"), descripcion);
        addRow(3, new Label("Operativa"), disponible);
        add(crear, 1, 4);

        crear.setOnAction(e -> {
            try {
                Pista p = new Pista(id.getText(), deporte.getText(), descripcion.getText(), disponible.isSelected());
                club.altaPista(p);
                club.saveAllBinary();
                if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                showInfo("Pista creada correctamente");
                id.clear(); deporte.clear(); descripcion.clear(); disponible.setSelected(false);
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Error creando pista: " + ex.getMessage());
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
