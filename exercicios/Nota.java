package exercicios;
import java.util.Scanner;

public class Nota {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite a sua idade: ");
        int idade = leitor.nextInt();
        if(idade >=18){
        System.out.println("Você é maior de idade.");
        }else{
            System.out.println("Você é menor de idade: ");
        }
        System.out.print("Digite a sua nota: ");
        double nota = leitor.nextDouble();
        if(nota >=7){
            System.out.println("Aprovado, Parabéns!!!");
        }else if(nota >=5){
            System.out.println("Recuperação. Ainda dá tempo!");
        }else{
            System.out.println("Reprovado. Não desista!");
        }
        leitor.close();
    }
}