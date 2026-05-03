package atividades.lista8;

import java.util.Scanner;

public class atv9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fatorial = 1;
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }
        System.out.println("Fatorial: " + fatorial);
        sc.close();
    }
}
