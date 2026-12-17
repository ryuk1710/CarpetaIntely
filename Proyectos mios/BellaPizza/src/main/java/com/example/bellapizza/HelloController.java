package com.example.bellapizza;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import com.example.bellapizza.util.Sesion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
// Controlador de la pantalla de login

public class HelloController {


    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContra;


    private final UsuarioDao usuarioDAO = new UsuarioDao();


    // Sustituye la escena completa de la ventana por la del FXML indicado

    public void cambiarVista(String fxml, double ancho, double alto, ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        stage.setScene(scene);
        stage.show();
    }
    // Valida los campos, comprueba las credenciales y abre el menú según el tipo de usuario

    public void onEntrarButtonClick(ActionEvent actionEvent) throws IOException {
        String usuario = txtUsuario.getText().trim();
        String contra = txtContra.getText();

        if (usuario.isEmpty() || contra.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Campos vacíos", "Introduce usuario y contraseña.");
            return;
        }

        try {
            Cliente u = UsuarioDao.login(usuario, contra);
            // login devuelve null si las credenciales son incorrectas o la cuenta está de baja

            if (u == null) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error de acceso", "Usuario o contraseña incorrectos.");
                return;
            }
            // Se guarda el usuario en la sesión para el resto de pantallas

            Sesion.setUsuarioActual(u);

            if (u.getTipo().equalsIgnoreCase("propietario")) {
                cambiarVista("drawer.fxml", 600, 550, actionEvent);
            } else {
                cambiarVista("drawerC.fxml", 600, 550, actionEvent);
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error de base de datos",
                    "No se pudo conectar con la base de datos.");
            e.printStackTrace();
        } catch (IOException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo cargar la pantalla.");
            e.printStackTrace();
        }
    }

    public void onRegistrarseButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista("registro.fxml", 600, 400, actionEvent);
    }
}
