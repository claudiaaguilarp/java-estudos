package exercicios;

import java.util.Scanner;

public class Exerc6 {
    public static void  main(String[] args){
        Scanner sc = new  Scanner(System.in);
        int n = 1;
        int soma = 0;
        int pares = 0;

        while (n < 6) {
            System.out.printf("Digite o %dº número: ", n);
            int num = sc.nextInt();
            soma += num;

            if(num % 2 == 0) pares++;
            n+=1;       
        }
        System.out.printf("Soma: %d\n", soma);
        System.out.printf("Pares: %d\n", pares);
        sc.close();
    }
    
}
