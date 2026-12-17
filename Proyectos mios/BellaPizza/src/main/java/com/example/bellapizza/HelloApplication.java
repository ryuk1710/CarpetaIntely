package com.example.bellapizza;

import com.example.bellapizza.util.Conexion;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/// /     Usuario:
//admin
//        Contra:
//admin123
// Clase principal: prueba la conexión con la BD y abre la ventana de login
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Conexion Conexion = new Conexion();
        // Prueba de conexión al arrancar: solo imprime en consola, no detiene la app si falla

        try (Connection c = com.example.bellapizza.util.Conexion.getConexion()) {
            System.out.println("Conectado: " + !c.isClosed());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 436, 421);
        stage.setTitle("Bella Pizza!");
        stage.setScene(scene);
        stage.show();
    }
}
