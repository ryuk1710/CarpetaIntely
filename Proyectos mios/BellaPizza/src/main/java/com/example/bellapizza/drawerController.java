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

import java.io.IOException;
// Controlador del menú lateral del propietario: cambia la vista del panel central y cierra sesión

public class drawerController {
    @FXML
    private VBox drawer;
    @FXML
    private StackPane panel;
    // Al abrir el menú, la pantalla por defecto es el resumen de inicio

    @FXML
    public void initialize() {
        cargarVista("inicioP.fxml");
    }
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

    public void onPerfilButtonClick(ActionEvent actionEvent) {
        cargarVista("propi/miPerfil.fxml");
    }


    public void onInicioButtonClick(ActionEvent actionEvent) {
        cargarVista("inicioP.fxml");
    }

    public void onPizzaButtonClick(ActionEvent actionEvent) {
        cargarVista("propi/gestionPiz.fxml");
    }

    public void onClientesButtonClick(ActionEvent actionEvent) {
        cargarVista("propi/gestionCli.fxml");
    }

    public void onTopButtonClick(ActionEvent actionEvent) {
        cargarVista("propi/rankingCli.fxml");
    }

    public void onPedidosButtonClick(ActionEvent actionEvent) {
        cargarVista("propi/gestionPed.fxml");
    }
    // Vuelve a la pantalla de login

    public void onCerrarSesionButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista("hello-view.fxml", 436, 421, actionEvent);
    }

}

