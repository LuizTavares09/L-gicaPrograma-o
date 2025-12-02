import java.util.Scanner;

public class Exercicio48 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int numero, negativo = 0, positivo = 0;
        for(int i = 0; i <= 9; i++){
            System.out.println("Escreva o " + (i+1) + "° número: ");
            numero = ler.nextInt();
            if(numero > 0){
                positivo += numero;
            }else{
                negativo += numero;
            }
        }
        System.out.println("A soma dos números positivos é: " + positivo);
        System.out.println("A soma dos números negativos é: " + negativo);
        ler.close();
    }
}