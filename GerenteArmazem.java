public class GerenteArmazem extends Usuario {
    private Armazem armazem;

    public GerenteArmazem() {
        super();
    }

    public GerenteArmazem(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public void setArmazem(Armazem armazem) {
        if (armazem != null) {
            this.armazem = armazem;
        }
    }
}
