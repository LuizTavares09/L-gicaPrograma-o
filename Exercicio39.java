import java.util.Scanner;

public class Exercicio39 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int dia;
        System.out.println("Digite um número de 1 a 7!");
        dia = ler.nextInt();
        switch (dia){
            case 1:
            System.out.println("O dia escolhido foi Domingo!!!");
            break;
            case 2:
            System.out.println("O dia escolhido foi Segunda-Feira");
            break;
            case 3:
            System.out.println("O dia escolhido foi Terça-Feira");
            break;
            case 4:
            System.out.println("O dia escolhido foi Quarta-Feira");
            break;
            case 5:
            System.out.println("O dia escolhido foi Quinta-Feira");
            break;
            case 6:
            System.out.println("O dia escolhido foi Sexta-Feira");
            break;
            case 7:
            System.out.println("O dia escolhido foi Domingo");
            break;
            default:
            System.out.println("Dia inválido!!!");
        }
        ler.close();
    }
}