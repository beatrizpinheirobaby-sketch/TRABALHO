package View;

import Controler.CaixaController;
import Controler.ClienteControler;
import Controler.ComandaController;
import Controler.FuncionarioControler;
import Model.CardapioModel;
import Model.ClienteModel;
import Model.ComandaModel;
import Model.ProdutoModel;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final String ARQUIVO_CLIENTES = "src/clientes (1).txt";
    private static final String ARQUIVO_COMANDAS = "src/comandas.txt";
    private static final String ARQUIVO_CAIXA = "src/caixa.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<ClienteModel> clientes = carregarClientesDoArquivo();
        ClienteView clienteView = new ClienteView();
        ClienteControler clienteControler = new ClienteControler();
        FuncionarioControler funcionarioControler = new FuncionarioControler();
        CaixaController caixa = new CaixaController();
        CardapioModel cardapio = new CardapioModel();

        boolean turnoAtivo = true;
        while (turnoAtivo) {
            System.out.println("\n======== Menu do Funcionário ========");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Buscar Cliente");
            System.out.println("3 - Registrar Pedido (abrir comanda)");
            System.out.println("4 - Fechar Turno");
            System.out.println("====================================");
            System.out.print("Escolha: ");
            int opc = sc.nextInt();
            sc.nextLine();

            if (opc == 1) {
                ClienteModel novo = clienteControler.cadastrarCliente();
                clientes.add(novo);
                salvarClientesNoArquivo(clientes);
            } else if (opc == 2) {
                String nomeBuscado = clienteView.lerNomeBusca();
                ClienteModel encontrado = clienteControler.buscar(clientes, nomeBuscado);
                if (encontrado != null) clienteView.mostrarClienteEncontrado(encontrado);
                else System.out.println("Cliente não encontrado.");
            } else if (opc == 3) {
                String nome = clienteView.lerNomeBusca();
                ClienteModel cliente = clienteControler.buscar(clientes, nome);
                if (cliente == null) {
                    System.out.println("Cliente não encontrado. Cadastrar? (s/n)");
                    String r = sc.nextLine();
                    if (r.equalsIgnoreCase("s")) {
                        cliente = clienteControler.cadastrarCliente();
                        clientes.add(cliente);
                        salvarClientesNoArquivo(clientes);
                    } else continue;
                }

                ComandaModel comanda = new ComandaModel(cliente);
                ComandaController comandaController = new ComandaController(comanda);

                int escolha;
                do {
                    cardapio.exibirProdutos();
                    System.out.print("Digite número do item (0 para finalizar pedido): ");
                    escolha = sc.nextInt();
                    sc.nextLine();
                    if (escolha >= 1 && escolha <= cardapio.getListaProduto().size()) {
                        ProdutoModel item = cardapio.getListaProduto().get(escolha - 1);
                        comandaController.adicionarItem(item);
                        funcionarioControler.preparo(escolha);
                        System.out.println(item.getNome() + " adicionado à comanda.");
                    }
                } while (escolha != 0);

                System.out.println("Escolha forma de pagamento:");
                System.out.println("1 - Dinheiro\n2 - Débito\n3 - Crédito\n4 - Pix");
                int pg = sc.nextInt();
                sc.nextLine();
                String forma;
                switch (pg) {
                    case 1:
                        forma = "Dinheiro";
                        break;
                    case 2:
                        forma = "Débito";
                        break;
                    case 3:
                        forma = "Crédito";
                        break;
                    default:
                        forma = "Pix";
                        break;
                }
                comandaController.definirPagamento(forma);
                caixa.registrarComanda(comanda);
                new ComandaView().exibirComanda(comanda);
                salvarComandaEmArquivo(comanda, ARQUIVO_COMANDAS);
                System.out.println("Comanda registrada e salva.");
            } else if (opc == 4) {
                turnoAtivo = false;
            } else {
                System.out.println("Opção inválida.");
            }
        }

        double totalDia = caixa.fecharCaixa();
        caixa.salvarRelatorio(ARQUIVO_COMANDAS);
        salvarResumoCaixa(caixa, ARQUIVO_CAIXA);

        System.out.println("\n===== FECHAMENTO DO TURNO =====");
        for (ComandaModel c : caixa.getComandas()) {
            System.out.println(c.getCliente().getNome() + " - R$ " + c.getTotal() + " - " + c.getFormaPagamento());
        }
        System.out.println("TOTAL DO DIA: R$ " + totalDia);
        sc.close();
    }

    private static List<ClienteModel> carregarClientesDoArquivo() {
        List<ClienteModel> lista = new ArrayList<>();
        File file = new File(ARQUIVO_CLIENTES);
        if (!file.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.contains(";")) continue;
                String[] d = linha.split(";");
                if (d.length != 3) continue;
                lista.add(new ClienteModel(d[0], d[1], Float.parseFloat(d[2])));
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar clientes: " + e.getMessage());
        }
        return lista;
    }

    private static void salvarClientesNoArquivo(List<ClienteModel> clientes) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARQUIVO_CLIENTES))) {
            for (ClienteModel c : clientes) pw.println(c.getNome() + ";" + c.getCpf() + ";" + c.getTelefone());
        } catch (Exception e) {
            System.out.println("Erro ao salvar clientes: " + e.getMessage());
        }
    }

    private static void salvarComandaEmArquivo(ComandaModel comanda, String caminho) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(caminho, true))) {
            pw.println("Cliente:" + comanda.getCliente().getNome());
            for (var p : comanda.getItens()) pw.println(p.getNome() + ";" + p.getPreco());
            pw.println("TOTAL;" + comanda.getTotal());
            pw.println("PAGAMENTO;" + comanda.getFormaPagamento());
            pw.println("-----");
        } catch (Exception e) {
            System.out.println("Erro ao salvar comanda: " + e.getMessage());
        }
    }

    private static void salvarResumoCaixa(CaixaController caixa, String caminho) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(caminho, false))) {
            double total = caixa.fecharCaixa();
            pw.println("TOTAL_DO_DIA;" + total);
            int dinheiro = 0, debito = 0, credito = 0, pix = 0;
            for (var c : caixa.getComandas()) {
                switch (c.getFormaPagamento()) {
                    case "Dinheiro" -> dinheiro++;
                    case "Débito" -> debito++;
                    case "Crédito" -> credito++;
                    case "Pix" -> pix++;
                }
            }
            pw.println("Dinheiro_count;" + dinheiro);
            pw.println("Debito_count;" + debito);
            pw.println("Credito_count;" + credito);
            pw.println("Pix_count;" + pix);
        } catch (Exception e) {
            System.out.println("Erro ao salvar resumo do caixa: " + e.getMessage());
        }
    }
}
