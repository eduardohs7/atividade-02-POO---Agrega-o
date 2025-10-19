package exercicio7;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    public class ItemPedido {
        private String nomeProduto;
        private int quantidade;
        private double precoUnitario;

        public ItemPedido(String nomeProduto, int quantidade, double precoUnitario) {
            this.nomeProduto = nomeProduto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }

        public double subtotal() {
            return quantidade * precoUnitario;
        }

        public String toString() {
            return nomeProduto + " - qte: " + quantidade + " - preco: " + precoUnitario + " - subtotal: " + subtotal();
        }
    }

    private List<ItemPedido> itens;

    public Pedido() {
        itens = new ArrayList<>();
    }

    public void adicionarItem(String nomeProduto, int quantidade, double precoUnitario) {
        ItemPedido item = new ItemPedido(nomeProduto, quantidade, precoUnitario);
        itens.add(item);
    }

    public double valorTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.subtotal();
        }
        return total;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }
}
