import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Empleado> empleados = new ArrayList<>();

    public static void main(String[] args) {

        // ---- Leer programadores.txt ----
        try {
            BufferedReader br = new BufferedReader(new FileReader("src/fichero/programadores.txt"));
            String linea = br.readLine();
            while (linea != null) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                int salario = Integer.parseInt(partes[2]);
                String lenguaje = partes[3];
                empleados.add(new Programador(id, nombre, salario, lenguaje));
                linea = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
        } catch (IOException e) {
            System.out.println("Error al leer programadores.txt");
        }

        // ---- Leer diseñadores.txt ----
        try {
            BufferedReader br = new BufferedReader(new FileReader("src/fichero/diseñadores.txt"));
            String linea = br.readLine();
            while (linea != null) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                int salario = Integer.parseInt(partes[2]);
                String herramienta = partes[3];
                empleados.add(new Disenador(id, nombre, salario, herramienta));
                linea = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
        } catch (IOException e) {
            System.out.println("Error al leer diseñadores.txt");
        }

        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE EMPLEADOS =====");
            System.out.println("1- Alta de empleado (Programador/Diseñador)");
            System.out.println("2- Listar empleados");
            System.out.println("3- Listar empleados programadores");
            System.out.println("4- Listar empleados diseñadores");
            System.out.println("5- Salir");
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    alta();
                    break;
                case 2:
                    listar(0);
                    break;
                case 3:
                    listar(1);
                    break;
                case 4:
                    listar(2);
                    break;
                case 5:
                    guardar();
                    System.out.println("Datos guardados.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    static void alta() {
        System.out.println("1- Programador");
        System.out.println("2- Diseñador");
        int tipo = leerEntero("Tipo de empleado: ");

        int id = leerEntero("ID: ");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        int salario = leerEntero("Salario: ");

        if (tipo == 1) {
            System.out.print("Lenguaje principal: ");
            String lenguaje = sc.nextLine();
            empleados.add(new Programador(id, nombre, salario, lenguaje));
        } else if (tipo == 2) {
            System.out.print("Herramienta de diseño: ");
            String herramienta = sc.nextLine();
            empleados.add(new Disenador(id, nombre, salario, herramienta));
        } else {
            System.out.println("Tipo no válido.");
        }
    }

    // 0 = todos, 1 = programadores, 2 = diseñadores
    static void listar(int filtro) {
        boolean hay = false;
        for (Empleado e : empleados) {
            if (filtro == 0
                    || (filtro == 1 && e instanceof Programador)
                    || (filtro == 2 && e instanceof Disenador)) {
                System.out.println(e.toString());
                hay = true;
            }
        }
        if (!hay) {
            System.out.println("No hay empleados que mostrar.");
        }
    }

    static void guardar() {
        try {

            PrintWriter pw1 = new PrintWriter(new FileWriter("src/fichero/programadores.txt",true));
            PrintWriter pw2 = new PrintWriter(new FileWriter("src/fichero/diseñadores.txt",true));

            for (Empleado e : empleados) {
                if (e instanceof Programador) {
                    Programador p = (Programador) e;
                    pw1.println(p.getId() + ";" + p.getNombre() + ";"
                            + p.getSalario() + ";" + p.getLenguajePrincipal());
                } else if (e instanceof Disenador) {
                    Disenador d = (Disenador) e;
                    pw2.println(d.getId() + ";" + d.getNombre() + ";"
                            + d.getSalario() + ";" + d.getHerramientaDiseno());
                }
            }

            pw1.close();
            pw2.close();
        } catch (IOException ex) {
            System.out.println("Error al guardar: " + ex.getMessage());
        }
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero.");
            }
        }
    }
}