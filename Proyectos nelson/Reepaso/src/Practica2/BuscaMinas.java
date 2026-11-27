package Practica2;

import java.lang.Thread;
import java.util.Scanner;

public class BuscaMinas {
    public static void main(String[] args) throws InterruptedException {
        //Variables
        int[][] matriz = new int[10][10];
        int[][] matriz2 = new int[10][10];
        int Dificultad = 0;
        double porcen = 0;
        int cont1 = 0;
        int cont2 = 0;
        int eleccionX = 0;
        int eleccionY = 0;
        int max = 10;
        int min = 0;

        Scanner sc = new Scanner(System.in);
//Introduccion mas seleccion de dificultad
        System.out.println("Bienvenido a BUSCAMINAS");
        System.out.println("Elige la dificultad \n1-Facil\n2-Medio\n3-Dificil");
        Dificultad = sc.nextInt();
        switch (Dificultad) {
            case 1:
                porcen = 0.10;
                break;
            case 2:
                porcen = 0.30;
                break;
            case 3:
                porcen = 0.50;
                break;

        }

      /*  Explicacion Nelson
        int numMinas = 50;
        int contMinas = 0;


        do{
            int filas = 0;
            int columnas = 0;

            do{
                filas = (int)(Math.random() * (9 - 0 + 1)) + 0;
                columnas = (int)(Math.random() * (9 - 0 + 1)) + 0;

            }while(matriz[filas][columnas] == 1);

            matriz[filas][columnas] = 1;
            contMinas++;

        }while(contMinas  < numMinas);
*/


        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                if (Math.random() < porcen) {
                    matriz[i][j] = 1;

                }
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
        //Hacemos q pasen los 3 segundos
        Thread.sleep(3000);
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
        //Seleccionamos la csilla que queremos ver
        System.out.println("Elige una casilla en la q buscar una mina \nEl primer numero sera la X y el segundo sera la Y");
        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2.length; j++) {

                matriz2[i][j] = 0;

                System.out.print(matriz2[i][j] + " ");
            }
            System.out.println(" ");
        }
        do {
            do {


                System.out.println("\n Elige la X");
                eleccionX = sc.nextInt();
                System.out.println("\n Elige la Y");
                eleccionY = sc.nextInt();
                if (eleccionX < 1 || eleccionX > 10 || eleccionY < 1 || eleccionY > 10) {
                    System.out.println("ERROR: La posicion tiene que estar entre 1 y 10");
                }
            } while (eleccionX < 1 || eleccionX > 10 || eleccionY < 1 || eleccionY > 10);
            eleccionX--;
            eleccionY--;
            //Resultado
            if (matriz[eleccionX][eleccionY] == 1) {
                System.out.println("BOOOOM!!!!");
                break;
            } else {
                System.out.println("Limpio sigue jugando");
                cont2++;
            }

        } while (cont2 != 10);
        System.out.println("Comprueba tu resultado si no te fias");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(" ");
        }
        sc.close();
    }

}
