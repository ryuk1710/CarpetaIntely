package com.example.bellapizza.usuarios;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.util.Conexion;
import com.example.bellapizza.util.Consultas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDao {

    public int contarClientes() throws SQLException {
        return (int) Consultas.escalar(
                "SELECT COUNT(*) FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE");
    }
    // Devuelve el usuario si las credenciales son correctas y está activo; si no, null
    public static Cliente login(String usuario, String password) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ? AND activo = TRUE";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return crearUsuario(rs);
                }
            }
        }
        return null;
    }

    public boolean existeUsuario(String usuario) throws SQLException {
        String sql = "SELECT 1 FROM usuarios WHERE usuario = ?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void registrarCliente( Cliente u) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, usuario, email, password, tipo, activo)" + "VALUES (?, ?, ?, ?, 'cliente', TRUE)";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.executeUpdate();
        }
    }

    private static Cliente crearUsuario(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("usuario"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("tipo"),
                rs.getBoolean("activo"));
    }

}
