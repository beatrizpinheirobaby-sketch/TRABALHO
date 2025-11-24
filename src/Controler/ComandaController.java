package Controler;

import Model.ComandaModel;
import Model.ProdutoModel;

public class ComandaController {

    private ComandaModel comanda;

    public ComandaController(ComandaModel comanda) {
        this.comanda = comanda;
    }

    public void adicionarItem(ProdutoModel item) {
        comanda.adicionarItem(item);
    }

    public void definirPagamento(String forma) {
        comanda.setFormaPagamento(forma);
    }

    public ComandaModel getComanda() {
        return comanda;
    }
}
