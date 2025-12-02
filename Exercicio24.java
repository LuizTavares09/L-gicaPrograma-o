import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n1, n2;
        System.out.println("Digite o primeiro número");
        n1 = ler.nextInt();
        System.out.println("Digite o segundo número");
        n2 = ler.nextInt();
        if(n1 > n2){
            System.out.println("O primeiro número é maior do que o segundo (" + n1 + " > " + n2 + ")");
        }else{
            System.out.println("O segundo número é maior do que o primeiro (" + n2 + " > " + n1 + ")");
        }
        ler.close();
    }
}
