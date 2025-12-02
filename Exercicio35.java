import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio35 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valorcompra;
        System.out.println("Qual é o valor da compra?");
        valorcompra = ler.nextDouble();
        if(valorcompra > 1000){
            System.out.println("O desconto que você irá receber é de 20%!");
            System.out.println("Valor a ser pago: " + din.format(valorcompra * 0.8));
        }else if(valorcompra >= 500){
            System.out.println("O desconto que você irá receber é de 15%!");
            System.out.println("Valor a ser pago: " + din.format(valorcompra * 0.85));
        }else if(valorcompra >= 100){
            System.out.println("O desconto que você irá receber é de 10%");
            System.out.println("Valor a ser pago: " + din.format(valorcompra * 0.9));
        }else{
            System.out.println("Infelizmente, nao sobrou nada pro betinha");
            System.out.println("Valor a ser pago: " + din.format(valorcompra));
        }
        ler.close();
    }
}