package vista.views;

import modelo.*;
import servicio.ClubDeportivo;
import vista.MainApp;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;
import javafx.scene.control.TextFormatter;

/**
 * Formulario de creación de `Socio`.
 *
 * Contiene validaciones en la UI (TextFormatter para teléfono) y captura
 * las excepciones lanzadas por el modelo (p. ej. IdObligatorioException o IllegalArgumentException).
 */
@SuppressWarnings({"unused","unchecked"})
public class SocioFormView extends GridPane {
    /**
     * Construye el formulario de alta de socio y conecta los handlers de UI.
     *
     * @param club servicio de negocio usado para insertar y persistir socios
     */
    public SocioFormView(ClubDeportivo club) {
        setPadding(new Insets(12));
        setHgap(8);
        setVgap(8);

        TextField id = new TextField();
        TextField dni = new TextField();
        TextField nombre = new TextField();
        TextField apellidos = new TextField();
        TextField tel = new TextField();
        TextField email = new TextField();
        Button crear = new Button("Crear");

        // TextFormatter para evitar letras en el teléfono (solo permitir dígitos, espacios, guiones y '+')
        tel.setTextFormatter(new TextFormatter<String>(change -> {
            String newText = change.getText();
            if (newText.matches("[0-9+\\- ]*") || newText.isEmpty()) {
                return change;
            }
            return null;
        }));

        addRow(0, new Label("idSocio*"), id);
        addRow(1, new Label("DNI"), dni);
        addRow(2, new Label("Nombre"), nombre);
        addRow(3, new Label("Apellidos"), apellidos);
        addRow(4, new Label("Teléfono"), tel);
        addRow(5, new Label("Email"), email);
        add(crear, 1, 6);

        crear.setOnAction(e -> {
            try {
                Socio s = new Socio(id.getText(), dni.getText(), nombre.getText(), apellidos.getText(), tel.getText(), email.getText());
                boolean ok = club.altaSocio(s);
                if (ok) {
                    club.saveAllBinary();
                    if (MainApp.getInstance() != null) MainApp.getInstance().updateStatus();
                    showInfo("Socio insertado correctamente");
                    // limpiar formulario
                    id.clear(); dni.clear(); nombre.clear(); apellidos.clear(); tel.clear(); email.clear();
                } else {
                    showError("No se ha podido insertar el socio (id duplicado).");
                }
            } catch (IdObligatorioException ex) {
                showError(ex.getMessage());
            } catch (IllegalArgumentException ex) {
                showError(ex.getMessage());
            } catch (Exception ex) {
                showError("Error: " + ex.getMessage());
            }
        });
    }

    /**
     * Muestra un diálogo de error con el mensaje proporcionado.
     *
     * @param msg texto del error a mostrar
     */
    private void showError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText("Error");
        a.showAndWait();
    }

    /**
     * Muestra un diálogo informativo con el mensaje proporcionado.
     *
     * @param msg texto informativo a mostrar
     */
    private void showInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
