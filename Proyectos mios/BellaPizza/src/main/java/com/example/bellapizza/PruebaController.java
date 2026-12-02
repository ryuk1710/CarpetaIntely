package com.example.bellapizza;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class PruebaController {


    @FXML
    private VBox drawer;
    @FXML
    private StackPane panel;


    public void initialize() {
        //  drawer.setVisible(false);
    }


    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            panel.getChildren().clear();

            panel.getChildren().add(vista);
        } catch (IOException e) {
        }

    }



    public void onInicioButtonClick(ActionEvent actionEvent) {
        cargarVista(".fxml");
    }
    public void onPizzaButtonClick(ActionEvent actionEvent) {
        cargarVista("gestionPiz.fxml");
    }
    public void onClientesButtonClick(ActionEvent actionEvent) {
        cargarVista("gestionCli.fxml");
    }

    public void onTopButtonClick(ActionEvent actionEvent) {
        cargarVista("rankingCli.fxml");
    }
    public void onPedidosButtonClick(ActionEvent actionEvent)  {
        cargarVista("gestionPed.fxml");
    }
    public void onCerrarSesionButtonClick(ActionEvent actionEvent)  {
        cargarVista("hello-view.fxml");
    }

}
