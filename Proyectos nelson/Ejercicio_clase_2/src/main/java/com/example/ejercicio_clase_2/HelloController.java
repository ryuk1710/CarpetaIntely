package com.example.ejercicio_clase_2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class HelloController {
    public static void main(String[] args) throws FileNotFoundException {
        String fileName = "fichero.bin";
        FileInputStream fis = new FileInputStream(fileName);
    }
}

