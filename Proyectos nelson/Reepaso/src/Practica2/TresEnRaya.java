package Practica2;

import java.util.Scanner;

public class TresEnRaya {
    public static void main(String[] args) {
        int matriz[][] = new int[3][3];
        boolean repite = true;
        int opcion = 0;
        int fila = 0;
        int columna = 0;
        int jugador = 1;
        int turnos = 0;
        Scanner sc = new Scanner(System.in);
        //Eleccion de modo
        System.out.println("1-Pj vs Pj\n2-Pj vs Ia");
        opcion = sc.nextInt();

        do {
            if (jugador == 1 || opcion == 1) {


                System.out.println("Turno del jugador" + jugador);
                //comprobacion de errores
                //Elegir fila
                do {
                    System.out.println("Elige la fila");
                    fila = sc.nextInt();
                    if (fila < 1 || fila > 3) {
                        System.out.println("ERROR: La posicion tiene que estar entre 1 y 3\n");
                    }

                } while (fila < 1 || fila > 3);
                //Elegir columna
                do {
                    System.out.println("Elige la columna");
                    columna = sc.nextInt();
                    if (columna < 1 || columna > 3) {
                        System.out.println("ERROR: La posicion tiene que estar entre 1 y 3\n");
                    }
                } while (columna < 1 || columna > 3);
                fila--;
                columna--;
                if (matriz[fila][columna] == 0) {
                    matriz[fila][columna] = jugador;
                    turnos++;
                } else {
                    System.out.println("Esa casilla ya está cubierta");
                    continue;
                }
                //IA
            } else {
                do {
                    fila = (int) (Math.random() * 3);
                    columna = (int) (Math.random() * 3);
                } while (matriz[fila][columna] != 0);

                matriz[fila][columna] = 2;
                turnos++;

                System.out.println("La IA ha jugado");

            }

            for (int i = 0; i < matriz.length; i++) {

                for (int j = 0; j < matriz.length; j++) {

                    System.out.print(matriz[i][j] + "\t");
                }
                System.out.println("\n");
            }
            // Comprobar filas -
            for (int i = 0; i < matriz.length; i++) {
                if (matriz[i][0] == 1 && matriz[i][1] == 1 && matriz[i][2] == 1) {
                    System.out.println("¡Has ganado!" + jugador + "!");
                    repite = false;
                }
            }

            // Comprobar columnas |
            for (int j = 0; j < matriz.length; j++) {
                if (matriz[0][j] == 1 && matriz[1][j] == 1 && matriz[2][j] == 1) {
                    System.out.println("¡Has ganado!" + jugador + "!");
                    repite = false;
                }
            }

            // Comprobar diagonal \
            if (matriz[0][0] == 1 && matriz[1][1] == 1 && matriz[2][2] == 1) {
                System.out.println("¡Has ganado!" + jugador + "!");
                repite = false;
            }

            // Comprobar diagonal /
            if (matriz[0][2] == 1 && matriz[1][1] == 1 && matriz[2][0] == 1) {
                System.out.println("¡Has ganado!" + jugador + "!");
                repite = false;
            }
            if (turnos == 9 && repite) {
                System.out.println("Empate!!");
                repite = false;
            }
            if (repite) {

                if (jugador == 1) {
                    jugador = 2;
                } else {
                    jugador = 1;
                }
            }

        } while (repite);
        sc.close();
    }
}
