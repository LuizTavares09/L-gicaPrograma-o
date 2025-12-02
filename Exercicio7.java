import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int bola;
        double preco;
        System.out.println("Qual é o preço do sorvete?");
        preco = ler.nextDouble();
        System.out.println("Quantas bolas de sorvete você irá querer?");
        bola = ler.nextInt();
        System.out.println("O preço final será: " + (bola * preco));
        ler.close();
    }
}
