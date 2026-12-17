package com.example.bellapizza.cli;

import com.example.bellapizza.consul.ConPedidos;
import com.example.bellapizza.consul.ConPizzas;
import com.example.bellapizza.consul.Pizzas;
import com.example.bellapizza.usuarios.UsuarioDao;
import com.example.bellapizza.util.Alertas;
import com.example.bellapizza.util.Sesion;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.net.URL;
import java.sql.SQLException;

// Carga las pizzas activas y crea una tarjeta por cada una
public class CartaController {

    @FXML
    private FlowPane contenedorPizzas;

    private final ConPizzas pizzaDao = new ConPizzas();
    private final ConPedidos pedidoDao = new ConPedidos();
    private final UsuarioDao usuarioDao = new UsuarioDao();

    @FXML
    public void initialize() {
        try {
            for (Pizzas p : pizzaDao.listarActivas()) {
                contenedorPizzas.getChildren().add(crearTarjeta(p));
            }
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo cargar la carta.");
            e.printStackTrace();
        }
    }

    private VBox crearTarjeta(Pizzas pizza) {
        ImageView imagen = new ImageView(cargarImagen(pizza.getImagen()));
        imagen.setFitWidth(180);
        imagen.setFitHeight(120);
        imagen.setPreserveRatio(true);

        Label nombre = new Label(pizza.getNombre());
        Label precio = new Label(String.format("%.2f €", pizza.getPrecio()));
        Button comprar = new Button("Comprar");
        comprar.setOnAction(e -> comprar(pizza));

        VBox tarjeta = new VBox(8, imagen, nombre, precio, comprar);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPadding(new Insets(10));
        tarjeta.getStyleClass().add("tarjeta-pizza");
        return tarjeta;
    }
    // Confirma, comprueba que la cuenta no esté de baja y registra el pedido

    private void comprar(Pizzas pizza) {
        boolean confirmado = Alertas.confirmar("Confirmar compra",
                "¿Deseas confirmar la compra de esta pizza?\n\n"
                        + pizza.getNombre() + " - " + String.format("%.2f €", pizza.getPrecio()));
        if (!confirmado) {
            return;
        }

        int idUsuario = Sesion.getUsuarioActual().getId();
        try {
            if (!usuarioDao.estaActivo(idUsuario)) {
                Alertas.mostrar(Alert.AlertType.ERROR, "Cuenta de baja",
                        "Tu cuenta está dada de baja y no puedes realizar pedidos.");
                return;
            }
            pedidoDao.insertar(idUsuario, pizza);
            Alertas.mostrar(Alert.AlertType.INFORMATION, "Pedido realizado",
                    "Tu pedido se ha registrado correctamente.");
        } catch (SQLException e) {
            Alertas.mostrar(Alert.AlertType.ERROR, "Error", "No se pudo registrar el pedido.");
            e.printStackTrace();
        }
    }

    // La ruta puede ser un archivo del PC (FileChooser) o un nombre de la carpeta fotos;
    // si no se encuentra ninguno, usa la imagen por defecto
    private Image cargarImagen(String ruta) {
        if (ruta != null && !ruta.isBlank()) {
            File archivo = new File(ruta);
            if (archivo.exists()) {
                return new Image(archivo.toURI().toString(), 180, 120, true, true);
            }
            URL recurso = getClass().getResource("/com/example/bellapizza/fotos/" + ruta);
            if (recurso != null) {
                return new Image(recurso.toExternalForm(), 180, 120, true, true);
            }
        }
        // Imagen por defecto si no se encuentra la de la pizza
        URL porDefecto = getClass().getResource("/com/example/bellapizza/fotos/bella-pizza-etiqueta.png");
        return new Image(porDefecto.toExternalForm(), 180, 120, true, true);
    }
}