import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.0");
        double nota1, nota2, nota3, media;
        System.out.println("Qual é a primeira nota? (peso 2)");
        nota1 = ler.nextDouble();
        System.out.println("Qual é a segunda nota? (peso 3)");
        nota2 = ler.nextDouble();
        System.out.println("Qual é a terceira nota? (peso 5)");
        nota3 = ler.nextDouble();
        media = ((nota1 * 2) + (nota2 * 3) + (nota3 * 5)) / 10;

        System.out.println("A media ponderada das notas será: " + df.format(media));
        ler.close();
    }   
}