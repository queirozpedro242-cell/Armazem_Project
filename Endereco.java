public class Endereco {
    private String rua = "Sem rua";
    private int numero = 1;
    private String cidade = "Sem cidade";

    public Endereco() {
    }

    public Endereco(String rua, int numero, String cidade) {
        setRua(rua);
        setNumero(numero);
        setCidade(cidade);
    }

    public String getRua() {
        return rua;
    }

    public boolean setRua(String rua) {
        if (rua == null || rua.trim().isEmpty()) {
            System.out.println("Erro: informe a rua.");
            return false;
        }
        this.rua = rua;
        return true;
    }

    public int getNumero() {
        return numero;
    }

    public boolean setNumero(int numero) {
        if (numero <= 0) {
            System.out.println("Erro: o numero deve ser maior que zero.");
            return false;
        }
        this.numero = numero;
        return true;
    }

    public String getCidade() {
        return cidade;
    }

    public boolean setCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty()) {
            System.out.println("Erro: informe a cidade.");
            return false;
        }
        this.cidade = cidade;
        return true;
    }

    @Override
    public String toString() {
        return rua + ", " + numero + " - " + cidade;
    }
}
