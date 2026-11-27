package repaso;

import java.util.Scanner;

public class ej4repaso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double Constante = 0.3;
        System.out.println("Pon un numero");
        double result = 0;

        double num1 = sc.nextDouble();

        result = num1 * Constante;
        if (result < 4.5 || result > 7.2){
            System.out.println("esta fuera de los limites");
        }else{
            System.out.println("esta dentro");
        }

    }
}
