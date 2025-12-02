import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valorhora, quantextra, valorfinal;
        System.out.println("Qual é o valor da hora?");
        valorhora = ler.nextDouble();
        System.out.println("Quantas horas extras trabalhadas?");
        quantextra = ler.nextDouble();
        if(quantextra >= 10){
            valorfinal = (valorhora * quantextra) * 1.5;
            System.out.println("Você trabalhou muito!!! mais de 10 horas, o valor da hora extra será 150% da hora normal!");
            System.out.println("Valor recebido: " + din.format(valorfinal));
        }else{
            valorfinal = (valorhora * quantextra) * 1.25;
            System.out.println("Você trabalhou por " + quantextra + " hora(s) extra(s), valor da hora extra será 125% da hora normal");
            System.out.println("Valor recebido: " + din.format(valorfinal));
        }
        ler.close();
    }
}