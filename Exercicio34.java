import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio34 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double salariomen;
        System.out.println("Qual é o seu sálario?");
        salariomen = ler.nextDouble();
        if(salariomen > 4000){
            System.out.println("O imposto a ser pago sobre seu salário é de 20%");
            System.out.println("Valor a ser pago: " + din.format(salariomen * 0.2));
        }else if(salariomen >= 2001){
            System.out.println("O imposto a ser pago sobre o seu salário é de 10%");
            System.out.println("Valor a ser pago: " + din.format(salariomen * 0.1));
        }else{
            System.out.println("Nada de imposto pro pobrinho!");
        }
        ler.close();
    }    
}