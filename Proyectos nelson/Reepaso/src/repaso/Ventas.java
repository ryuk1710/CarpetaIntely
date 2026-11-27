package repaso;

import java.util.Scanner;

public class Ventas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numV = 0;
        int num1 = 0;
        int ventas = 0;
        System.out.println("Introduce numero de ventas");
        numV = sc.nextInt();


        for (int i = 0; i < numV; i++) {
            num1 = sc.nextInt();
            ventas += num1;


        }
        System.out.println(ventas);
    }
}
