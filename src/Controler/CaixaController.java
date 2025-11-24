package Controler;

import Model.ComandaModel;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class CaixaController {

    private List<ComandaModel> comandas;

    public CaixaController() {
        comandas = new ArrayList<>();
    }

    public void registrarComanda(ComandaModel comanda) {
        comandas.add(comanda);
    }

    public double fecharCaixa() {
        double total = 0;
        for (ComandaModel c : comandas) total += c.getTotal();
        return total;
    }

    public List<ComandaModel> getComandas() {
        return comandas;
    }

    public void salvarRelatorio(String caminhoArquivo) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(caminhoArquivo, false))) {
            for (ComandaModel c : comandas) {
                pw.println("Cliente: " + c.getCliente().getNome());
                for (var p : c.getItens()) pw.println(p.getNome() + ";" + p.getPreco());
                pw.println("TOTAL;" + c.getTotal());
                pw.println("PAGAMENTO;" + c.getFormaPagamento());
                pw.println("-----");
            }
        } catch (Exception e) {
            System.out.println("Erro ao salvar relatório do caixa: " + e.getMessage());
        }
    }
}
