package com.example.bellapizza.util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
// Utilidad para consultas que devuelven un único valor numérico (COUNT, SUM...)

public class Consultas {
    // Ejecuta la consulta y devuelve la primera columna de la primera fila (0 si no hay filas)

    public static double escalar(String sql) throws SQLException {
        try (Connection c = Conexion.getConexion();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            return rs.next() ? rs.getDouble(1) : 0;

        }
    }
}
