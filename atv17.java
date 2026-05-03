package atividades.lista8;

import java.util.Scanner;

public class atv17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,divisao,divisor;
        System.out.println("Digite um numero para checar seus divisores.");
        n= sc.nextInt();
        for (divisor=1;divisor<n;divisor++){
            divisao=n/divisor;
            if (n % divisor==0){
                System.out.println(n+ ":" +divisor+ "="+ divisao);

            }

        }
        sc.close();
    }
}
