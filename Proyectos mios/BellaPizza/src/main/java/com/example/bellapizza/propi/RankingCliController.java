package com.example.bellapizza.propi;

import com.example.bellapizza.consul.ConPedidos;
import com.example.bellapizza.consul.RankingCliente;
import com.example.bellapizza.util.Alertas;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
// Pantalla del propietario con el top 5 de clientes por pizzas pedidas

public class RankingCliController {

    @FXML
    private TableView<RankingCliente> tablaRanking;
    @FXML
    private TableColumn<RankingCliente, Integer> colPosicion;
    @FXML
    private TableColumn<RankingCliente, String> colCliente;
    @FXML
    private TableColumn<RankingCliente, Integer> colPizzas;

    private final ConPedidos pedidoDao = new ConPedidos();

    @FXML
    public void initialize() {
        colPosicion.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colCliente.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPizzas.setCellValueFactory(new PropertyValueFactory<>("pizzas"));

        try {
            tablaRanking.setItems(FXCollections.observableArrayList(pedidoDao.topClientes()));
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo cargar el ranking.");
            e.printStackTrace();
        }
    }
}