import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valor;
        System.out.println("Qual é o valor que você irá depositar?");
        valor = ler.nextDouble();
        if(valor > 100){
            System.out.println("O valor ao fim do mês com acressimo de 3% será: " + din.format(valor * 1.03));
        }else{
            System.out.println("O valor ao fim do mês com acressimo de 1.5% será: " + din.format(valor * 1.015));
        }
        ler.close();
    }   
}