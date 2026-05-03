package atividades.lista8;

import java.util.Scanner;

public class atv8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int j = 0;
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            j = n * i;
            System.out.println("Tabuada: " + j);
        }
        sc.close();
    }
}

