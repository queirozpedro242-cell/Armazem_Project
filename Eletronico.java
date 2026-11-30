public class Eletronico extends Produto implements Fragil {
    private int voltagem = 110;
    private int garantiaMeses = 0;

    public Eletronico() {
        super();
    }

    public Eletronico(String nome, String descricao, double preco, double peso,
            int quantidade, int estoqueMinimo, int tempoSeparacao,
            int voltagem, int garantiaMeses) {
        super(nome, descricao, preco, peso, quantidade, estoqueMinimo, tempoSeparacao);
        setVoltagem(voltagem);
        setGarantiaMeses(garantiaMeses);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: Eletronico");
        exibirDadosComuns();
        System.out.println("Voltagem: " + voltagem + " V | Garantia: " + garantiaMeses + " meses");
    }

    @Override
    public double getTaxaEmbalagemEspecial() {
        return 4.0;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Proteger contra quedas e umidade.";
    }

    public int getVoltagem() {
        return voltagem;
    }

    public boolean setVoltagem(int voltagem) {
        if (voltagem != 110 && voltagem != 220) {
            System.out.println("Erro: a voltagem deve ser 110 ou 220.");
            return false;
        }
        this.voltagem = voltagem;
        return true;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public boolean setGarantiaMeses(int meses) {
        if (meses < 0 || meses > 60) {
            System.out.println("Erro: a garantia deve estar entre 0 e 60 meses.");
            return false;
        }
        this.garantiaMeses = meses;
        return true;
    }
}
