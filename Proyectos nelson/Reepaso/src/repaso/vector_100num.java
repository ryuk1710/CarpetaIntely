package repaso;

import java.util.Scanner;

public class vector_100num {
    public static void main(String[] args) {
        int numeros[] = new int [100];
        int max = 100,min = 0;
        int num = 0;
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("numero a buscar");
        num = sc.nextInt();
        for (int i = 0; i < numeros.length; i++) {

            numeros[i] = (int) (Math.random()*((max - min) +1)) + min;

        }
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == num){
                count++;
            }

        }
        System.out.println(count);
    }
}
