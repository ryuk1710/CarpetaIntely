package repaso;

import java.util.Scanner;

public class SumaNumeros {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int num1 = sc.nextInt();

        for (int i = 0 ; i < num1 - 1 ; i++) {
            System.out.println(i + 1);

        }
    }
}
