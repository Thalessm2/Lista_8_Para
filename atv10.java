package atividades.lista8;

import java.util.Scanner;

public class atv10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double soma = 0;
        int quantidade = 5;
        System.out.println("Digite 5 numeros");

        for (int i = 1; i <= quantidade; i++) {
            soma += sc.nextDouble();
        }
        double media = soma / quantidade;
        System.out.println("A média é: " + media);
        sc.close();
    }
}