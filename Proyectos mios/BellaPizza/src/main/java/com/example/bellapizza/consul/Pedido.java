package com.example.bellapizza.consul;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private int id;
    private String cliente;
    private LocalDateTime fecha;
    private String pizza;
    private int cantidad;
    private double precio;
    private double importe;
    private String estado;
// Modelo de un pedido: una fila de la tabla pedidos con los nombres de cliente y pizza ya resueltos

    public Pedido(int id, String cliente, LocalDateTime fecha, String pizza,
                  int cantidad, double precio, double importe, String estado) {
        this.id = id;
        this.cliente = cliente;
        this.fecha = fecha;
        this.pizza = pizza;
        this.cantidad = cantidad;
        this.precio = precio;
        this.importe = importe;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getEstado() {
        return estado;
    }

    // Textos ya formateados para las columnas de la tabla
    public String getFechaTexto() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String getPizzaTexto() {
        return pizza + " x" + cantidad;
    }

    public String getPrecioTexto() {
        return String.format("%.2f €", precio);
    }

    public String getImporteTexto() {
        return String.format("%.2f €", importe);
    }

    public String getPizza() {
        return pizza;
    }
}