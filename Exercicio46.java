import java.util.Scanner;

public class Exercicio46 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero = 0, maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;
        for(int i = 0; i<= 9; i++){
            System.out.println("Digite o " + (i + 1) + "° número");
            numero = ler.nextInt();
            if(numero > maior){
                maior = numero;
            }
            if(numero < menor){
                menor = numero;
            }
        }
        System.out.println("O maior número digitado é: " + maior);
        System.out.println("O menor número digitado é: " + menor);
        ler.close();
    }
}