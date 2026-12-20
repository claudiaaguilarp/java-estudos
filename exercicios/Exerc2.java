package exercicios;
import  java.util.Scanner;
//Escreva um programa para verificar se o número é impar ou par
public class Exerc2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Informe o número para saber se é par ou impar: ");
        double numero = teclado.nextDouble();

        if(numero % 2 == 0){
            System.out.printf("O número informado foi %.2f%nEste número é par!", numero);
        }else{
            System.out.printf("O númdro informado foi %.2f%nEste número é impar!", numero);
        }
        teclado.close();
    }
}
