package exercico5;
import javax.swing.JOptionPane;


public class Main {
    public static void main(String[] args) {
        try {
            double n1 = Calculadora.lerNumero("Digite o primeiro número:");
            double n2 = Calculadora.lerNumero("Digite o segundo número:");

            String[] opcoes = { "+", "-", "×", "÷" };
            int escolha = JOptionPane.showOptionDialog(
                    null,
                    "Escolha a operação:",
                    "Operação",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]);

            if (escolha < 0) { 
                JOptionPane.showMessageDialog(null, "Operação cancelada.");
                return;
            }

            String operacao = opcoes[escolha];
            String opPadronizada = operacao.replace("×", "*").replace("÷", "/");

            try {
                double resultado = Calculadora.calcular(n1, n2, opPadronizada);
                JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
            } catch (ArithmeticException ae) {
                JOptionPane.showMessageDialog(null, "Erro: " + ae.getMessage());
            } catch (IllegalArgumentException ie) {
                JOptionPane.showMessageDialog(null, "Erro: operação inválida.");
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(null, "Entrada inválida ou cancelada. Operação abortada.");
        }
    }
}


