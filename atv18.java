package atividades.lista8;

import java.util.Scanner;

public class atv18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, n2, divisao;
        System.out.println("Digite um numero para checar se é primo.");
        divisao = 0;
        n2 = sc.nextInt();
        for (n = n2; n > 0; n--) {
            if (n2 % n == 0) {
                divisao++;
            }
        }
        if (divisao > 2) {
            System.out.println("O numero não é primo");

        } else {
            System.out.println("O numero é primo");
        }
sc.close();
    }
}
