package com.example.bellapizza.cli;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import com.example.bellapizza.util.Sesion;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class PerfilController {

    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtUsuario;
    @FXML
    private TextField txtCorreo;
    @FXML
    private PasswordField txtContra;

    private final UsuarioDao usuarioDao = new UsuarioDao();
    // Rellena el formulario con los datos del usuario en sesión

    @FXML
    public void initialize() {
        Cliente u = Sesion.getUsuarioActual();
        txtNombre.setText(u.getNombre());
        txtUsuario.setText(u.getUsuario());
        txtCorreo.setText(u.getEmail());
        txtContra.setText(u.getPassword());
    }
    // Valida los campos, comprueba que el usuario no esté repetido y guarda los cambios

    public void onGuardarButtonClick(ActionEvent actionEvent) {
        String nombre = txtNombre.getText().trim();
        String usuario = txtUsuario.getText().trim();
        String correo = txtCorreo.getText().trim();
        String contra = txtContra.getText();

        if (nombre.isEmpty() || usuario.isEmpty() || correo.isEmpty() || contra.isEmpty()) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Campos vacíos", "Rellena todos los campos.");
            return;
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Correo no válido", "Introduce un correo electrónico válido.");
            return;
        }

        Cliente actual = Sesion.getUsuarioActual();
        try {
            // Solo hace falta comprobar si el nombre de usuario ya existe cuando lo ha cambiado
            if (!usuario.equals(actual.getUsuario()) && usuarioDao.existeUsuario(usuario)) {
                Alertas.mostrar(Alert.AlertType.WARNING, "Usuario existente", "Ese nombre de usuario ya está en uso.");
                return;
            }

            usuarioDao.actualizarPerfil(actual.getId(), nombre, usuario, correo, contra);

            // Se actualiza también la sesión para que el resto de pantallas vean los datos nuevos
            actual.setNombre(nombre);
            actual.setUsuario(usuario);
            actual.setEmail(correo);
            actual.setPassword(contra);

            Alertas.mostrar(Alert.AlertType.INFORMATION, "Datos guardados", "Tu perfil se ha actualizado correctamente.");
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudieron guardar los cambios.");
            e.printStackTrace();
        }
    }
}