package repaso;

public class numAlea {
    public static void main(String[] args) {
        int max = 10;
        int min = 5;
        int Factorial = 1;
        int numeroAleatorio = (int) (Math.random()*((max - min) +1)) + min;

        for (int i = 1; i <= numeroAleatorio; i++) {
            Factorial = Factorial * i;

        }
        System.out.println(Factorial);
    }
}
