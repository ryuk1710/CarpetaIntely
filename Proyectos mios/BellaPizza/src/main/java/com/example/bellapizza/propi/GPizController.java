package com.example.bellapizza.propi;

import com.example.bellapizza.consul.Pizzas;
import com.example.bellapizza.consul.ConPizzas;
import com.example.bellapizza.util.Alertas;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.stage.FileChooser;

import java.io.File;
import java.sql.SQLException;
import java.util.Optional;
// Pantalla del propietario para gestionar la carta: alta, modificación y baja de pizzas

public class GPizController {

    @FXML
    private TableView<Pizzas> tablaPizzas;
    @FXML
    private TableColumn<Pizzas, String> colNombre;
    @FXML
    private TableColumn<Pizzas, Double> colPrecio;
    @FXML
    private TableColumn<Pizzas, String> colDisponible;
    @FXML
    private TableColumn<Pizzas, Void> colAcciones;

    private final ConPizzas pizzaDao = new ConPizzas();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colDisponible.setCellValueFactory(new PropertyValueFactory<>("disponible"));
        // El precio se guarda como número, pero se muestra con formato "9,50 €"

        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecio.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Double precio, boolean empty) {
                super.updateItem(precio, empty);
                setText(empty || precio == null ? null : String.format("%.2f €", precio));
            }
        });

        configurarAcciones();
        cargarPizzas();
    }
    // Columna sin datos propios: cada fila lleva los botones Modificar y Dar de baja

    private void configurarAcciones() {
        colAcciones.setCellFactory(col -> new TableCell<>() {
            private final Button btnModificar = new Button("Modificar");
            private final Button btnBaja = new Button("Dar de baja");
            private final HBox caja = new HBox(8, btnModificar, btnBaja);

            {
                btnModificar.setOnAction(e ->
                        modificarPizza(getTableView().getItems().get(getIndex())));
                btnBaja.setOnAction(e ->
                        darDeBaja(getTableView().getItems().get(getIndex())));
            }
            // Las celdas se reutilizan, así que hay que ocultar los botones en las filas vacías

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : caja);
            }
        });
    }

    private void cargarPizzas() {
        try {
            tablaPizzas.setItems(FXCollections.observableArrayList(pizzaDao.listar()));
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudieron cargar las pizzas.");
            e.printStackTrace();
        }
    }

    @FXML
    public void onNuevaPizzaButtonClick(ActionEvent actionEvent) {
        mostrarFormulario(null).ifPresent(p -> {
            try {
                pizzaDao.insertar(p);
                cargarPizzas();
            } catch (SQLException e) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo guardar la pizza.");
                e.printStackTrace();
            }
        });
    }

    private void modificarPizza(Pizzas original) {
        mostrarFormulario(original).ifPresent(nueva -> {
            try {
                nueva.setId(original.getId());
                pizzaDao.modificar(nueva);
                cargarPizzas();
            } catch (SQLException e) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo modificar la pizza.");
                e.printStackTrace();
            }
        });
    }

    private void darDeBaja(Pizzas pizza) {
        if (!Alertas.confirmar("Dar de baja",
                "¿Seguro que quieres dar de baja la pizza " + pizza.getNombre() + "?")) {
            return;
        }
        try {
            pizzaDao.darDeBaja(pizza.getId());
            cargarPizzas();
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo dar de baja la pizza.");
            e.printStackTrace();
        }
    }

    // Si existente es null, es un alta; si no, se rellena para modificar
    private Optional<Pizzas> mostrarFormulario(Pizzas existente) {
        Dialog<Pizzas> dialogo = new Dialog<>();
        dialogo.setTitle(existente == null ? "Nueva pizza" : "Modificar pizza");

        TextField txtNombre = new TextField();
        TextField txtDescripcion = new TextField();
        TextField txtPrecio = new TextField();
        TextField txtImagen = new TextField();
        Button btnImagen = new Button("Elegir...");
        CheckBox chkActiva = new CheckBox("Disponible");
        chkActiva.setSelected(true);

        if (existente != null) {
            txtNombre.setText(existente.getNombre());
            txtDescripcion.setText(existente.getDescripcion());
            txtPrecio.setText(String.valueOf(existente.getPrecio()));
            txtImagen.setText(existente.getImagen());
            chkActiva.setSelected(existente.isActiva());
        }
        // Guarda la ruta absoluta del archivo elegido en el PC

        btnImagen.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Imágenes", "*.png", "*.jpg", "*.jpeg"));
            File f = fc.showOpenDialog(dialogo.getDialogPane().getScene().getWindow());
            if (f != null) {
                txtImagen.setText(f.getAbsolutePath());
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.addRow(0, new Label("Nombre"), txtNombre);
        grid.addRow(1, new Label("Descripción"), txtDescripcion);
        grid.addRow(2, new Label("Precio"), txtPrecio);
        grid.addRow(3, new Label("Imagen"), new HBox(5, txtImagen, btnImagen));
        // El checkbox solo aparece al modificar; una pizza nueva siempre se crea activa

        if (existente != null) {
            grid.addRow(4, new Label(""), chkActiva);
        }

        dialogo.getDialogPane().setContent(grid);
        dialogo.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        // Validación: si algo falla, se consume el evento y el diálogo no se cierra
        Button btnOk = (Button) dialogo.getDialogPane().lookupButton(ButtonType.OK);
        btnOk.addEventFilter(ActionEvent.ACTION, ev -> {
            if (txtNombre.getText().isBlank() || !precioValido(txtPrecio.getText())) {
                Alertas.mostrar(Alert.AlertType.WARNING, "Datos incorrectos",
                        "El nombre es obligatorio y el precio debe ser un número mayor que 0.");
                ev.consume();
            }
        });
        // Si se pulsa Cancelar devuelve null y el Optional queda vacío

        dialogo.setResultConverter(boton -> {
            if (boton != ButtonType.OK) {
                return null;
            }
            Pizzas p = new Pizzas();
            p.setNombre(txtNombre.getText().trim());
            p.setDescripcion(txtDescripcion.getText().trim());
            p.setPrecio(Double.parseDouble(txtPrecio.getText().trim().replace(",", ".")));
            p.setImagen(txtImagen.getText().trim());
            p.setActiva(chkActiva.isSelected());
            return p;
        });

        return dialogo.showAndWait();
    }

    private boolean precioValido(String texto) {
        try {
            return Double.parseDouble(texto.trim().replace(",", ".")) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}