package Model;

public class ClienteModel extends PessoaModel {
    private float telefone;

    public ClienteModel() {}
    public ClienteModel(String nome, String cpf, float telefone) {
        super(nome, cpf);
        this.telefone = telefone;
    }

    public float getTelefone() {
        return telefone;
    }

    public void setTelefone (float telefone) {
        this.telefone = telefone;
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Telefone " + telefone);
    }
}
