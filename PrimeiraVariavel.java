import java.text.DecimalFormat;

public class PrimeiraVariavel {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("0.00");
        String nome = "Paulo André";
        int idade = 17;
        double altura = 1.70;
        System.out.println("Olá meu nome é " + nome + " tenho " + idade + " anos de idade e tenho " + df.format(altura) + " de altura");
    }
}