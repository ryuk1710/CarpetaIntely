package com.example.bellapizza.consul;

public class RankingCliente {
    private int posicion;
    private String nombre;
    private int pizzas;
// Una fila del ranking de clientes: posición, nombre y total de pizzas pedidas

    public RankingCliente(int posicion, String nombre, int pizzas) {
        this.posicion = posicion;
        this.nombre = nombre;
        this.pizzas = pizzas;
    }

    public int getPosicion() {
        return posicion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPizzas() {
        return pizzas;
    }
}