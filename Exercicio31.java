import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio31 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double watts, valorconta;
        System.out.println("Quantos watts foram consumidos?");
        watts = ler.nextDouble();
        if(watts > 200){
            valorconta = watts * 0.30;
            System.out.println("O valor da sua conta será dê " + din.format(valorconta));
        }else{
            valorconta = watts * 0.20;
            System.out.println("O valor da sua conta será dê " + din.format(valorconta));
        }
        ler.close();
    }
}