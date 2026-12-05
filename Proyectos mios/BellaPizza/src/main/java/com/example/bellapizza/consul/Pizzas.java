package com.example.bellapizza.consul;

import com.example.bellapizza.util.Consultas;
import java.sql.SQLException;
import java.sql.SQLException;

public class Pizzas {

        public int contarActivas() throws SQLException {
            return (int) Consultas.escalar("SELECT COUNT(*) FROM pizzas WHERE activa = TRUE");
        }

}
