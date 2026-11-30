import java.util.ArrayList;

public class MenuCliente {

    public void abrir(Cliente cliente, ArrayList<Armazem> armazens) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU DO CLIENTE ---");
            System.out.println("1 - Ver armazens");
            System.out.println("2 - Fazer pedido");
            System.out.println("0 - Logout");
            opcao = Leitor.lerInteiro("Opcao: ");

            if (opcao == 1) {
                listarArmazens(armazens);
            } else if (opcao == 2) {
                escolherArmazem(cliente, armazens);
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
    }

    private void listarArmazens(ArrayList<Armazem> armazens) {
        if (armazens.isEmpty()) {
            System.out.println("Nenhum armazem cadastrado.");
        }
        for (int i = 0; i < armazens.size(); i++) {
            Armazem a = armazens.get(i);
            System.out.println((i + 1) + " - " + a.getNome() + " | " + a.getEndereco());
        }
    }

    private void escolherArmazem(Cliente cliente, ArrayList<Armazem> armazens) {
        listarArmazens(armazens);
        if (armazens.isEmpty()) {
            return;
        }
        int numero = Leitor.lerInteiro("Numero do armazem: ");
        if (numero < 1 || numero > armazens.size()) {
            System.out.println("Armazem invalido.");
            return;
        }
        fazerPedido(new Pedido(cliente, armazens.get(numero - 1)));
    }

    private void fazerPedido(Pedido pedido) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- PEDIDO ---");
            System.out.println("1 - Ver produtos disponiveis");
            System.out.println("2 - Adicionar item");
            System.out.println("3 - Ver pedido");
            System.out.println("4 - Finalizar pedido");
            System.out.println("0 - Cancelar");
            opcao = Leitor.lerInteiro("Opcao: ");

            if (opcao == 1) {
                listarDisponiveis(pedido.getArmazem());
            } else if (opcao == 2) {
                adicionarItem(pedido);
            } else if (opcao == 3) {
                pedido.exibirResumo();
            } else if (opcao == 4) {
                if (pedido.finalizar()) {
                    pedido.exibirResumo();
                    System.out.println("Pedido finalizado!");
                    return;
                }
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
    }

    // Produtos vencidos ou sem estoque nao aparecem para o cliente
    private void listarDisponiveis(Armazem armazem) {
        boolean encontrou = false;
        for (Produto p : armazem.getProdutos()) {
            if (!p.estaVencido() && p.getQuantidade() > 0) {
                System.out.println("------------------------------");
                p.exibirDetalhes();
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum produto disponivel.");
        }
    }

    private void adicionarItem(Pedido pedido) {
        int codigo = Leitor.lerInteiro("Codigo do produto: ");
        Produto p = pedido.getArmazem().buscarProduto(codigo);
        if (p == null || p.estaVencido()) {
            System.out.println("Produto indisponivel.");
            return;
        }
        if (pedido.adicionarItem(p, Leitor.lerInteiro("Quantidade: "))) {
            System.out.println("Item adicionado!");
            pedido.exibirResumo();
        }
    }
}
