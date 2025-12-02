import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valoremprestimo, percjuros, valorjuros, quantmeses, valortotal;
        System.out.println("Qual é o valor do emprestimo?");
        valoremprestimo = ler.nextDouble();
        System.out.println("Quantos meses para você pagar?");
        quantmeses = ler.nextDouble();
        System.out.println("Qual é o percentual dos juros por mês?");
        percjuros = ler.nextDouble();
        valorjuros = (valoremprestimo * percjuros * quantmeses) / 100;
        valortotal = valoremprestimo + valorjuros;
        System.out.println("Valor do emprestimo: " + din.format(valoremprestimo));
        System.out.println("Valor dos juros: " + din.format(valorjuros));
        System.out.println("Valor total: " + din.format(valortotal));
        ler.close();
    }
}