package exercicios;
import java.util.Scanner;

public class Exerc3 {
    public static void main(String[] args) {
        Scanner inf = new Scanner(System.in);
        System.out.print("Informe a quantidade do produto: ");
        int qtd = inf.nextInt();
        System.out.print("Informe o valor do produto: ");
        double valor = inf.nextDouble();
        double compra = qtd * valor;

        if(qtd > 100){
            double desconto = compra *0.10;
            double total = compra - desconto;
            System.out.printf("Quantidade comprada: %d%nValor do produto: %.2f%n", qtd, valor);
            System.out.printf("Você comprou mais que 100 unidades e terá o desconto, valor a pagar R$ %.2f", total);
        }else if(qtd == 100){
            System.out.printf("Quantidade comprada: %d%nValor do produto: %.2f%n", qtd, valor);
            System.out.printf("Você ainda está sem desconto, compre mais 1 unidade para conseguir o desconto!%n");
            System.out.printf("Por enquanto o valor total da sua compra é %.2f", compra);
        }else{
            int faltaParaDesconto = 101-qtd;
            System.out.printf("Quantidade comprada: %d%nValor do produto: %.2f%n", qtd, valor);
            System.out.printf("Você ainda está sem desconto, compre mais %d unidade(s) para conseguir o desconto!%n", faltaParaDesconto);
            System.out.printf("Por enquanto o valor total da sua compra é %.2f", compra);

        }
        inf.close();
    }
}
