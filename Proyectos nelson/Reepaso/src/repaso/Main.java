package repaso;

import java.util.Scanner;
public class Main {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = 0;
        int contad = 0;
        System.out.println("Pon un numero en pantalla ");
        num = sc.nextInt();


        if (num % 2 == 0){
            contad++;
            System.out.println("El numero es par ");
        }
        if (num % 7 == 0){
             contad++;
            System.out.println("El numero es multiplo de 7");
        }
        System.out.printf("las coincidencias son " + contad);
        sc.close();
    }
}