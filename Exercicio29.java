import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double peso, valormulta;
        System.out.println( "O peso maximo aceitado é de 20kg, R$5,00 de multa para cada kg excedente");
        System.out.println("Qual é o peso de sua bagagem? (kg)");
        peso = ler.nextDouble();
        if (peso > 20) {
            valormulta = (peso - 20) * 5;
            System.out.println("Peso maior do que 20kg");
            System.out.println("Valor da multa é: " + din.format(valormulta));
        } else {
            System.out.println("Sem multa para você");
        }
        ler.close();
    }
}