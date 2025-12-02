import java.text.DecimalFormat;
import java.util.Scanner;

public class ExemploDecimal {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$0.00");
        double n1, n2, resultado;
        System.out.println("Digite o valor do n1: ");
        n1 = ler.nextDouble();
        System.out.println("Digite o valor do n2: ");
        n2 = ler.nextDouble();
        resultado = n1 / n2;
        System.out.println("O resultado da divisão de n1 por n2 é: " + df.format(resultado));
        ler.close();
    }
}