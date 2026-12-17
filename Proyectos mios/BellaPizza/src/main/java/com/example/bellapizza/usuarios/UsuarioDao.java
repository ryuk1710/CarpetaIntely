package com.example.bellapizza.usuarios;

import com.example.bellapizza.usuarios.Cliente;
import com.example.bellapizza.util.Conexion;
import com.example.bellapizza.util.Consultas;
import javafx.fxml.FXML;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
// Acceso a la tabla usuarios: login, registro, perfil y gestión de clientes

public class UsuarioDao {
    // Clientes activos (no cuenta al propietario ni a los dados de baja)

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
    // Comprueba si el nombre de usuario ya está cogido (incluye cuentas dadas de baja)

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
    // Alta de un cliente nuevo: el tipo y el estado activo se fijan siempre aquí

    public void registrarCliente(Cliente u) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre, usuario, email, password, tipo, activo) "
                + "VALUES (?, ?, ?, ?, 'cliente', TRUE)";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getUsuario());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getPassword());
            ps.executeUpdate();
        }
    }
    // Convierte la fila actual del ResultSet en un Cliente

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
    // Clientes activos ordenados por nombre (pantalla del propietario)

    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE tipo = 'cliente' AND activo = TRUE ORDER BY nombre";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cliente(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("tipo"),
                        rs.getBoolean("activo")));
            }
        }
        return lista;
    }

    // Baja lógica: el login ya filtra por activo = TRUE, así que no podrá volver a entrar

    public void darDeBajaCliente(int id) throws SQLException {
        String sql = "UPDATE usuarios SET activo = FALSE WHERE id = ? AND tipo = 'cliente'";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    // Se usa antes de registrar un pedido, por si la cuenta se dio de baja con la sesión abierta

    public boolean estaActivo(int id) throws SQLException {
        String sql = "SELECT 1 FROM usuarios WHERE id = ? AND activo = TRUE";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void actualizarPerfil(int id, String nombre, String usuario,
                                 String email, String password) throws SQLException {
        String sql = "UPDATE usuarios SET nombre = ?, usuario = ?, email = ?, password = ? WHERE id = ?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, usuario);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setInt(5, id);
            ps.executeUpdate();
        }
    }

}
