import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double curso, mediafinal;
        System.out.println("Qual é o seu curso?");
        System.out.println("1 - Informática");
        System.out.println("2 - Administração");
        curso = ler.nextDouble();
        System.out.println("Qual foi sua média final?");
        mediafinal = ler.nextDouble();
        if(curso == 1){
            if(mediafinal > 7){
                System.out.println("Você está aprovado!! Parabéns!");
            }else{
                System.out.println("Está reprovado... Força amigo!");
            }
        }else if(curso == 2){
            if(mediafinal > 6){
                System.out.println("Você está aprovado!! Parabéns");
            }else{
                System.out.println("Como você reprovou em administração?...");
            }
        }else{
            System.out.println("Curso inválido!");
        }
        ler.close();
    }
}