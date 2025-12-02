import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valorcompra, formapagamento;
        System.out.println("Qual é o valor da compra?");
        valorcompra = ler.nextDouble();
        System.out.println("Qual é a forma de pagamento?");
        System.out.println("Cartão (+5%) = 1");
        System.out.println("pix (-5%) = 2");
        formapagamento = ler.nextDouble();
        if(formapagamento == 1){
            System.out.println("Cartão Escolhido!");
            System.out.println("O valor pago será: " + din.format(valorcompra * 1.05));
        }else if(formapagamento == 2){
            System.out.println("Pix escolhido!");
            System.out.println("O valor pago será: " + din.format(valorcompra * 0.95));
        }else{
            System.out.println("Forma de pagamento inválida, recomece o pagamento");
        }
        ler.close();
    }
}