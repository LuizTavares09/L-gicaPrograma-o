import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double altura, peso, imc;
        System.out.println("Qual é o seu peso? (em kg)");
        peso = ler.nextDouble();
        System.out.println("Qual é sua altura? (em metros)");
        altura = ler.nextDouble();
        imc = peso / (altura * altura);
        System.out.println("Seu IMC é: " + imc);
        ler.close();
    }
}
