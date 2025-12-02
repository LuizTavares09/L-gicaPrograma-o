import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double nota1, nota2, media;
        System.out.println("Qual é a primeira nota?");
        nota1 = ler.nextDouble();
        System.out.println("Qual é a segunda nota?");
        nota2 = ler.nextDouble();
        media = (nota1 + nota2) / 2;
        if(media > 6){
            System.out.println("Parabens, você está aprovado!!!");
        }else{
            System.out.println("é... voce é burro, foi reprovado, estude mais da proxima");
        }
        System.out.println("Sua média foi: " + media);
        ler.close();
    }
}