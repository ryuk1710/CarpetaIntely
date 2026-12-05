package com.example.bellapizza.consul;

import com.example.bellapizza.util.Consultas;

import java.sql.SQLException;

public class Pedidos {
    public int contar() throws SQLException {
        return (int) Consultas.escalar("SELECT COUNT(*) FROM pedidos");
    }

    public double totalImportes() throws SQLException {
        return Consultas.escalar("SELECT COALESCE(SUM(importe), 0) FROM pedidos");
    }
}
