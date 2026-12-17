package com.example.bellapizza.propi;

import com.example.bellapizza.consul.ConPedidos;
import com.example.bellapizza.consul.Pedido;
import com.example.bellapizza.util.Alertas;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
// Pantalla del propietario para ver todos los pedidos y cambiar su estado

public class GPedidosController {

    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private TableColumn<Pedido, String> colCliente;
    @FXML
    private TableColumn<Pedido, String> colFecha;
    @FXML
    private TableColumn<Pedido, String> colPizzas;
    @FXML
    private TableColumn<Pedido, String> colImporte;
    @FXML
    private TableColumn<Pedido, String> colEstado;
    @FXML
    private ComboBox<String> cmbEstado;

    private final ConPedidos pedidoDao = new ConPedidos();

    @FXML
    public void initialize() {
        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("pizzaTexto"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importeTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        cmbEstado.setItems(FXCollections.observableArrayList("Pendiente", "En proceso", "A recoger"));

        // Al elegir un pedido, el ComboBox muestra su estado actual
        tablaPedidos.getSelectionModel().selectedItemProperty().addListener((obs, viejo, nuevo) -> {
            if (nuevo != null) {
                cmbEstado.setValue(nuevo.getEstado());
            }
        });

        cargarPedidos(-1);
    }

    // Recarga la tabla y, si se indica un id, vuelve a seleccionar ese pedido
    private void cargarPedidos(int idASeleccionar) {
        try {
            tablaPedidos.setItems(FXCollections.observableArrayList(pedidoDao.listarTodos()));
            for (Pedido p : tablaPedidos.getItems()) {
                if (p.getId() == idASeleccionar) {
                    tablaPedidos.getSelectionModel().select(p);
                    break;
                }
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudieron cargar los pedidos.");
            e.printStackTrace();
        }
    }
    // Guarda el estado elegido en el ComboBox para el pedido seleccionado

    @FXML
    public void onGuardarEstadoButtonClick(ActionEvent actionEvent) {
        Pedido seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        String estado = cmbEstado.getValue();

        if (seleccionado == null) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Sin selección", "Selecciona un pedido de la tabla.");
            return;
        }
        if (estado == null) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Sin estado", "Elige un estado en la lista.");
            return;
        }

        try {
            pedidoDao.cambiarEstado(seleccionado.getId(), estado);
            cargarPedidos(seleccionado.getId());
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo guardar el estado del pedido.");
            e.printStackTrace();
        }
    }
}