package com.example.examennelson;

import com.example.examennelson.db.ProgramadorDAO;
import com.example.examennelson.util.Programador;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lombok.Getter;
import lombok.Setter;

import java.io.IOException;

public class HelloController {
    @Getter
    @Setter
    private static String co;
    @Getter
    @Setter
    private static String nu;
    @Getter
    @Setter
    private static String op;
    @FXML
    private TextField correo;
    @FXML
    private TextField numero;
    @FXML
    private ComboBox<String> opcion;



    public void initialize(){

        opcion.getItems().addAll("Lunes","Martes","Miercoles","Jueves","Viernes");


    }
    @FXML
    private void onVerButtonClick(ActionEvent actionEvent) throws IOException {

            cambiarVista("Interfaz2.fxml",500,501, actionEvent);


    }
    @FXML
    private void onGuardarButtonClick(ActionEvent actionEvent) throws IOException {

        String cor = correo.getText().trim();
        String num = numero.getText().trim();
        String opc = opcion.getValue();
        // Solo se registra si los datos son válidos y el nombre no existe ya
        if (validarLoggin(cor,num)) {
            Programador u = new Programador(cor,num,opc);
            registrarse(u);

            setCo(cor);
            setNu(num);
            setOp(opc);


            crearAlerta(Alert.AlertType.INFORMATION,"BIEN","Te has Registrado correctamente!");

        }else {
            crearAlerta(Alert.AlertType.ERROR,"ERROR","No cumple los requisitos");

        }



    }
    public boolean validarLoggin(String correo,String num) {

        if (!validarCorre(correo)) {
            return false;
        }
        if (!validarNum(num)) {
            return false;
        }


        return true;
    }

    public boolean validarCorre(String correo) {
        if (!correo.contains("@")) {
            return false;
        }
        if (!correo.endsWith(".com")) {
            return false;

        }
        return true;
    }
    public boolean validarNum(String numero){
        if (numero.endsWith("6")){
            return true;
        }

        return false;
    }

















    public void registrarse(Programador u){
        ProgramadorDAO programadorDAO = new ProgramadorDAO();
        programadorDAO.registro(u);
    }
    public void crearAlerta(Alert.AlertType tipo,String titulo,String context){
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setContentText(context);
        alerta.showAndWait();
    }

    public  void cambiarVista(String fxml,double ancho,double alto, ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
}
