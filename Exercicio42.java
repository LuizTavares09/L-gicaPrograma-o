import java.util.Scanner;

public class Exercicio42 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int opc;
        double metros, convertido;
        System.out.println("Digite um valor em metros:");
        metros = ler.nextDouble();
        System.out.println("Conversão:");
        System.out.println("1 - Centímetros");
        System.out.println("2 - Milímetros");
        System.out.println("3 - quilômetros");
        opc = ler.nextInt();
        switch (opc){
            case 1:{
                convertido = metros / 100;
                System.out.println("O valor em centimetros é: " + convertido);
                break;
            }
            case 2:{
                convertido = metros / 1000;
                System.out.println("O valor em centimetros é: " + convertido);
                break;
            }
            case 3:{
                convertido = metros * 1000;
                System.out.println("O valor em centimetros é: " + convertido);
                break;
            }
            default:
            System.out.println("Opção invalida");
        }
        ler.close();
    }
}