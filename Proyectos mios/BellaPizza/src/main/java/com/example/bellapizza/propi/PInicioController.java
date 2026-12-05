package com.example.bellapizza.propi;

import com.example.bellapizza.consul.Pedidos;
import com.example.bellapizza.consul.Pizzas;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import java.awt.*;
import java.sql.SQLException;

public class PInicioController {
    @FXML
    private Label numPizzas;
    @FXML
    private Label numClient;
    @FXML
    private Label numPedidos;
    @FXML
    private Label numDispo;


    private final Pizzas pizzaDao = new Pizzas();
    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final Pedidos pedidoDao = new Pedidos();

    @FXML
    public void initialize() {
        try {
            numPizzas.setText(String.valueOf(pizzaDao.contarActivas()));
            numClient.setText(String.valueOf(usuarioDao.contarClientes()));
            numPedidos.setText(String.valueOf(pedidoDao.contar()));
            numDispo.setText(String.format("%.2f €", pedidoDao.totalImportes()));
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error",
                    "No se pudieron cargar los datos del resumen.");
            e.printStackTrace();
        }

    }

}
