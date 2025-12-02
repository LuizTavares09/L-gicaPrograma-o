import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio30 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        double vendas, meta, valorbonus;
        System.out.println("Qual é a meta de vendas?");
        meta = ler.nextDouble();
        System.out.println("Quanto você vendeu?");
        vendas = ler.nextDouble();
        if(vendas >= meta){
            valorbonus = vendas * 0.1;
            System.out.println("Parabéns por bater a meta!!! Seu bonús será de 10% do valor das vendas");
            System.out.println("Valor do bonús: " + din.format(valorbonus));
        }else{
            valorbonus = vendas * 0.03;
            System.out.println("É... não bateu a meta, mas receberá um bonús de 3% para que na proxima vez você consiga!!!");
            System.out.println("Valor do bonús: " + din.format(valorbonus));
        }
        ler.close();
    }
}