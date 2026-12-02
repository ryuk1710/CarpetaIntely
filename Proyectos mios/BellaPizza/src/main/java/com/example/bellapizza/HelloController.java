package com.example.bellapizza;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {


@FXML
private TextField txtUsuario;

@FXML
private TextField txtContra;






    public  void cambiarVista(String fxml,double ancho,double alto, ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }

    public void onEntrarButtonClick(ActionEvent actionEvent) throws IOException {

        cambiarVista("inicioP.fxml",600,400,actionEvent);
    }

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista("registro.fxml",600,400,actionEvent);
    }
}
