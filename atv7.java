package atividades.lista8;

import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j = 0;
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            j = j + i;
            System.out.println("Valor da soma: " + j);
        }
        sc.close();
    }
    }
