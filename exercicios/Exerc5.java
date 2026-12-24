package exercicios;

import java.util.Scanner;

public class Exerc5 {
    public static void main(String[] args){
        Scanner sc = new  Scanner(System.in);
        System.out.print("Digite a primeira nota:  ");
        double nota1 = sc.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();

        double media = (nota1 + nota2)/2;

        System.out.println(nota1+ " "+ nota2);
        System.out.printf("Média: %.1f", media);

        sc.close();
    }
}
