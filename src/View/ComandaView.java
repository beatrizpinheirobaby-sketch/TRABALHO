package View;

import Model.ComandaModel;
import Model.ProdutoModel;

public class ComandaView {

    public void exibirComanda(ComandaModel comanda) {
        System.out.println("\n===== COMANDA DO CLIENTE =====");
        System.out.println("Cliente: " + comanda.getCliente().getNome());
        System.out.println("-------------------------------");
        for (ProdutoModel p : comanda.getItens()) {
            System.out.println(p.getNome() + " - R$ " + p.getPreco());
        }
        System.out.println("-------------------------------");
        System.out.println("TOTAL: R$ " + comanda.getTotal());
        System.out.println("PAGAMENTO: " + comanda.getFormaPagamento());
        System.out.println("===============================\n");
    }
}
