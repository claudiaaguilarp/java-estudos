package exercicios;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in); 
        System.out.print("Qual o seu nome? ");
        String nome = teclado.nextLine();
        System.out.print("Qual o primeiro número? ");
        double num1 = teclado.nextDouble();
        System.out.print("Qual o segundo nome? ");
        double num2 = teclado.nextDouble();
        double soma = num1 + num2;
        double subtracao = num1 - num2;
        double multiplicacao = num1 * num2;
        double divisao = num1 / num2;

        System.out.println("Olá, " + nome + " aqui estão os resultados: ");
        System.out.printf("%.2f + %.2f = %.2f%n", num1, num2, soma);
        System.out.printf("%.2f - %.2f = %.2f%n", num1, num2, subtracao);
        System.out.printf("%.2f X %.2f = %.2f%n", num1, num2, multiplicacao);
        System.out.printf("%.2f / %.2f = %.2f%n", num1, num2, divisao);

        teclado.close();
    }
}
