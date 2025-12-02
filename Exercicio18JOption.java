import javax.swing.JOptionPane;

public class Exercicio18JOption {
    public static void main(String[] args) {
        double nota1 = Double.parseDouble(JOptionPane.showInputDialog("Digite a primeira nota: "));
        double nota2 = Double.parseDouble(JOptionPane.showInputDialog("Digite a segunda nota: "));
        double nota3 = Double.parseDouble(JOptionPane.showInputDialog("Digite a terceira nota: "));
        double media = ((nota1 * 2) + (nota2 * 3) + (nota3 * 5)) / 10;
        JOptionPane.showMessageDialog(null, "A média ponderada das notas é: " + media);
    }
}