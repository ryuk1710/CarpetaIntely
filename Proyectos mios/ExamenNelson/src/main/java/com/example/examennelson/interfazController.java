package com.example.examennelson;

import com.example.examennelson.db.ProgramadorDAO;
import com.example.examennelson.util.Programador;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Collection;
import java.util.List;

public class interfazController {

    @FXML
    private ListView <String> lista;


public void initialize(){

    cargarlista();

}




public void onAtrasButtonClick(ActionEvent actionEvent) throws IOException {
    cambiarVista("hello-view.fxml",400,500, actionEvent);


}









    private void cargarlista() {
        ProgramadorDAO dao = new ProgramadorDAO();
        List<Programador> listado = dao.crearProg();
        lista.getItems();


    }


    public  void cambiarVista(String fxml, double ancho, double alto, ActionEvent actionEvent) throws IOException {
    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
    Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

    Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

    stage.setScene(scene);
    stage.show();
}
}
