/* Crie um programa que informe qual número é maior */
package exercicios;
import java.util.Scanner;
 
public class Exerc1 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double n1 = entrada.nextDouble();
        System.out.print("Digite o segundo número: ");
        double n2 = entrada.nextDouble();

        if(n1 >n2){
            System.out.printf("Primeiro número: %.2f %n Segundo número: %.2f %n O maior número é o %.2f", n1, n2, n1);
        }else if(n2 > n1){
            System.out.printf("Primeiro número: %.2f %nSegundo número: %.2f %nO maior número é o %.2f", n1, n2, n2);
        }else{
            System.out.printf("Primeiro número: %.2f %nSegundo número: %.2f %nOs números são iguais.", n1, n2);
        }
        entrada.close();
    }
}
