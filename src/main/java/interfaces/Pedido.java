package interfaces;
import models.Item;

// Interface que define o contrato de um pedido
public interface Pedido {

    void adicionarItem(Item item);
    void removerItem(Item item);
    double calcularTotal();
    void emitirNota();

    // Método default: imprime resumo do pedido
    default void resumo(){
        System.out.println("Resumo do pedido: verifique os itens e o total.");
    }

}
