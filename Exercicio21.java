import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat vol = new DecimalFormat("0.00m³");
        DecimalFormat din = new DecimalFormat("R$0.00");
        double largura, comprimento, altura, frete, volume, custofrete, valortotal;
        System.out.println("Qual é a largura da caixa?");
        largura = ler.nextDouble();
        System.out.println("Qual é o comprimento da caixa?");
        comprimento = ler.nextDouble();
        System.out.println("Qual é a altura da caixa?");
        altura = ler.nextDouble();
        System.out.println("Quanto é o frete por m³?");
        frete = ler.nextDouble();
        volume = largura * altura * comprimento;
        custofrete = volume * frete;
        valortotal = custofrete + (custofrete * 0.02);
        System.out.println("O volume da caixa é: " + vol.format(volume));
        System.out.println("O custo do frete será: " + din.format(custofrete));
        System.out.println("O seguro (2%) é: " + din.format(custofrete * 0.02));
        System.out.println("O valor total será: " + din.format(valortotal));
        ler.close();
    }
}
