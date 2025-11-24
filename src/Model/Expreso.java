package Model;

public class Expreso extends ProdutoModel {

    public Expreso() {
        super("Café Expresso", 7.5, "Café preto coado sem ou com açúcar");
    }

    public Expreso(String nome, double preco, String descricao) {
        super(nome, preco, descricao);
    }

    @Override
    public void preparar() {
        System.out.println("Preparando expresso...\n\nCafé pronto!\n");
    }
}

