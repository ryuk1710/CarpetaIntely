package com.example.ej2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.List;

public class HelloController {

    @FXML
    TextField nombrePais;
    @FXML
    TextField poblacion;
    @FXML
    TextField idioma;
    @FXML
    TextField moneda;
    @FXML
    TextField continente;
    @FXML
    Label mensaje;

    private static final String FICHERO = "paises.bin";
    private static final List<String> CONTINENTES = List.of("america", "europa", "asia", "africa", "oceania", "antartida");

    @FXML
    protected void guardarBoton() {
        mensaje.setText("");

        // Leemos los campos
        String nombre = nombrePais.getText().trim();
        String poblacionTexto = poblacion.getText().trim();
        String idiomaTexto = idioma.getText().trim();
        String monedaTexto = moneda.getText().trim();
        String continenteTexto = continente.getText().trim();

        // Campos vacíos
        if (nombre.isEmpty() || poblacionTexto.isEmpty() || idiomaTexto.isEmpty()
                || monedaTexto.isEmpty() || continenteTexto.isEmpty()) {
            mostrarMensaje("Todos los campos son obligatorios.", false);
            return;
        }

        // Población numérica
        int poblacionNumero;
        try {
            poblacionNumero = Integer.parseInt(poblacionTexto);
            if (poblacionNumero < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("La población debe ser un número entero positivo.", false);
            return;
        }

        // Comprobar continentes
        if (!CONTINENTES.contains(continenteTexto.toLowerCase())) {
            mostrarMensaje("Continente no válido. Valores: America, Europa, Asia, "
                    + "Africa, Oceania, Antartida.", false);
            return;
        }
        continenteTexto = continenteTexto.substring(0, 1).toUpperCase()
                + continenteTexto.substring(1).toLowerCase();

        // País repetido
        try {
            if (existePais(nombre)) {
                mostrarMensaje("Ya existe un país con el nombre \"" + nombre + "\".", false);
                return;
            }

            DataOutputStream dos = new DataOutputStream(
                    new BufferedOutputStream(new FileOutputStream(FICHERO, true)));

            dos.writeUTF(nombre);
            dos.writeInt(poblacionNumero);
            dos.writeUTF(idiomaTexto);
            dos.writeUTF(monedaTexto);
            dos.writeUTF(continenteTexto);

            dos.close();

            mostrarMensaje("País guardado correctamente.", true);
            limpiarCampos();
        } catch (IOException e) {
            mostrarMensaje("No se pudo acceder al fichero.", false);
        }
    }

    private boolean existePais(String nombre) throws IOException {
        File f = new File(FICHERO);
        if (!f.exists()) {
            return false;
        }

        DataInputStream dis = new DataInputStream(
                new BufferedInputStream(new FileInputStream(f)));
        try {
            while (true) {
                String nombreLeido = dis.readUTF();
                dis.readLong();
                dis.readUTF();
                dis.readUTF();
                dis.readUTF();
                if (nombreLeido.equalsIgnoreCase(nombre)) {
                    return true;
                }
            }
        } catch (EOFException e) {
            return false;
        } finally {
            dis.close();
        }
    }

    private void mostrarMensaje(String texto, boolean correcto) {
        mensaje.setText(texto);
        mensaje.getStyleClass().removeAll("ok", "error");
        mensaje.getStyleClass().add(correcto ? "ok" : "error");
    }

    private void limpiarCampos() {
        nombrePais.clear();
        poblacion.clear();
        idioma.clear();
        moneda.clear();
        continente.clear();
        nombrePais.requestFocus();
    }
}