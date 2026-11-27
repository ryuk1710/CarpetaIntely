package repaso;

import java.util.Locale;
import java.util.Scanner;

public class cad_cara {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cad = "";
        String frase2 = "";
        int cont = 0;
        System.out.println("pon una cadena de caracteres");
        cad = sc .nextLine().toLowerCase();
        frase2 = cad;
        for (int i = 0; i < cad.length(); i++) {
            if (    cad.charAt(i) == 'a'||
                    cad.charAt(i) == 'e'||
                    cad.charAt(i) == 'i'||
                    cad.charAt(i) == 'o'||
                    cad.charAt(i) == 'u'){
            cont++;
            }

        }System.out.println(frase2);
        System.out.println("num de vocales " + cont);
    }
}
