import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat perc = new DecimalFormat("0");
        DecimalFormat din = new DecimalFormat("R$0.00");
        double valortotal, perctaxa, numpessoas, valortaxa, valorpessoa, valorfinal;
        System.out.println("Qual é o valor total da conta?");
        valortotal = ler.nextDouble();
        System.out.println("Qual é o percentual da taxa de serviço?");
        perctaxa = ler.nextDouble();
        System.out.println("Quantas pessoas estão na mesa?");
        numpessoas = ler.nextDouble();
        valortaxa = valortotal * (perctaxa / 100);
        valorfinal = valortotal + valortaxa;
        valorpessoa = valorfinal / numpessoas;
        System.out.println("Valor da conta: " + din.format(valortotal));
        System.out.println("taxa de serviço: (" + perc.format(perctaxa) + "%): " + valortaxa);
        System.out.println("Valor Total: " + din.format(valorfinal));
        System.out.println("Cada pessoa paga: " + din.format(valorpessoa));
        ler.close();
    }
}
