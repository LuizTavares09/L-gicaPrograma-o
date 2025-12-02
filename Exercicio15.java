import java.util.Scanner;
import java.text.DecimalFormat;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("R$0.00");
        double salariobruto, percbonus, percdesc, salarioliquido, bonus, descinss;
        System.out.println("Quanto é seu salário bruto?");
        salariobruto = ler.nextDouble();
        System.out.println("Quantos % você recebeu de bônus?");
        percbonus = ler.nextDouble();
        System.out.println("Qual é o percentual de desconto do INSS?");
        percdesc = ler.nextDouble();
        bonus = salariobruto * (percbonus / 100);
        descinss = salariobruto * (percdesc / 100);
        salarioliquido = salariobruto - descinss + bonus;
        System.out.println("Sálario bruto: " + df.format(salariobruto));
        System.out.println("Bônus: " + df.format(bonus));
        System.out.println("Desconto do INSS: " + df.format(descinss));
        System.out.println("Salário liquido: " + df.format(salarioliquido));
        ler.close();
    }
}
