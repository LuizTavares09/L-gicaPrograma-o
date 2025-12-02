import java.util.Scanner;

public class testeprimos {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int n, i, armazenar, verificar = 0;
        System.out.println("Qual é o número?");
        n = ler.nextInt();
        for(i = 1; i <= n; i++){
            armazenar = n % i;
            if(armazenar == 0){
                verificar++;
            }
        }
        if(verificar == 2){
            System.out.println("Seu número é primo");
        }else{
            System.out.println("Seu número não é primo");
        }
        ler.close();
    }
}