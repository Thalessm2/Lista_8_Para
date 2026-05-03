package Lista8_Para;

import java.util.Scanner;

public class Atv14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int cont;
        int soma = n;
        System.out.println("Digite 6 numeros");
        for (cont = 0; cont < 6; cont++) {
            n = sc.nextInt();
            if (n > 1) {
                soma = (n + soma);
            }
        }
        System.out.println("A soma de todos os numeros positivos é: " + soma);
        sc.close();
    }
}
