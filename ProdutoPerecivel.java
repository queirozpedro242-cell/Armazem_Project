public abstract class ProdutoPerecivel extends Produto {
    private Data dataValidade = Data.getHoje();
    private double temperatura = 0;

    public ProdutoPerecivel() {
        super();
    }

    public ProdutoPerecivel(String nome, String descricao, double preco, double peso,
            int quantidade, int estoqueMinimo, int tempoSeparacao,
            Data dataValidade, double temperatura) {
        super(nome, descricao, preco, peso, quantidade, estoqueMinimo, tempoSeparacao);
        setDataValidade(dataValidade);
        setTemperatura(temperatura);
    }

    @Override
    public void exibirDetalhes() {
        exibirDadosComuns();
        System.out.println("Validade: " + dataValidade + " | Temperatura: " + temperatura + " C");
    }

    // recebe tambem a validade do novo lote
    public boolean reabastecer(int quantidade, Data novaValidade) {
        if (quantidade <= 0) {
            System.out.println("Erro: a quantidade deve ser maior que zero.");
            return false;
        }
        if (!setDataValidade(novaValidade)) {
            return false;
        }
        return reabastecer(quantidade);
    }

    @Override
    public boolean estaVencido() {
        return dataValidade.antesDe(Data.getHoje());
    }

    public Data getDataValidade() {
        return dataValidade;
    }

    public boolean setDataValidade(Data data) {
        if (data == null || data.antesDe(Data.getHoje())) {
            System.out.println("Erro: a validade nao pode estar no passado.");
            return false;
        }
        this.dataValidade = data;
        return true;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
}
