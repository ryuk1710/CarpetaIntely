package com.example.examennelson.util;

import lombok.*;

// Lombok genera por nosotros los getters, setters, toString, equals y hashCode (@Data),
// el constructor vacío (@NoArgsConstructor) y el constructor con los 4 campos (@AllArgsConstructor)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Programador {

    private String correo;
    private String numero;

    private String opcion;

    public Programador(String correo, Object o, Object o1, Object o2) {
    }
}