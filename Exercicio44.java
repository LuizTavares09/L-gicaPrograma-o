import java.util.Scanner;

public class Exercicio44 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double consumo, valortotal;
        int tipo;
        System.out.println("Qual é o consumo mensal em kWh?");
        consumo = ler.nextDouble();
        System.out.println("Qual é o tipo de bandeira tarifária?");
        System.out.println(" 1 - Verde");
        System.out.println(" 2 - Amarela");
        System.out.println(" 3 - Vermelha");
        tipo = ler.nextInt();
        valortotal = consumo * 0.5;
        switch (tipo){
            case 1:{
                System.out.println("O valor a ser pago é: " + valortotal);
                break;
            }
            case 2:{
                System.out.println("O valor a ser pago é: " + valortotal * 1.10);
                break;
            }
            case 3:{
                System.out.println("O valor a ser pago é: " + valortotal * 1.25);
                break;
            }
            default:
            System.out.println("Bandeira Inválida!");
        }
        ler.close();
    }
}