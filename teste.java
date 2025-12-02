import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String a, b, c;
        a = ler.next();
        b = ler.next();
        c = a + b;
        System.out.println(c);
        ler.close();
    }
}
