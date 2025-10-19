package exercico5;
import javax.swing.JOptionPane;

public class Calculadora {
    public static Double calcular(double a, double b, String operacao) throws ArithmeticException {
        switch (operacao) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0.0) {
                    throw new ArithmeticException("Divisão por zero");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Operação inválida: " + operacao);
        }
    }

    public static double lerNumero(String mensagem) throws NumberFormatException {
        String s = JOptionPane.showInputDialog(mensagem);
        if (s == null) { // usuário cancelou
            throw new NumberFormatException("Entrada cancelada");
        }
        return Double.parseDouble(s.replace(",", ".").trim());
    }
}
