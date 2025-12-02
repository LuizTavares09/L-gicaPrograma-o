import java.text.DecimalFormat;
import java.util.Scanner;

public class DesafioEnergia {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double watts, valorconta;
        System.out.println("Quantos Watts foram consumidos?");
        watts = ler.nextDouble();
        if(watts > 100){
            valorconta = ((watts - 100) * 0.75) + (100 * 0.50);
            System.out.println("O valor da conta será: " + din.format(valorconta));
        }else{
            valorconta = watts * 0.50;
            System.out.println("O valor da conta será: " + din.format(valorconta));
        }
        ler.close();
    }
}