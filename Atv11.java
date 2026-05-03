package Lista8_Para;

import java.util.Scanner;

public class Atv11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int maior;
        maior =0;
        System.out.println("Digite 5 numeros");
        for (int cont=0;cont<5;cont++){
            n = sc.nextInt();
            if (n > maior){
                maior=n;
            }


        }
        System.out.println("O maior numero é " + maior);
        sc.close();
    }
}
