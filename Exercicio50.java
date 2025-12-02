import java.util.Scanner;

public class Exercicio50 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n = 1, soma = 0, media = 0, cont = 0;
        while (n != 0) {
            System.out.println("Escreva um número!");
            System.out.println("(Digite zero para sair do loop)");
            n = ler.nextInt();
            if (n % 2 == 0 && n != 0) {
                soma += n;
                cont++;
            }
        }
        if (n == 0 && cont != 0) {
            media = soma / cont;
            System.out.println("A soma de apenas os numeros PARES é: " + soma);
            System.out.println("A média aritmética dos números pares digitados é: " + media);
        }else{
            System.out.println("Nenhum número par digitado");
        }
        ler.close();
    }
}