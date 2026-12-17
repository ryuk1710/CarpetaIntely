package com.example.bellapizza;

import com.example.bellapizza.util.Sesion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
// Controlador del menú lateral del cliente: cambia la vista del panel central y cierra sesión

public class drawerCController {
    @FXML
    private VBox drawer;
    @FXML
    private StackPane panel;
    // Sustituye la escena completa de la ventana (se usa al cerrar sesión)

    public void cambiarVista(String fxml, double ancho, double alto, ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
    // Muestra u oculta el menú lateral

    public void mostrarDrawer() {

        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);

    }
    // Carga un FXML en el panel central, reemplazando lo que hubiera

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            panel.getChildren().clear();

            panel.getChildren().add(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    // Al abrir el menú, la pantalla por defecto es el inicio

    @FXML
    public void initialize() {
        cargarVista("cli/inicioCli.fxml");
    }

    public void onInitioButtonClick(ActionEvent actionEvent) {
        cargarVista("cli/inicioCli.fxml");
    }

    public void onCartaButtonClick(ActionEvent actionEvent) {
        cargarVista("cli/cartaPizzas.fxml");
    }

    public void onPedButtonClick(ActionEvent actionEvent) {
        cargarVista("cli/misPedidos.fxml");
    }

    public void onPerfilButtonClick(ActionEvent actionEvent) {
        cargarVista("cli/miPerfil.fxml");
    }
    // Borra la sesión y vuelve a la pantalla de login

    public void onCerrarSesionButtonClick(ActionEvent actionEvent) throws IOException {
        Sesion.cerrar();
        cambiarVista("hello-view.fxml", 436, 421, actionEvent);
    }

}
