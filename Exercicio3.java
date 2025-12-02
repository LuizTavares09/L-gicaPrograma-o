import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0");
        double distancia, consumo, quantialitro;
        System.out.println("Qual é a distancia do local de saída até o destino (em quilometros)");
        distancia = ler.nextDouble();
        System.out.println("Qual é o consumo do carro? (Quantos km 1 litro de combustivel faz)");
        consumo = ler.nextDouble();
        quantialitro = distancia / consumo;
        System.out.println("A quantidade de litros de combustivel necessária para concluir essa viagem será: " + df.format(quantialitro) + " litros");
        ler.close();
    }
}
