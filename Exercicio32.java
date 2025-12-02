import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio32 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double totalcompra, valorfrete, valorfinal;
        System.out.println("Qual é o valor da compra?");
        totalcompra = ler.nextDouble();
        System.out.println("Qual é o valor do frete?");
        valorfrete = ler.nextDouble();
        if(totalcompra > 500){
            valorfinal = totalcompra + (valorfrete / 2);
            System.out.println("O valor final da sua compra será de (50% de desconto no frete) " + din.format(valorfinal));
        }else{
            valorfinal = totalcompra + valorfrete;
            System.out.println("O valor final da sua compra será de " + din.format(valorfinal));
        }
        ler.close();
    }
}