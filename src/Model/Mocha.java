package Model;

public class Mocha extends ProdutoModel{
    public Mocha() {
        super("Mocha", 15.5, "Cafe com leite vaporizado e chocolate");
    }

    public Mocha(String nome, double preco, String descricao) {
        super(nome, preco, descricao);
    }
    @Override
    public void preparar() {
        System.out.println("Preparando Mocha\n\nMocha pronto\n");
    }
}
