package Practica1;

import java.util.Random;
import java.util.Scanner;

public class PPTLS {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        boolean continuar = true;
        int victoriasJugador1 = 0;
        int victoriasJugador2 = 0;
        int jugador1 = 0;
        int jugador2 = 0;
        int modo = 0;
        int numPart = 0;

        do {

            System.out.println("¿Cuántas rondas quieres jugar?");
            numPart = sc.nextInt();

            System.out.println("""
                    
                    Bienvenido a Piedra, Papel, Tijera, Lagarto, Spock
                    
                    Las reglas son:
                    
                    🪨 La piedra aplasta a la tijera y aplasta al lagarto.
                    📄 El papel cubre a la piedra y refuta a Spock.
                    ✂️ La tijera corta el papel y decapita al lagarto.
                    🦎 El lagarto se come el papel y envenena a Spock.
                    🖖 Spock rompe la piedra y destruye la tijera.
                    """);

            // Elegir modo de juego
            System.out.println("Elige el modo de juego:");
            System.out.println("1. Jugador vs Máquina"+ "\n" + "¡La revolucion de las maquinas!");
            System.out.println("2. Jugador vs Jugador"+ "\n" + "¡Spok vs Los Klingon!");

             modo = sc.nextInt();

            for (int j = 0; j < numPart; j++) {

                System.out.println("\nRonda " + (j + 1));

                // JG 1
                System.out.println("\nJugador 1, elige una opción:");
                mostrarOpciones();

                jugador1 = sc.nextInt();

                // MODO JG VS IA
                if (modo == 1) {

                    jugador2 = random.nextInt(5) + 1;

                    System.out.println("La máquina ha elegido: "
                            + nombreOpcion(jugador2));

                    // MODO JG VS JG
                } else {


                    for (int i = 0; i < 30; i++) {
                        System.out.println();
                    }

                    System.out.println("Jugador 2, elige una opción:");
                    mostrarOpciones();

                    jugador2 = sc.nextInt();
                }

                // Mostrar las elecciones
                System.out.println("\nJugador 1 ha elegido: "
                        + nombreOpcion(jugador1));

                if (modo == 1) {
                    System.out.println("La máquina ha elegido: "
                            + nombreOpcion(jugador2));
                } else {
                    System.out.println("Jugador 2 ha elegido: "
                            + nombreOpcion(jugador2));
                }

                // Comprobar resultado
                int resultado = comprobarGanador(jugador1, jugador2);

                if (resultado == 0) {

                    System.out.println("¡Empate! \n sois igual de desafortunados :(");

                } else if (resultado == 1) {

                    System.out.println("¡Gana el Jugador 1!");
                    victoriasJugador1++;

                } else {

                    if (modo == 1) {
                        System.out.println("¡Ha ganado la máquina! \n skill issue supongo...");
                    } else {
                        System.out.println("¡Gana el Jugador 2!");
                    }

                    victoriasJugador2++;
                }
            }

            // Resultado
            System.out.println("\n===== RESULTADO FINAL =====");

            System.out.println("Victorias del Jugador 1: "
                    + victoriasJugador1);

            if (modo == 1) {
                System.out.println("Victorias de la máquina: "
                        + victoriasJugador2);
            } else {
                System.out.println("Victorias del Jugador 2: "
                        + victoriasJugador2);
            }

            if (victoriasJugador1 > victoriasJugador2) {

                System.out.println("¡El Jugador 1 ha ganado la partida!");

            } else if (victoriasJugador2 > victoriasJugador1) {

                if (modo == 1) {
                    System.out.println("La máquina ha ganado la partida.");
                } else {
                    System.out.println("¡El Jugador 2 ha ganado la partida!");
                }

            } else {

                System.out.println("La partida ha terminado en empate.");
            }

            sc.nextLine();

            System.out.print("\n¿Quieres continuar? (si/no): ");
            String respuesta = sc.nextLine();

            continuar = respuesta.equalsIgnoreCase("si");

        } while (continuar);

        sc.close();
    }


    // Muestra las opciones
    public static void mostrarOpciones() {

        System.out.println("1. Piedra");
        System.out.println("2. Papel");
        System.out.println("3. Tijera");
        System.out.println("4. Lagarto");
        System.out.println("5. Spock");
    }


    // Devuelve
    // el nombre de la opción
    public static String nombreOpcion(int opcion) {

        switch (opcion) {
            case 1:
                return "Piedra";
            case 2:
                return "Papel";
            case 3:
                return "Tijera";
            case 4:
                return "Lagarto";
            case 5:
                return "Spock";
            default:
                return "Opción desconocida";
        }
    }


    // Devuelve:
    // el numero de jugador q gano o el empate
    public static int comprobarGanador(int jugador1, int jugador2) {

        if (jugador1 == jugador2) {
            return 0;
        }

        if (
                (jugador1 == 1 && (jugador2 == 3 || jugador2 == 4)) ||
                        (jugador1 == 2 && (jugador2 == 1 || jugador2 == 5)) ||
                        (jugador1 == 3 && (jugador2 == 2 || jugador2 == 4)) ||
                        (jugador1 == 4 && (jugador2 == 2 || jugador2 == 5)) ||
                        (jugador1 == 5 && (jugador2 == 1 || jugador2 == 3))
        ) {
            return 1;
        }

        return 2;
    }
}
