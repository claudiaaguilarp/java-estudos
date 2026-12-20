package exercicios;
import java.util.Scanner;
import java.util.Locale;

public class Exercicio {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Digite o primeiro número: ");
        double n1 = teclado.nextDouble();
        System.out.println("Digite o segundo número: ");
        double n2 = teclado.nextDouble();
        double media = (n1 + n2)/2;
        System.out.printf("Média: %.2f ", media);
        teclado.close();
    }
}
