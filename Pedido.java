import java.util.ArrayList;

public class Pedido {
    private Cliente cliente; 
    private Armazem armazem; 
    private ArrayList<ItemPedido> itens = new ArrayList<>();
    private String status = "ABERTO";

    public Pedido() {
        cliente = new Cliente();
        armazem = new Armazem();
    }

    public Pedido(Cliente cliente, Armazem armazem) {
        this.cliente = cliente;
        this.armazem = armazem;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public String getStatus() {
        return status;
    }

    public boolean adicionarItem(Produto produto, int quantidade) {
        if (status.equals("FINALIZADO")) {
            System.out.println("Erro: pedido finalizado nao pode ser alterado.");
            return false;
        }
        if (produto == null || !armazem.getProdutos().contains(produto) || produto.estaVencido()) {
            System.out.println("Erro: produto indisponivel.");
            return false;
        }
        if (quantidade <= 0 || quantidade > produto.getQuantidade()) {
            System.out.println("Erro: quantidade invalida. Estoque: " + produto.getQuantidade());
            return false;
        }
        // Se o produto ja esta no pedido, soma a quantidade
        for (ItemPedido item : itens) {
            if (item.getProduto() == produto) {
                return item.setQuantidade(item.getQuantidade() + quantidade);
            }
        }
        itens.add(new ItemPedido(produto, quantidade));
        return true;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total = total + item.calcularValor();
        }
        return total;
    }

    public int calcularTempoEspera() {
        int tempo = 0;
        for (ItemPedido item : itens) {
            tempo = tempo + item.calcularTempo();
        }
        return tempo;
    }

    public boolean finalizar() {
        if (status.equals("FINALIZADO") || itens.isEmpty()) {
            System.out.println("Erro: o pedido precisa estar aberto e ter pelo menos um item.");
            return false;
        }
        
        for (ItemPedido item : itens) {
            Produto p = item.getProduto();
            if (item.getQuantidade() > p.getQuantidade() || p.estaVencido()) {
                System.out.println("Erro: problema no item " + p.getNome());
                return false;
            }
        }
        for (ItemPedido item : itens) {
            Produto p = item.getProduto();
            p.setQuantidade(p.getQuantidade() - item.getQuantidade());
        }
        status = "FINALIZADO";
        return true;
    }

    public void exibirResumo() {
        System.out.println("\n===== PEDIDO (" + status + ") =====");
        System.out.println("Cliente: " + cliente.getNome());
        for (ItemPedido item : itens) {
            item.exibir();
        }
        System.out.printf("TOTAL: R$ %.2f%n", calcularTotal());
        System.out.println("Tempo estimado de espera: " + calcularTempoEspera() + " min");
    }
}
