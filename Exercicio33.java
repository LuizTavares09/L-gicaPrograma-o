import java.util.Scanner;

public class Exercicio33 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double n1, n2, media;
        System.out.println("Qual é a primeira nota?");
        n1 = ler.nextDouble();
        System.out.println("Qual é a segunda nota?");
        n2 = ler.nextDouble();
        media = (n1 + n2) / 2;
        if(media > 7){
            System.out.println("Você passou!!! Parabens sua média é: " + media);
        }else if(media >= 5){
            System.out.println("Voce está de recuperação, estude bastante que você passa, sua média é: " + media);
        }else{
            System.out.println("Voce reprovou... um completo animal, sua média foi: " + media);
        }
        ler.close();
    }   
}