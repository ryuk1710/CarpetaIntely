package com.example.bellapizza.util;

import com.example.bellapizza.usuarios.Cliente;
// Guarda el usuario que ha iniciado sesión, accesible desde cualquier pantalla

public class Sesion {
    // static: hay un único usuario activo para toda la aplicación

    private static Cliente usuarioActual;

    public static Cliente getUsuarioActual() {
        return usuarioActual;
    }

    public static void setUsuarioActual(Cliente u) {
        usuarioActual = u;
    }
    // Cerrar sesión: deja de haber usuario activo

    public static void cerrar() {
        usuarioActual = null;
    }
}
