import java.util.Random;

public class QuebrarSenha {
    public static void main(String[] args) {
        Random random = new Random();
        int corromper, senha = 5634;
        while(true){
            corromper = random.nextInt(1000, 10000);
            System.out.println(corromper);
            if(corromper == senha){
                System.out.println("a senha é: " + corromper);
                return;
            }
        }
    }
}