package exercicios;
import java.util.Scanner;

public class Exerc4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Entre com cinco números: ");
        int num1 = entrada.nextInt();
        int num2 = entrada.nextInt();
        int num3 = entrada.nextInt();
        int num4 = entrada.nextInt();
        int num5 = entrada.nextInt();
        int soma = num1 + num2 + num3 + num4 + num5;
        double media = soma / 5;
        
        System.out.printf("A soma de 5 números é : %d", soma);
        System.out.printf("A média é: %.2f", media);
        entrada.close();         
    }
}