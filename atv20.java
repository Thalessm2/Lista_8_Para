package atividades.lista8;

import java.util.Scanner;

public class atv20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,cont1=0,cont2=0;
        System.out.println("Digite as notas");
        for (int n2=0;n2<10;n2++){
            n= sc.nextInt();
            if (n>=7){
                cont1++;
            }else {
                cont2++;
            }

        }
        System.out.println("aprovados:"+cont1);
        System.out.println("Reprovados:"+cont2);
        sc.close();
    }
}
