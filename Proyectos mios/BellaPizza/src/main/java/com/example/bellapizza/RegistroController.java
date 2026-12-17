package com.example.bellapizza;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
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
// Controlador de la pantalla de registro de nuevos clientes

public class RegistroController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtUsuario;
    @FXML
    private TextField txtCorreo;
    @FXML
    private PasswordField txtContra;
    @FXML
    private PasswordField txtConfContra;

    private final UsuarioDao usuarioDao = new UsuarioDao();
    // Sustituye la escena completa de la ventana por la del FXML indicado

    public void cambiarVista(String fxml, double ancho, double alto, ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), ancho, alto);
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
    // Valida el formulario, comprueba que el usuario no exista y crea la cuenta

    public void onRegistrarseButtonClick(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String correo = txtCorreo.getText().trim();
        String contra = txtContra.getText();
        String conf = txtConfContra.getText();

        if (nombre.isEmpty() || usuario.isEmpty() || correo.isEmpty() || contra.isEmpty() || conf.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Campos vacíos", "Rellena todos los campos.");
            return;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Correo no válido", "Introduce un correo electrónico válido.");
            return;
        }
        if (!contra.equals(conf)) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Contraseñas distintas", "Las contraseñas no coinciden.");
            return;
        }

        try {
            if (usuarioDao.existeUsuario(usuario)) {
                Alertas.mostrar(Alert.AlertType.WARNING, "Usuario existente", "Ese nombre de usuario ya está en uso.");
                return;
            }
            // Solo se rellenan los datos del formulario; el tipo "cliente" lo fija registrarCliente

            Cliente nuevo = new Cliente();
            nuevo.setNombre(nombre);
            nuevo.setUsuario(usuario);
            nuevo.setEmail(correo);
            nuevo.setPassword(contra);
            usuarioDao.registrarCliente(nuevo);

            Alertas.mostrar(Alert.AlertType.INFORMATION, "Registro completado", "Cuenta creada correctamente.");
            cambiarVista("hello-view.fxml", 436, 421, actionEvent);

        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error de base de datos", "No se pudo completar el registro.");
            e.printStackTrace();
        } catch (IOException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo cargar la pantalla.");
            e.printStackTrace();
        }
    }
    // Vuelve al login sin registrar nada

    public void onVolverButtonClick(ActionEvent actionEvent) throws IOException {
        cambiarVista("hello-view.fxml", 436, 421, actionEvent);
    }
}