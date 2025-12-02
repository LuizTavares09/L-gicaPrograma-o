import java.util.Scanner;

public class PalavraInversa {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        String palavra;
        int i;

        System.out.println("Digite uma palavra");
        palavra = ler.next();

        for(i=palavra.length()-1; i>=0; i--){
            System.out.println(palavra.charAt(i));
        }
        
    }
}
