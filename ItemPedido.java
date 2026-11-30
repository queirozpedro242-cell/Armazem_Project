public class ItemPedido {
    private Produto produto;
    private int quantidade;

    public ItemPedido() {
    }

    public ItemPedido(Produto produto, int quantidade) {
        setProduto(produto);
        setQuantidade(quantidade);
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        if (produto != null && !produto.estaVencido()) {
            this.produto = produto;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean setQuantidade(int quantidade) {
        if (produto == null || quantidade <= 0 || quantidade > produto.getQuantidade()) {
            System.out.println("Erro: quantidade invalida ou maior que o estoque.");
            return false;
        }
        this.quantidade = quantidade;
        return true;
    }

    // Usa o fragil, sem depender de herança nessa classe
    private double getTaxaEmbalagem() {
        if (produto instanceof Fragil) {
            Fragil fragil = (Fragil) produto;
            return fragil.getTaxaEmbalagemEspecial();
        }
        return 0;
    }

    public double calcularValor() {
        return (produto.getPreco() + produto.calcularTaxaManuseio() + getTaxaEmbalagem())
                * quantidade;
    }

    public int calcularTempo() {
        return produto.getTempoSeparacao() * quantidade;
    }

    public void exibir() {
        System.out.printf("%d x %s = R$ %.2f%n", quantidade, produto.getNome(), calcularValor());
        if (produto instanceof Fragil) {
            Fragil fragil = (Fragil) produto;
            System.out.println("   Fragil: " + fragil.getInstrucoesManuseio());
        }
    }
}
