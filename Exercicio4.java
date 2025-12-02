import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$0.00");
        double saldoinicial, saque, saldofinal;
        System.out.println("Quantos de dinheiro você tem no banco?");
        saldoinicial = ler.nextDouble();
        System.out.println("Quanto você quer sacar?");
        saque = ler.nextDouble();
        saldofinal = saldoinicial -  saque;
        System.out.println("Voce tinha: " + df.format(saldoinicial));
        System.out.println("Sacou: " + df.format(saque));
        System.out.println("E ficou com: " + df.format(saldofinal));
        ler.close();
    }
}
