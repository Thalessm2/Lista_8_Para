package atividades.lista8;

public class atv16 {
    public static void main(String[] args) {
        int n=0,n2=1,soma;
        for (int cont=1;cont<9;cont++){
            soma = n + n2;
            System.out.println(n+"+"+n2+"="+soma);
            n=n2;
            n2=soma;
        }
    }
}
