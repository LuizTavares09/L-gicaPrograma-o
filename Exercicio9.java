import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.0");
        DecimalFormat df2 = new DecimalFormat("0");
        double minutos, horas;
        System.out.println("Você quer transformar quantos minutos em horas?");
        minutos = ler.nextDouble();
        horas = minutos / 60;
        System.out.println(df2.format(minutos) + " minutos em horas será: " + df.format(horas) + " horas");
        ler.close();
    }
}