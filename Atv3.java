package Lista8_Para;

import java.util.Scanner;

public class Atv3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Escreva um numero para ir dele ate 0");
        n =sc.nextInt();
        for (n=n;n>-1;n--){
            System.out.println("O numero esta em: "+n);}
        sc.close();
    }
}
