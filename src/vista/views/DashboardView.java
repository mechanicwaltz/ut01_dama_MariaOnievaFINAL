package vista.views;

import servicio.ClubDeportivo;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.collections.ObservableList;

import modelo.Socio;
import modelo.Reserva;
import modelo.Pista;

/**
 * Vista resumen (dashboard) que muestra tablas con socios, pistas y reservas.
 * Puede construirse a partir de un `ClubDeportivo` o usando `ObservableList`s compartidas
 * proporcionadas por `MainApp` para sincronización automática.
 */
@SuppressWarnings({"unused","unchecked"})
public class DashboardView extends BorderPane {
    /**
     * Construye un dashboard a partir de un servicio `ClubDeportivo`.
     * Las tablas se inicializan con copias de las listas del servicio.
     *
     * @param club servicio de negocio para obtener datos iniciales
     */
    public DashboardView(ClubDeportivo club) {
        setPadding(new Insets(10));
        Label title = new Label("Resumen");
        setTop(title);

        TableView<Socio> tablaSocios = new TableView<>();
        TableColumn<Socio, String> c1 = new TableColumn<>("ID");
        c1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Socio, String> c2 = new TableColumn<>("Nombre");
        c2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getNombre()));
        tablaSocios.getColumns().addAll(c1, c2);
        tablaSocios.getItems().addAll(club.getSocios());

        TableView<Pista> tablaPistas = new TableView<>();
        TableColumn<Pista, String> p1 = new TableColumn<>("ID");
        p1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Pista, String> p2 = new TableColumn<>("Deporte");
        p2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getDeporte()));
        TableColumn<Pista, String> p3 = new TableColumn<>("Disponible");
       p3.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().isDisponible() ? "Sí" : "No"));
        tablaPistas.getColumns().addAll(p1, p2, p3);
        tablaPistas.getItems().addAll(club.getPistas());

        TableView<Reserva> tablaReservas = new TableView<>();
        TableColumn<Reserva, String> r1 = new TableColumn<>("ID");
        r1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdReserva()));
        TableColumn<Reserva, String> r2 = new TableColumn<>("Socio");
        r2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Reserva, String> r3 = new TableColumn<>("Pista");
        r3.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Reserva, String> r4 = new TableColumn<>("Fecha");
        r4.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getFecha() != null ? p.getValue().getFecha().toString() : ""));
        TableColumn<Reserva, String> r5 = new TableColumn<>("Inicio");
        r5.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getHoraInicio() != null ? p.getValue().getHoraInicio().toString() : ""));
        TableColumn<Reserva, String> r6 = new TableColumn<>("Min");
         r6.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(String.valueOf(p.getValue().getDuracionMin())));
        tablaReservas.getColumns().addAll(r1, r2, r3, r4, r5, r6);
        tablaReservas.getItems().addAll(club.getReservas());

        BorderPane center = new BorderPane();
        center.setTop(new Label("Socios"));
        center.setCenter(tablaSocios);
        BorderPane right = new BorderPane();
        right.setTop(new Label("Pistas"));
        right.setCenter(tablaPistas);
        setCenter(center);
        setRight(right);
        setBottom(tablaReservas);
    }

    /**
     * Construye un dashboard enlazado a `ObservableList`s compartidas.
     * Usar esta variante permite que MainApp pase sus listas observables y
     * se reflejen los cambios automáticamente en la UI.
     *
     * @param socios lista observable de socios
     * @param pistas lista observable de pistas
     * @param reservas lista observable de reservas
     */
    public DashboardView(ObservableList<Socio> socios, ObservableList<Pista> pistas, ObservableList<Reserva> reservas) {
        setPadding(new Insets(10));
        Label title = new Label("Resumen");
        setTop(title);

        TableView<Socio> tablaSocios = new TableView<>();
        TableColumn<Socio, String> c1 = new TableColumn<>("ID");
        c1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Socio, String> c2 = new TableColumn<>("Nombre");
        c2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getNombre()));
        tablaSocios.getColumns().addAll(c1, c2);
        tablaSocios.setItems(socios);

        TableView<Pista> tablaPistas = new TableView<>();
        TableColumn<Pista, String> p1 = new TableColumn<>("ID");
        p1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Pista, String> p2 = new TableColumn<>("Deporte");
        p2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getDeporte()));
        TableColumn<Pista, String> p3 = new TableColumn<>("Disponible");
       p3.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().isDisponible() ? "Sí" : "No"));
        tablaPistas.getColumns().addAll(p1, p2, p3);
        tablaPistas.setItems(pistas);

        TableView<Reserva> tablaReservas = new TableView<>();
        TableColumn<Reserva, String> r1 = new TableColumn<>("ID");
        r1.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdReserva()));
        TableColumn<Reserva, String> r2 = new TableColumn<>("Socio");
        r2.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdSocio()));
        TableColumn<Reserva, String> r3 = new TableColumn<>("Pista");
        r3.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getIdPista()));
        TableColumn<Reserva, String> r4 = new TableColumn<>("Fecha");
        r4.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getFecha() != null ? p.getValue().getFecha().toString() : ""));
        TableColumn<Reserva, String> r5 = new TableColumn<>("Inicio");
        r5.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(p.getValue().getHoraInicio() != null ? p.getValue().getHoraInicio().toString() : ""));
        TableColumn<Reserva, String> r6 = new TableColumn<>("Min");
         r6.setCellValueFactory(p -> new javafx.beans.property.SimpleStringProperty(String.valueOf(p.getValue().getDuracionMin())));
        tablaReservas.getColumns().addAll(r1, r2, r3, r4, r5, r6);
        tablaReservas.setItems(reservas);

        BorderPane center = new BorderPane();
        center.setTop(new Label("Socios"));
        center.setCenter(tablaSocios);
        BorderPane right = new BorderPane();
        right.setTop(new Label("Pistas"));
        right.setCenter(tablaPistas);
        setCenter(center);
        setRight(right);
        setBottom(tablaReservas);
    }
}
