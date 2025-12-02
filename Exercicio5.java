import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int alunos;
        double paes;
        System.out.println("Quantos alunos tem na sala?");
        alunos = ler.nextInt();
        System.out.println("Quantos pães foram comprados?");
        paes = ler.nextDouble();
        System.out.println("Cada aluno ");
        System.out.println("Sobrará: " + (paes - alunos));
        ler.close();
    }
}
