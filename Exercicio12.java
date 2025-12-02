import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat porc = new DecimalFormat("0");
        DecimalFormat dinheiro = new DecimalFormat("R$0.00");
        double valor, porcgorjeta, gorjeta, precofinal;
        System.out.println("Qual é o valor da conta?");
        valor = ler.nextDouble();
        System.out.println("Quantos porcento você quer dar de gorjeta ao garçom?");
        porcgorjeta = ler.nextDouble();
        gorjeta = valor * (porcgorjeta / 100);
        System.out.println("Se o valor da conta foi " + dinheiro.format(valor) + " e você quer dar " + porc.format(porcgorjeta) + "% de gorjeta para o garçom");
        System.out.println("você deverá dar: " + dinheiro.format(gorjeta) + " para o garçom");
        precofinal = valor + gorjeta;
        System.out.println("O valor total a ser pago será: " + dinheiro.format((precofinal)));
        ler.close();
    }
}
