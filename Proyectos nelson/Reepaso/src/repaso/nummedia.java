package repaso;

import java.util.Scanner;

public class nummedia {
    public static void main(String[] args) {
        int [] numeros = new int [5];
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            numeros[i] = sc.nextInt();
            sum = sum + numeros[i];
        }
        sum = sum / 5;
        System.out.println("la media es = " + sum);
        for (int i = 0; i < 5; i++) {
            if (sum < numeros[i]) {
                System.out.println(numeros[i]);

            }

        }

    }
}
