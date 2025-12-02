import java.util.Scanner;

public class Exercicio47 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero, pares = 0, impares = 0;
        for(int i = 0; i <= 9; i++){
            System.out.println("Escreva o " + (i+1) + "° número: ");
            numero = ler.nextInt();
            if (numero % 2 == 0){
                pares++;
            }else{
                impares++;
            }
        }
        System.out.println("Nos números dados, vc escreveu " + pares + " números pares e " + impares + " números impares");
        ler.close();
    }
}
