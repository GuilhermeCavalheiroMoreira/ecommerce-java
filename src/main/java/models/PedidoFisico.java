package models;

import interfaces.Pedido;
import java.util.ArrayList;
import java.util.List;

public class PedidoFisico implements Pedido {

    private List<Item> itens;

    public PedidoFisico() {
        this.itens = new ArrayList<>();
    }

    @Override
    public void adicionarItem(Item item) {
        itens.add(item);
        System.out.println(item.getNome() + " adicionado ao pedido físico");
    }

    @Override
    public void removerItem(Item item) {
        itens.remove(item);
        System.out.println(item.getNome() + " removido do pedido físico");
    }

    @Override
    public double calcularTotal() {
        double total = 0;
        for (Item i : itens) {
            total += i.getPreco();
        }
        return total;
    }

    @Override
    public void emitirNota() {
        System.out.println("Emitindo nota fiscal para pedido físico...");
        for (Item i : itens) {
            System.out.println("- " + i.getNome() + " : R$" + i.getPreco());
        }
        System.out.println("Total: R$" + calcularTotal());
    }
}
