import java.util.Scanner;

public class ExemploIfElse{
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int idade;
        System.out.println("Qual é a sua idade?");
        idade = ler.nextInt();
        if(idade < 18){
            System.out.println("Você é menor de idade!!! Não pode beber, naum naum");
        }else{
            System.out.println("Você é maior de idade, hehe, já pode ser preso");
        }
        ler.close();
    }
}