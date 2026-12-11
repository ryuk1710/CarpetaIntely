package com.example.bellapizza.propi;

import com.example.bellapizza.consul.ConPedidos;
import com.example.bellapizza.consul.ConPizzas;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

import java.sql.SQLException;

public class PInicioController {
    // Pantalla de inicio del propietario: resumen con las cifras principales del negocio

    @FXML
    private Label numPizzas;
    @FXML
    private Label numClient;
    @FXML
    private Label numPedidos;
    @FXML
    private Label numDispo;


    private final ConPizzas pizzaDao = new ConPizzas();
    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final ConPedidos pedidoDao = new ConPedidos();
    // Rellena las etiquetas: pizzas activas, clientes, pedidos e importe total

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
