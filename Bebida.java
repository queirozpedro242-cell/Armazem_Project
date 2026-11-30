public class Bebida extends ProdutoPerecivel implements Fragil {
    private int volume = 1;
    private boolean alcoolica = false;

    public Bebida() {
        super();
    }

    public Bebida(String nome, String descricao, double preco, double peso,
            int quantidade, int estoqueMinimo, int tempoSeparacao,
            Data validade, double temperatura, int volume, boolean alcoolica) {
        super(nome, descricao, preco, peso, quantidade, estoqueMinimo, tempoSeparacao,
                validade, temperatura);
        setVolume(volume);
        setAlcoolica(alcoolica);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPreco() * 0.03;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Tipo: Bebida");
        super.exibirDetalhes();
        String texto = "Nao";
        if (alcoolica) {
            texto = "Sim";
        }
        System.out.println("Volume: " + volume + " ml | Alcoolica: " + texto);
    }

    @Override
    public double getTaxaEmbalagemEspecial() {
        return 4.0;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Manter em pe e evitar impactos.";
    }

    public int getVolume() {
        return volume;
    }

    public boolean setVolume(int volume) {
        if (volume <= 0) {
            System.out.println("Erro: o volume deve ser maior que zero.");
            return false;
        }
        this.volume = volume;
        return true;
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }

    public void setAlcoolica(boolean alcoolica) {
        this.alcoolica = alcoolica;
    }
}
