package Model;

public class Latte extends ProdutoModel {

    public Latte() {
        super("Latte", 12.0, "Café com leite cremoso");
    }

    public Latte(String nome, double preco, String descricao) {
        super(nome, preco, descricao);
    }

    @Override
    public void preparar() {
        System.out.println("Preparando Latte\n\nLatte pronto!\n");
    }
}
