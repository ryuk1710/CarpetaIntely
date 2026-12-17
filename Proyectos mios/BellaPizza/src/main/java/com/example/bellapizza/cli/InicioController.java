package com.example.bellapizza.cli;

import com.example.bellapizza.util.Alertas;
import com.example.bellapizza.util.Sesion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.io.IOException;

public class InicioController {

    @FXML
    private Label lblBienvenida;
    // Saluda al usuario con su primer nombre

    @FXML
    public void initialize() {
        String nombre = Sesion.getUsuarioActual().getNombre().split(" ")[0];
        lblBienvenida.setText("¡Bienvenido, " + nombre + "!");
    }

    // Carga la vista en el panel central del menú lateral del cliente
    private void abrirEnPanel(String ruta, ActionEvent actionEvent) {
        try {
            // Busca por id (#panel) el StackPane de la ventana a partir del botón pulsado

            StackPane panel = (StackPane) ((Node) actionEvent.getSource()).getScene().lookup("#panel");
            Parent vista = FXMLLoader.load(getClass().getResource(ruta));
            panel.getChildren().setAll(vista);
        } catch (IOException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo cargar la pantalla.");
            e.printStackTrace();
        }
    }

    public void onCartaButtonClick(ActionEvent actionEvent) {
        abrirEnPanel("cartaPizzas.fxml", actionEvent);
    }

    public void onPedidosButtonClick(ActionEvent actionEvent) {
        abrirEnPanel("misPedidos.fxml", actionEvent);
    }

    public void onPerfilButtonCLick(ActionEvent actionEvent) {
        abrirEnPanel("miPerfil.fxml", actionEvent);
    }
}