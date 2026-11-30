public abstract class Produto {
    private int codigo;
    private String nome = "Sem nome";
    private String descricao = "Sem descricao";
    private double preco = 1;
    private double peso = 1;
    private int quantidade = 0;
    private int estoqueMinimo = 0;
    private int tempoSeparacao = 1;

    public Produto() {
    }

    public Produto(String nome, String descricao, double preco, double peso,
            int quantidade, int estoqueMinimo, int tempoSeparacao) {
        setNome(nome);
        setDescricao(descricao);
        setPreco(preco);
        setPeso(peso);
        setQuantidade(quantidade);
        setEstoqueMinimo(estoqueMinimo);
        setTempoSeparacao(tempoSeparacao);
    }

    public abstract double calcularTaxaManuseio();

    public abstract void exibirDetalhes();

    // Parte comum usada pelas subclasses
    protected void exibirDadosComuns() {
        System.out.println("[" + codigo + "] " + nome + " - " + descricao);
        System.out.printf("Preco: R$ %.2f | Taxa de manuseio: R$ %.2f%n",
                preco, calcularTaxaManuseio());
        System.out.println("Peso: " + peso + " kg | Estoque: " + quantidade
                + " (minimo " + estoqueMinimo + ")");
        System.out.println("Separacao: " + tempoSeparacao + " min por unidade");
    }

    public boolean reabastecer(int quantidadeNova) {
        if (quantidadeNova <= 0) {
            System.out.println("Erro: a quantidade deve ser maior que zero.");
            return false;
        }
        quantidade = quantidade + quantidadeNova;
        return true;
    }

    public boolean estoqueBaixo() {
        return quantidade <= estoqueMinimo;
    }

    public boolean estaVencido() {
        return false;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo > 0) {
            this.codigo = codigo;
        }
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

    public String getDescricao() {
        return descricao;
    }

    public boolean setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            System.out.println("Erro: informe a descricao.");
            return false;
        }
        this.descricao = descricao;
        return true;
    }

    public double getPreco() {
        return preco;
    }

    public boolean setPreco(double preco) {
        if (!(preco > 0)) {
            System.out.println("Erro: o preco deve ser maior que zero.");
            return false;
        }
        this.preco = preco;
        return true;
    }

    public double getPeso() {
        return peso;
    }

    public boolean setPeso(double peso) {
        if (!(peso > 0)) {
            System.out.println("Erro: o peso deve ser maior que zero.");
            return false;
        }
        this.peso = peso;
        return true;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean setQuantidade(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Erro: a quantidade nao pode ser negativa.");
            return false;
        }
        this.quantidade = quantidade;
        return true;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public boolean setEstoqueMinimo(int estoqueMinimo) {
        if (estoqueMinimo < 0) {
            System.out.println("Erro: o estoque minimo nao pode ser negativo.");
            return false;
        }
        this.estoqueMinimo = estoqueMinimo;
        return true;
    }

    public int getTempoSeparacao() {
        return tempoSeparacao;
    }

    public boolean setTempoSeparacao(int tempoSeparacao) {
        if (tempoSeparacao <= 0) {
            System.out.println("Erro: o tempo deve ser maior que zero.");
            return false;
        }
        this.tempoSeparacao = tempoSeparacao;
        return true;
    }
}
