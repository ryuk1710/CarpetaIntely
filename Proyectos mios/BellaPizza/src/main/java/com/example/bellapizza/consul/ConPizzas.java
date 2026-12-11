package com.example.bellapizza.consul;

import com.example.bellapizza.util.Conexion;
import com.example.bellapizza.util.Consultas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
// Acceso a la tabla pizzas: carta del cliente y gestión del propietario

public class ConPizzas {
    // Número de pizzas disponibles en la carta

    public int contarActivas() throws SQLException {
        return (int) Consultas.escalar("SELECT COUNT(*) FROM pizzas WHERE activa = TRUE");
    }
    // Solo las pizzas activas, ordenadas por nombre (carta del cliente)

    public List<Pizzas> listarActivas() throws SQLException {
        List<Pizzas> lista = new ArrayList<>();
        String sql = "SELECT * FROM pizzas WHERE activa = TRUE ORDER BY nombre";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Pizzas(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        rs.getString("imagen"),
                        rs.getBoolean("activa")));
            }
        }
        return lista;
    }
    // Todas las pizzas, activas o no (gestión del propietario)

    public List<Pizzas> listar() throws SQLException {
        List<Pizzas> lista = new ArrayList<>();
        String sql = "SELECT * FROM pizzas ORDER BY id";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Pizzas(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        rs.getString("imagen"),
                        rs.getBoolean("activa")));
            }
        }
        return lista;
    }

    public void insertar(Pizzas p) throws SQLException {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, imagen, activa) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getImagen());
            ps.setBoolean(5, p.isActiva());
            ps.executeUpdate();
        }
    }

    public void modificar(Pizzas p) throws SQLException {
        String sql = "UPDATE pizzas SET nombre = ?, descripcion = ?, precio = ?, imagen = ?, activa = ? WHERE id = ?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getDescripcion());
            ps.setDouble(3, p.getPrecio());
            ps.setString(4, p.getImagen());
            ps.setBoolean(5, p.isActiva());
            ps.setInt(6, p.getId());
            ps.executeUpdate();
        }
    }

    public void darDeBaja(int id) throws SQLException {
        String sql = "UPDATE pizzas SET activa = FALSE WHERE id = ?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
