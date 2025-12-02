import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$0.00");
        int quantidade;
        double preco, precofinal;
        System.out.println("Quantos chocolates voce comprou?");
        quantidade = ler.nextInt();
        System.out.println("Qual o preço de cada chocolate?");
        preco = ler.nextDouble();
        precofinal = quantidade * preco;
        System.out.println("O preço final da compra será: " + df.format(precofinal));
        ler.close();
    }
}
