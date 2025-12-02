import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat dinheiro = new DecimalFormat("R$0.00");
        DecimalFormat perc = new DecimalFormat("0");
        double quantkwh, valor, valorenergia, total, taxa;
        System.out.println("quantos kWh sua casa consome por mês?");
        quantkwh = ler.nextDouble();
        System.out.println("Qual é o valor do kWh?");
        valor = ler.nextDouble();
        valorenergia = quantkwh * valor;
        taxa = valorenergia * 0.05;
        total = valorenergia + taxa;
        System.out.println("Consumo " + perc.format(quantkwh) + "kWh");
        System.out.println("Valor da energia: " + dinheiro.format(valorenergia));
        System.out.println("Taxa de iluminação: " + dinheiro.format(taxa));
        System.out.println("Total a pagar: " + dinheiro.format(total));
        ler.close();
    }
}