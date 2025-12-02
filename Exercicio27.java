import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio27 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double velocidade, valormulta;
        System.out.println("Qual é a velocidade que o carro estava? (km/h)");
        velocidade = ler.nextDouble();
        if(velocidade > 100){
            valormulta = (velocidade - 100) * 57;
            System.out.println("o valor da multa será: " + din.format(valormulta));
        }else{
            System.out.println("Parabens! Você está dentro das leis, não há multa para você");
        }
        ler.close();
    }
}