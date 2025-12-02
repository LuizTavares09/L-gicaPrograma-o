import java.util.*;

public class Exercicio1{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String nome;
        int idade;
        System.out.println("Qual seu nome?");
        nome = ler.nextLine();
        System.out.println("Quantos anos você tem?");
        idade = ler.nextInt();
        System.out.println("Hahaha, " + nome + " daqui 10 anos você terá " + (idade + 10) + " anos");
        ler.close();
    }
}