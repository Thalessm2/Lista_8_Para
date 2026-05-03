package Lista8_Para;

import java.util.Scanner;

public class Atv15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int cont;
        int maior = 0;
        System.out.println("Digite 8 numeros");
        for (cont = 0; cont < 8; cont++) {
            n = sc.nextInt();
            if (n > 50) {
                maior++;
            }
        }
        System.out.println("os numeros maiores que 50 são: " + maior);
        sc.close();
    }
}

