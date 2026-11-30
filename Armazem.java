import java.util.ArrayList;

public class Armazem implements GerenciavelEstoque {
    private String nome = "Sem nome";
    private Endereco endereco;
    private double capacidadeMaxima = 1000;
    private ArrayList<Produto> produtos = new ArrayList<>();
    private int proximoCodigo = 1;

    public Armazem() {
        endereco = new Endereco();
    }

    public Armazem(String nome, String rua, int numero, String cidade, double capacidadeMaxima) {
        endereco = new Endereco(rua, numero, cidade);
        setNome(nome);
        setCapacidadeMaxima(capacidadeMaxima);
    }

    public String getNome() {
        return nome;
    }

    public boolean setNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            System.out.println("Erro: o nome precisa de pelo menos 3 caracteres.");
            return false;
        }
        this.nome = nome;
        return true;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public double getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public boolean setCapacidadeMaxima(double capacidade) {
        if (!(capacidade > 0) || capacidade < getPesoOcupado()) {
            System.out.println("Erro: a capacidade deve ser maior que zero e comportar os "
                    + getPesoOcupado() + " kg armazenados.");
            return false;
        }
        this.capacidadeMaxima = capacidade;
        return true;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public double getPesoOcupado() {
        double total = 0;
        for (Produto p : produtos) {
            total = total + p.getPeso() * p.getQuantidade();
        }
        return total;
    }

    private boolean cabe(double pesoNovo, double espacoDisponivel) {
        if (pesoNovo > espacoDisponivel + 0.000001) {
            System.out.printf("Erro: capacidade excedida. Espaco disponivel: %.2f kg%n",
                    espacoDisponivel);
            return false;
        }
        return true;
    }

    @Override
    public boolean adicionarProduto(Produto produto) {
        double disponivel = capacidadeMaxima - getPesoOcupado();
        if (!cabe(produto.getPeso() * produto.getQuantidade(), disponivel)) {
            return false;
        }
        produto.setCodigo(proximoCodigo);
        proximoCodigo++;
        produtos.add(produto);
        return true;
    }

    @Override
    public boolean atualizarProduto(int codigo, Produto novo) {
        Produto antigo = buscarProduto(codigo);
        if (antigo == null) {
            return false;
        }
        // O peso do produto antigo volta a ficar disponivel
        double disponivel = capacidadeMaxima - getPesoOcupado()
                + antigo.getPeso() * antigo.getQuantidade();
        if (!cabe(novo.getPeso() * novo.getQuantidade(), disponivel)) {
            return false;
        }
        novo.setCodigo(codigo);
        produtos.set(produtos.indexOf(antigo), novo);
        return true;
    }

    @Override
    public boolean removerProduto(int codigo) {
        Produto p = buscarProduto(codigo);
        if (p == null) {
            return false;
        }
        produtos.remove(p);
        return true;
    }

    @Override
    public Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }

    public boolean reabastecer(Produto p, int quantidade) {
        double disponivel = capacidadeMaxima - getPesoOcupado();
        if (!cabe(p.getPeso() * quantidade, disponivel)) {
            return false;
        }
        return p.reabastecer(quantidade);
    }

    public boolean reabastecer(ProdutoPerecivel p, int quantidade, Data novaValidade) {
        double disponivel = capacidadeMaxima - getPesoOcupado();
        if (!cabe(p.getPeso() * quantidade, disponivel)) {
            return false;
        }
        return p.reabastecer(quantidade, novaValidade);
    }
}
