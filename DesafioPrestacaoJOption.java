import java.text.DecimalFormat;
import javax.swing.JOptionPane;
public class DesafioPrestacaoJOption {
    public static void main(String[] args) {
        DecimalFormat df = new DecimalFormat("R$0.00");
        double valor = Double.parseDouble(JOptionPane.showInputDialog("Qual é o valor do financeamento? (R$)"));
        double taxa = Double.parseDouble(JOptionPane.showInputDialog("Qual é o taxa de juros por mês? (%)"));
        double meses = Double.parseDouble(JOptionPane.showInputDialog("Quantidade de meses para pagar: "));
        double taxaperc = taxa / 100;
        double prestacaomensal = valor *(   (taxaperc * (Math.pow((1 + taxaperc), meses))) 
        /* */                                                       / 
        /* */                                   ((Math.pow((1 + taxaperc), meses)) - 1)                                             );
        JOptionPane.showMessageDialog(null, "Prestação fixa: " + df.format(prestacaomensal));
    }
}