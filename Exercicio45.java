import java.util.Scanner;

public class Exercicio45 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double numeros, soma = 0, media;
        for(int i = 0; i<= 9; i++){
            System.out.println("Digite o " + (i + 1) +"° número");
            numeros = ler.nextDouble();
            soma += numeros;
        }
        media = soma / 10;
        System.out.println("A soma de todos os números é: " + soma);
        System.out.println("E a média é : " + media);
        ler.close();
    }
}