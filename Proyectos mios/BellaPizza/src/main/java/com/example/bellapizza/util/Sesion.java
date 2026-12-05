package com.example.bellapizza.util;
import com.example.bellapizza.usuarios.Cliente;

public class Sesion {

    private static Cliente usuarioActual;

    public static Cliente getUsuarioActual() {
        return usuarioActual;
    }

    public static void setUsuarioActual(Cliente u) {
        usuarioActual = u;
    }

    public static void cerrar() {
        usuarioActual = null;
    }
}
