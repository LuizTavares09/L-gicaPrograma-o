import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double real, dolar;
        System.out.println("Quantos reais você possui?");
        real = ler.nextDouble();
        System.out.println("Qual é a atual cotação do dolar?");
        dolar = ler.nextDouble();
        System.out.println("Você pode comprar U$" + (real / dolar) + " dolares");
        ler.close();
    }
}
