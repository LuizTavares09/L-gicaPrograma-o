import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valor, porc, desconto, precofinal;
        System.out.println("Qual é o valor do produto?");
        valor = ler.nextDouble();
        System.out.println("Qual é a porcentagem de desconto que você receberá?");
        porc = ler.nextDouble();
        desconto = valor * (porc / 100);
        precofinal = valor - desconto;
        System.out.println("O preço final será: " + din.format(precofinal));
        ler.close();
    }
}