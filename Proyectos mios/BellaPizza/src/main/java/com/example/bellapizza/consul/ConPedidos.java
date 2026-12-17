package com.example.bellapizza.consul;

import com.example.bellapizza.util.Conexion;
import com.example.bellapizza.util.Consultas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
// Acceso a la tabla pedidos: estadísticas del propietario y pedidos de los clientes

public class ConPedidos {
    // Número total de pedidos

    public int contar() throws SQLException {
        return (int) Consultas.escalar("SELECT COUNT(*) FROM pedidos");
    }
    // Suma de todos los importes (COALESCE evita null si no hay pedidos)

    public double totalImportes() throws SQLException {
        return Consultas.escalar("SELECT COALESCE(SUM(importe), 0) FROM pedidos");
    }
    // Los 5 clientes con más pizzas pedidas

    public List<RankingCliente> topClientes() throws SQLException {
        List<RankingCliente> lista = new ArrayList<>();
        String sql = "SELECT u.nombre, SUM(p.cantidad) AS total "
                + "FROM pedidos p JOIN usuarios u ON u.id = p.id_usuario "
                + "GROUP BY u.id, u.nombre "
                + "ORDER BY total DESC LIMIT 5";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int posicion = 1;
            while (rs.next()) {
                lista.add(new RankingCliente(posicion++, rs.getString("nombre"), rs.getInt("total")));
            }
        }
        return lista;
    }
    // Todos los pedidos, del más reciente al más antiguo (vista del propietario)

    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.id, u.nombre AS cliente, p.fecha, z.nombre AS pizza, "
                + "p.cantidad, p.precio, p.importe, p.estado "
                + "FROM pedidos p "
                + "JOIN usuarios u ON u.id = p.id_usuario "
                + "JOIN pizzas z ON z.id = p.id_pizza "
                + "ORDER BY p.fecha DESC";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Pedido(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getTimestamp("fecha").toLocalDateTime(),
                        rs.getString("pizza"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio"),
                        rs.getDouble("importe"),
                        rs.getString("estado")));
            }
        }
        return lista;
    }

    public void cambiarEstado(int idPedido, String estado) throws SQLException {
        String sql = "UPDATE pedidos SET estado = ? WHERE id = ?";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, estado);
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        }
    }

    // Cada compra es un pedido independiente: cantidad 1, estado inicial Pendiente,
// y el precio se guarda en el momento de la compra
    public void insertar(int idUsuario, Pizzas pizza) throws SQLException {
        String sql = "INSERT INTO pedidos (id_usuario, id_pizza, fecha, cantidad, precio, importe, estado) "
                + "VALUES (?, ?, NOW(), 1, ?, ?, 'Pendiente')";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            ps.setInt(2, pizza.getId());
            ps.setDouble(3, pizza.getPrecio());
            ps.setDouble(4, pizza.getPrecio());
            ps.executeUpdate();
        }
    }
    // Pedidos de un cliente concreto, del más reciente al más antiguo

    public List<Pedido> listarPorCliente(int idUsuario) throws SQLException {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT p.id, u.nombre AS cliente, p.fecha, z.nombre AS pizza, "
                + "p.cantidad, p.precio, p.importe, p.estado "
                + "FROM pedidos p "
                + "JOIN usuarios u ON u.id = p.id_usuario "
                + "JOIN pizzas z ON z.id = p.id_pizza "
                + "WHERE p.id_usuario = ? ORDER BY p.fecha DESC";
        try (Connection c = Conexion.getConexion();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Pedido(
                            rs.getInt("id"),
                            rs.getString("cliente"),
                            rs.getTimestamp("fecha").toLocalDateTime(),
                            rs.getString("pizza"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio"),
                            rs.getDouble("importe"),
                            rs.getString("estado")));
                }
            }
        }
        return lista;
    }
}
