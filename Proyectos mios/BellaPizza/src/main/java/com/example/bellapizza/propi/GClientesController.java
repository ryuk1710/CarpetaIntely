package com.example.bellapizza.propi;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
// Pantalla del propietario para ver, buscar y dar de baja clientes

public class GClientesController {

    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> colNombre;
    @FXML
    private TableColumn<Cliente, String> colUsuario;
    @FXML
    private TableColumn<Cliente, String> colCorreo;
    @FXML
    private TextField txtBuscar;

    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private FilteredList<Cliente> filtrados;

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colUsuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        colCorreo.setCellValueFactory(new PropertyValueFactory<>("email"));
        // La tabla muestra la lista filtrada, que se actualiza sola al cambiar el predicado

        filtrados = new FilteredList<>(clientes, c -> true);
        tablaClientes.setItems(filtrados);
        // Búsqueda en vivo por nombre, usuario o correo, sin distinguir mayúsculas

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> {
            String filtro = nuevo.trim().toLowerCase();
            filtrados.setPredicate(c -> filtro.isEmpty()
                    || c.getNombre().toLowerCase().contains(filtro)
                    || c.getUsuario().toLowerCase().contains(filtro)
                    || c.getEmail().toLowerCase().contains(filtro));
        });

        cargarClientes();
    }
    // Recarga la lista desde la BD (el filtro activo se mantiene)

    private void cargarClientes() {
        try {
            clientes.setAll(usuarioDao.listarClientes());
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudieron cargar los clientes.");
            e.printStackTrace();
        }
    }
    // Da de baja al cliente seleccionado tras pedir confirmación

    @FXML
    public void onDarBajaButtonClick(ActionEvent actionEvent) {
        Cliente seleccionado = tablaClientes.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alertas.mostrar(Alert.AlertType.WARNING, "Sin selección", "Selecciona un cliente de la tabla.");
            return;
        }
        if (!Alertas.confirmar("Dar de baja",
                "¿Seguro que quieres dar de baja a " + seleccionado.getNombre() + "?")) {
            return;
        }
        try {
            usuarioDao.darDeBajaCliente(seleccionado.getId());
            cargarClientes();
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo dar de baja al cliente.");
            e.printStackTrace();
        }
    }
}