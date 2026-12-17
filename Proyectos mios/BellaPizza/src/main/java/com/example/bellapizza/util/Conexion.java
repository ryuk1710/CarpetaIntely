package com.example.bellapizza.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
// Datos de conexión a la base de datos MySQL bella_pizza

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/bella_pizza";
    private static final String USER = "root";
    private static final String PASS = "Root1234";//root
    // Abre una conexión nueva en cada llamada; quien la pide la cierra (try-with-resources en los DAO)

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
