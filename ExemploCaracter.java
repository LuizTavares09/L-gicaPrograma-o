import java.util.Scanner;

public class ExemploCaracter {

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String palavra;
        int num, posicao;
        char letra;

        System.out.println("Digite uma palavra");
        palavra = ler.next();

        num = palavra.length();

        System.out.println("A palavra " +palavra+ " possui " +num+ " letras" );

        System.out.println("Digite a posição da letra que deseja retirar da palavra");
        System.out.println("Lembrando, a posição 0 é a primeira letra");
        posicao = ler.nextInt();

        letra = palavra.charAt(posicao);

        System.out.println("A letra escolhida foi " +letra);

    }

}