package repaso;

public class GTA {
    public static void main(String[] args) {
        int[][] tabla = new int[10][10];
        for (int fila = 0; fila < tabla.length; fila++) {
            for (int columna = 0; columna < tabla[fila].length; columna++) {
                tabla[fila][columna] = 1;
                System.out.print(columna);
            }
            System.out.println();
        }
    }
}
