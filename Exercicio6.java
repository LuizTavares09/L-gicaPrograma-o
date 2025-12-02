import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double celsius, fahrenheit;
        System.out.println("Qual é a temperatura em CELSIUS?");
        celsius = ler.nextDouble();
        fahrenheit = (celsius * 9/5) + 32;
        System.out.println("A temperatura em Fahrenheit será: " + fahrenheit);
        ler.close();
    }
}
