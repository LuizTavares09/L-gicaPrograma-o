import java.util.Scanner;

public class Exercicio49 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero, pares = 0, impares = 0;
        for(int i = 0; i <= 9; i++){
            System.out.println("Escreva o " + (i+1) + "° número: ");
            numero = ler.nextInt();
            if(numero % 2 == 0){
                pares += numero;
            }else{
                impares += numero;
            }
        }
        System.out.println("A soma dos pares é: " + pares);
        System.out.println("A soma dos impares é: " + impares);
        System.out.println("A diferença das somas é : " + (pares - impares));
        ler.close();
    }
}