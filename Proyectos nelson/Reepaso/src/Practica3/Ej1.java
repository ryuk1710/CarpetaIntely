package Practica3;

import java.io.*;
import java.nio.file.Files;
import java.util.Scanner;

public class Ej1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int desde = 1;
        int hasta = 0;
        String fichero = "src\\Practica3\\Notas.txt";
        do {


       mostrarMenu();
        opcion = sc.nextInt();

        switch (opcion){
            case 1:
                opcion1(sc,fichero);
                break;

            case 2:
                opcion2(fichero,desde,fichero.length());
                break;
            case 3:
                System.out.println("Hasta q linea quieres leer?");
                hasta = sc.nextInt();
                opcion2(fichero,desde,hasta);
                break;
            case 4:
                System.out.println("Desde donde quieres leer?");
                desde = sc.nextInt();
                opcion2(fichero,desde,Integer.MAX_VALUE);
                break;

            case 5:
                System.out.print("Desde qué línea quieres leer? ");
                desde = sc.nextInt();

                System.out.print("Hasta qué línea quieres leer? ");
                hasta = sc.nextInt();


                opcion2(fichero,desde,hasta);
                break;

            case 6:

                break;
        }
    }while (opcion !=6);




    }
    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- MENÚ DIARIO PERSONAL ---");
        System.out.println("1. Añadir notas al diario");
        System.out.println("2. Leer el diario completo");
        System.out.println("3. Leer hasta que líneas se quiere leer");
        System.out.println("4. Leer desde que líneas se quiere leer");
        System.out.println("5. Leer rango de líneas (desde / hasta)");
        System.out.println("6. Salir");
        System.out.print("Elie una opción: ");
    }
    private static void opcion1(Scanner sc, String fichero) {
        System.out.println("Escribe las notas que quieres añadir, FIN para terminar");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fichero, true))) {
            while (true) {
                String nota = sc.nextLine();
                if (nota.trim().equalsIgnoreCase("FIN")) {
                    break;
                }
                bw.write(nota);
                bw.newLine();
                System.out.println("Nota guardada");
            }
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }
    }
    private static void opcion2(String fichero, int desde,int hasta) {
        if (desde < 1 || desde > hasta) {
            System.out.println("Numero no válido");
            return;
        }
        try {
            FileReader fr = new FileReader(fichero);
            BufferedReader br = new BufferedReader(fr);
            String linea = "";
            int numLinea = 0;
            boolean contenido = false;
            while ((linea = br.readLine()) != null && numLinea < hasta) {
                numLinea++;
                if (numLinea >= desde) {
                    System.out.println(numLinea + ": " + linea);
                    contenido = true;
                }

            }
            if (!contenido) {
                System.out.println("No hay líneas en ese rango");
            }

        }catch (FileNotFoundException e){
            System.out.println("El diario todavía no existe. Añade alguna nota primero.");
        } catch (IOException e) {
            System.out.println("Error al leer el fichero");
        }
    }
}
