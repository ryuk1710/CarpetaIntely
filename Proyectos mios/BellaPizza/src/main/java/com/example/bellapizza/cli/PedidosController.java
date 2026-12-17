package com.example.bellapizza.cli;

import com.example.bellapizza.consul.ConPedidos;
import com.example.bellapizza.consul.Pedido;
import com.example.bellapizza.util.Alertas;
import com.example.bellapizza.util.Sesion;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class PedidosController {

    @FXML
    private TableView<Pedido> tablaPedidos;
    @FXML
    private TableColumn<Pedido, String> colFecha;
    @FXML
    private TableColumn<Pedido, String> colPizza;
    @FXML
    private TableColumn<Pedido, String> colPrecio;
    @FXML
    private TableColumn<Pedido, String> colEstado;

    private final ConPedidos pedidoDao = new ConPedidos();
    // Enlaza cada columna con una propiedad de Pedido y carga los pedidos del cliente

    @FXML
    public void initialize() {
        // PropertyValueFactory busca el getter por nombre: "fechaTexto" -> getFechaTexto()

        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaTexto"));
        colPizza.setCellValueFactory(new PropertyValueFactory<>("pizza"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioTexto"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        try {
            int idUsuario = Sesion.getUsuarioActual().getId();
            tablaPedidos.setItems(FXCollections.observableArrayList(pedidoDao.listarPorCliente(idUsuario)));
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudieron cargar tus pedidos.");
            e.printStackTrace();
        }
    }
}