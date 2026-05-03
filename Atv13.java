package Lista8_Para;

import java.util.Scanner;

public class Atv13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        int pares;
        int cont;

        System.out.println("digite 10 numeros");
        for (cont = 0; cont < 10; cont++) {
            n = sc.nextInt();
            if (n % 2 == 0) {
                System.out.println("esse numero é par ");
                sc.close();


            }
        }
    }
}
