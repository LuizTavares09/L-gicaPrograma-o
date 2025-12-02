import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int op;
        double n1, n2;
        System.out.println("Escreva o primeiro número:");
        n1 = ler.nextDouble();
        System.out.println("Escreva o segundo número:");
        n2 = ler.nextDouble();
        System.out.println("Qual é a operação que irá fazer? (o primeiro com o segundo)");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        op = ler.nextInt();

        switch (op){
            case 1:{
                System.out.println("O resultado da soma de " + n1 + "+" + n2 + " é: " + (n1 + n2));
                break;
            }
            case 2:{
                System.out.println("O resultado da subtração de " + n1 + "-" + n2 + " é: " + (n1 - n2));
                break;
            }
            case 3:{
                System.out.println("O resultado da multiplicação de " + n1 + "*" + n2 + " é: " + (n1 * n2));
                break;
            }
            case 4:{
                System.out.println("O resultado da divisão de " + n1 + "/" + n2 + " é: " + (n1 / n2));
                break;
            }
            default:
            System.out.println("Operador Inválido");
        }
        ler.close();
    }
}