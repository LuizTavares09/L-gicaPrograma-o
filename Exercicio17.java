import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$0.00");
        double preco, icms, ipi, total;
        System.out.println("Qual é o preço do produto?");
        preco = ler.nextDouble();
        icms = preco * 0.18;
        ipi = preco * 0.04;
        total = preco + icms + ipi;
        System.out.println("Preço do produto: " + df.format(preco));
        System.out.println("ICMS: " + df.format(icms));
        System.out.println("ipi: " + df.format(ipi));
        System.out.println("Preço final: " + df.format(total));
        ler.close();
    }
}
