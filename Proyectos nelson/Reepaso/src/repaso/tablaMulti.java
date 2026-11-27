package repaso;

public class tablaMulti {
    public static void main(String[] args) {
        int num = 0;
        for (int m = 1; m <= 5 ; m++) {
            System.out.println("Tabla del " + m + "\n");

            for (int i = 0; i <= 10; i++) {
                System.out.println(m + " por " +i + " = " + (i*m));
            }
            System.out.println();
        }
    }
}
