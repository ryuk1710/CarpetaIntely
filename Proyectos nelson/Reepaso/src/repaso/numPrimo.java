package repaso;

public class numPrimo {
    public static void main(String[] args) {
        int num = 0;
        int cont = 0;
        for (int i = 1; i <= num; i++) {
            if (cont <3){
                if (num % i == 0) {
                cont++;
                }
            }else{
                break;
            }

        }
    }
}