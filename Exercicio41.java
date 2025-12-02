import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat din = new DecimalFormat("R$0.00");
        int prod, quant, preco;
        System.out.println("Código  |  Produto  |  Preço");
        System.out.println("--------|-----------|-------");
        System.out.println("   1    | Hot-Dog   | R$10,00");
        System.out.println("--------|-----------|-------");      
        System.out.println("   2    | X-Salada  | R$15,00");
        System.out.println("--------|-----------|-------");      
        System.out.println("   3    | X-Bacon   | R$18,00");
        System.out.println("--------|-----------|-------");      
        System.out.println("   4    | Refri     | R$8,00");
        System.out.println("--------|-----------|-------");      
        System.out.println("   5    | Suco      | R$7,00");
        System.out.println("Qual produto você quer?");
        prod = ler.nextInt();
        System.out.println("Qual será a quantidade?");
        quant = ler.nextInt();
        switch (prod){
            case 1:{
                preco = quant * 10;
                System.out.println("O preço da compra será: " + din.format(preco));
                break;
            }
            case 2:{
                preco = quant * 15;
                System.out.println("O preço da compra será: " + din.format(preco));
                break;
            }
            case 3:{
                preco = quant * 18;
                System.out.println("O preço da compra será: " + din.format(preco));
                break;
            }
            case 4:{
                preco = quant * 8;
                System.out.println("O preço da compra será: " + din.format(preco));
                break;
            }
            case 5:{
                preco = quant * 7;
                System.out.println("O preço da compra será: " + din.format(preco));
                break;
            }
            default:
            System.out.println("Produto inválido");
        }
        ler.close();
    }
}