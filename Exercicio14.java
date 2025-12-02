import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat();
        double eleitores, nulos, brancos, validos, percvalidos, percbrancos, percnulos;
        System.out.println("Qual é a quantidade de eleitores?");
        eleitores = ler.nextDouble();
        System.out.println("Qual foi a quantidade de votos válidos?");
        validos = ler.nextDouble();
        percvalidos = (validos * 100) / eleitores;
        System.out.println("Qual foi a quantidade de votos brancos?");
        brancos = ler.nextDouble();
        percbrancos = (brancos * 100) / eleitores;
        System.out.println("Qual foi a quantidade de votos nulos?");
        nulos = ler.nextDouble();
        percnulos = (nulos * 100) / eleitores;
        System.out.println("A porcentagem dessa eleição foi: ");
        System.out.println("Válidos: " + df.format(percvalidos) + "%");
        System.out.println("Brancos: " + df.format(percbrancos) + "%");
        System.out.println("Nulos: " + df.format(percnulos) + "%");
        ler.close();
    }
}
