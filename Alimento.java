public class Alimento extends ProdutoPerecivel {
    private String categoria = "Geral";
    private boolean organico = false;

    public Alimento() {
        super();
    }

    public Alimento(String nome, String descricao, double preco, double peso,
            int quantidade, int estoqueMinimo, int tempoSeparacao,
            Data validade, double temperatura, String categoria, boolean organico) {
        super(nome, descricao, preco, peso, quantidade, estoqueMinimo, tempoSeparacao,
                validade, temperatura);
        setCategoria(categoria);
        setOrganico(organico);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPreco() * 0.02;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: Alimento");
        super.exibirDetalhes();
        String texto = "Nao";
        if (organico) {
            texto = "Sim";
        }
        System.out.println("Categoria: " + categoria + " | Organico: " + texto);
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean setCategoria(String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            System.out.println("Erro: informe a categoria.");
            return false;
        }
        this.categoria = categoria;
        return true;
    }

    public boolean isOrganico() {
        return organico;
    }

    public void setOrganico(boolean organico) {
        this.organico = organico;
    }
}
