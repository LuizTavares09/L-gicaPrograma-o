import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double sexo, peso, altura, imc;
        System.out.println("Qual é o seu sexo?");
        System.out.println("1 - Masculino");
        System.out.println("2 - Feminino");
        sexo = ler.nextDouble();
        System.out.println("Qual é o seu peso? (em Kg)");
        peso = ler.nextDouble();
        System.out.println("Qual é a sua altura? (Metros)");
        altura = ler.nextDouble();
        imc = peso / Math.pow(2, altura);
        System.out.println("Seu IMC é: " + imc);
        if(sexo == 1){
            if(imc > 25){
                System.out.println("Acima do peso ideal");
            }else{
                System.out.println("Peso normal");
            }
        }else if(sexo == 2){
            if(imc > 24){
                System.out.println("Acima do peso ideal");
            }else{
                System.out.println("Peso normal");
            }
        }else{
            System.out.println("Sexo inválido!!!");
        }
        ler.close();
    }
}