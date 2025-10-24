

import interfaces.Pedido;
import models.Item;
import models.PedidoFisico;
import models.PedidoDigital;

public class Main {
    public static void main(String[] args) {

        //Criando alguns itens
        Item livro = new Item("Livro JAVA", 49.90);
        Item camiseta = new Item("Camiseta GitHub", 79.90);
        Item ebook = new Item("E-book ADS", 29.90);

        //Criando Pedido Físico
        Pedido pedidoFisico = new PedidoFisico();
        pedidoFisico.adicionarItem(livro);
        pedidoFisico.adicionarItem(camiseta);
        pedidoFisico.resumo();
        pedidoFisico.emitirNota();

        System.out.println(); // Separador

        // Criando pedido digital
        PedidoDigital pedidoDigital = new PedidoDigital();
        pedidoDigital.adicionarItem(ebook);
        pedidoDigital.resumo();
        pedidoDigital.emitirNota();


    }

}