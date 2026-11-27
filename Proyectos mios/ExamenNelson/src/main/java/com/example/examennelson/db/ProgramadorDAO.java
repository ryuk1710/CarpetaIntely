package com.example.examennelson.db;

import com.db4o.ObjectContainer;
import com.db4o.ObjectSet;
import com.example.examennelson.util.Programador;
import com.example.examennelson.util.ConexionDb4o;

import java.util.ArrayList;
import java.util.List;

public class ProgramadorDAO extends Programador {
    ConexionDb4o conexionDb4o;

    // Guarda un programador nuevo
    public void registro(Programador u) {
        conexionDb4o = new ConexionDb4o();
        ObjectContainer bd = conexionDb4o.abrirConexion();
        try {
            bd.store(u);

        }finally {
            bd.commit();
            bd.close();
        }

    }


    // Indica si ya existe un usuario con ese nombre
    public boolean buscarPorCorreo(String correo) {
        conexionDb4o = new ConexionDb4o();
        ObjectContainer bd = conexionDb4o.abrirConexion();

        ObjectSet<Programador> resultado = bd.queryByExample(correo);
        if (resultado.hasNext()){
            bd.close();
            return true;
        }
        bd.close();
        return false;

    }



    // Lista los programadores de un lenguaje, o todos si el filtro es "Todos"
    public List<Programador> lista(){
        conexionDb4o = new ConexionDb4o();
        ObjectContainer bd = conexionDb4o.abrirConexion();
        try {
            Programador plantilla;
                plantilla = new Programador();
            ObjectSet<Programador> resultado = bd.queryByExample(plantilla);

            // Se copia a una lista normal antes de cerrar la conexión
            List<Programador> lista = new ArrayList<>();
            while (resultado.hasNext()){
                Programador p = resultado.next();
            }
            return lista;
        }finally {
            bd.close();
        }
    }

    public List<Programador> crearProg() {
        conexionDb4o = new ConexionDb4o();
        ObjectContainer bd = conexionDb4o.abrirConexion();
        Programador plantilla;
        plantilla = new Programador(getCorreo(),getNumero(),getOpcion());
        ObjectSet<Programador> resultado = bd.queryByExample(plantilla);
        return resultado;
    }
}


