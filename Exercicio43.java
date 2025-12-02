import java.util.Scanner;

public class Exercicio43 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double distancia, valor;
        int tipo;
        System.out.println("Qual é o tipo de transporte?");
        System.out.println("1 - Onibus");
        System.out.println("2 - Trem");
        System.out.println("3 - Avião");
        tipo = ler.nextInt();
        System.out.println("Qual é a distancia da viagem? (km)");
        distancia = ler.nextDouble();
        switch (tipo){
            case 1:{
                if(distancia < 500){
                    valor = distancia * 0.5;
                    System.out.println("O Valor total a ser pago é de: " + valor);
                    break;
                }else{
                    valor = distancia * 0.45;
                    System.out.println("O valor total a ser pago é de: " + valor);
                    break;
                }
            }
            case 2:{
                if(distancia < 500){
                    valor = distancia * 0.4;
                    System.out.println("O Valor total a ser pago é de: " + valor);
                    break;
                }else{
                    valor = distancia * 0.35;
                    System.out.println("O valor total a ser pago é de: " + valor);
                    break;
                }
            }
            case 3:{
                if(distancia < 500){
                    valor = distancia * 1;
                    System.out.println("O Valor total a ser pago é de: " + valor);
                    break;
                }else{
                    valor = distancia * 0.8;
                    System.out.println("O valor total a ser pago é de: " + valor);
                    break;
                }
            }
            default:
            System.out.println("Inválido");
        }
        ler.close();
    }
}