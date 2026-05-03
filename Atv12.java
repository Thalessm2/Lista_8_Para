package Lista8_Para;

import java.util.Scanner;

public class Atv12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int menor;
        menor=0;
        System.out.println("Digite 5 numeros");
        for (int cont=0; cont < 5; cont++) {
            n = sc.nextInt();
            menor = n;
            if (n < menor) {
                menor = n;
            }
        }
        System.out.println("O menor numero é " + menor);
        sc.close();


    }
}
