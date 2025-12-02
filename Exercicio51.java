import java.util.Scanner;

public class Exercicio51 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double n1, n2;
        int op;
        while (true) {
            System.out.println("Digite os dois números como zero para encerrar o programa");
            System.out.println("Digite o primeiro número: ");
            n1 = ler.nextDouble();
            System.out.println("Digite o segundo número");
            n2 = ler.nextDouble();
            if (n1 == 0 && n2 == 0) {
                System.out.println("Programa Encerrado!");
                ler.close();
                return;
            }
            System.out.println("digite 1 das opções: (n1 -> n2)");
            System.out.println("1 - Soma");
            System.out.println("2 - Multiplicação");
            System.out.println("3 - Divisão");
            System.out.println("4 - Potenciação");
            op = ler.nextInt();
            switch (op) {
                case 1: {
                    System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
                    break;
                }
                case 2: {
                    System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));
                    break;
                }
                case 3: {
                    if (n2 != 0) {
                        System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
                        break;
                    }else{
                        System.out.println("Não é possivel dividir um número por 0");
                        break;
                    }
                }
                case 4: {
                    System.out.println(n1 + " elevado a " + n2 + " = " + (Math.pow(n1, n2)));
                    break;
                }
                default: {
                    System.out.println("Opção inválida, escolha uma correta da proxima vez!!!");
                }
            }
        }
    }
}