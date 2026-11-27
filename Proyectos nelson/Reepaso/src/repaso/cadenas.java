package repaso;

import java.util.Locale;
import java.util.Scanner;

public class cadenas {
    public static void main(String[] args) {
        String cadena = "";
        String cadnaB = "";
        int cont = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Cadena 1");
        
        cadena = sc.nextLine().toLowerCase();
        System.out.println("Cadena 2");
        cadnaB = sc.nextLine().toLowerCase();
        for (int i = 0; i < cadena.length(); i++) {

            for (int j = 0; j < cadnaB.length(); j++) {
               if (cadena.charAt(i) == cadnaB.charAt(j)){
                   cont++;
                }
            }
            
        }
        System.out.println(cont);
    }
}
