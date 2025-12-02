import java.text.DecimalFormat;
import java.util.Random;

public class QuebrarSenhaCaracters {
    public static void main(String[] args) {
        long comeco = System.currentTimeMillis();
        Random random = new Random();
        DecimalFormat tempo = new DecimalFormat();
        int corromper, i;
        String senha = "c1a2b", descobrir = "";
        String[] alfabeto = {"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", 
            "v", "w", "x", "y", "z", "1", "2", "3", "4", "5", "6", "7", "8", "9", "0"};
            while(true){
            for(i = 0; i <=4; i++){ 
                corromper = random.nextInt(0, 36);
                descobrir += alfabeto[corromper];
            }
            if(descobrir.equals(senha)){
                long fim = System.currentTimeMillis();
                long milisegundos = fim - comeco;
                double segundos = milisegundos / 1000;
                if(segundos > 60){
                    System.out.println("O programa demorou " + tempo.format(segundos / 60) + " minutos para encontrar a senha. ");
                }else{
                    System.out.println("O programa demorou " + tempo.format(segundos) + " segundos para encontrar a senha. ");
                }
                System.out.println("A senha é: " + descobrir);
                return;
            }
            descobrir = "";
            i = 0;
        }
    }
}