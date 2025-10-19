package exercicio7;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido();

        pedido.adicionarItem("Teclado", 2, 150.0);
        pedido.adicionarItem("Mouse", 1, 80.0);

        StringBuilder sb = new StringBuilder();
        for (Pedido.ItemPedido item : pedido.getItens()) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("\nValor total do pedido: R$ ").append(String.format("%.2f", pedido.valorTotal()));

        JOptionPane.showMessageDialog(null, sb.toString());
        System.out.println("Valor total: " + pedido.valorTotal());
    }
}
