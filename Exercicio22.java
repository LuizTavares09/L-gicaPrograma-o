import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n;
        System.out.println("Qual é o número escolhido?");
        n = ler.nextInt();
        if(n > 0){
            System.out.println(n + " É positivo!");
        }else if(n == 0){
            System.out.println(n + " Não é positivo nem negativo... na vdd é um portal entre os dois mundos!!");
        }else{
            System.out.println(n + " É negativo!");
        }
        ler.close();
    }
}