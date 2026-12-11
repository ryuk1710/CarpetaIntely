package com.example.bellapizza.util;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
// Utilidades para mostrar diálogos sin repetir el mismo código en cada controlador

public class Alertas {
    // Aviso simple (información, advertencia o error) que espera a que se cierre

    public static void mostrar(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    // Pregunta Aceptar/Cancelar: devuelve true solo si el usuario pulsa Aceptar

    public static boolean confirmar(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        return alerta.showAndWait().filter(b -> b == ButtonType.OK).isPresent();
    }
}