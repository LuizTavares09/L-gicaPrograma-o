import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio8 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        double nota1, nota2, nota3 ;
        System.out.println("Qual é a primeira nota?");
        nota1 = ler.nextDouble();
        System.out.println("Qual é a segunda nota?");
        nota2 = ler.nextDouble();
        System.out.println("Qual é a terceira nota?");
        nota3 = ler.nextDouble();
        System.out.println("A média dessas notas será: " + df.format((nota1 + nota2 + nota3) / 3));
        ler.close();
    } 
}