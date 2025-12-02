import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double tipo, distancia;
        System.out.println("Qual é o tipo de veiculo?");
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        tipo = ler.nextDouble();
        System.out.println("Qual é a distancia percorrida?");
        distancia = ler.nextDouble();
        if(tipo == 1){
            if(distancia <= 100){
                System.out.println("O valor a ser pago é: " + din.format(distancia * 2.5));
            }else{
                System.out.println("O valor a ser pago é: " + din.format(distancia * 2));
            }
        }else if(tipo == 2){
            if(distancia <= 100){
                System.out.println("O valor a ser pago é: " + din.format(distancia * 1.5));
            }else{
                System.out.println("O valor a ser pago é: " + din.format(distancia * 1.2));
            }
        }else{
            System.out.println("Tipo de veiculo inválido!");
        }
        ler.close();
    }
}