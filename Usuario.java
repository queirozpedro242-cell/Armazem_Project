public abstract class Usuario {
    private String nome = "Sem nome";
    private String email = "sem@email";
    private String senha = "123456";

    public Usuario() {
    }

    public Usuario(String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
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

    public String getEmail() {
        return email;
    }

    public boolean setEmail(String email) {
        if (email == null || !email.contains("@")) {
            System.out.println("Erro: o e-mail precisa ter @.");
            return false;
        }
        this.email = email;
        return true;
    }

    public boolean setSenha(String senha) {
        if (senha == null || senha.length() < 6) {
            System.out.println("Erro: a senha precisa de pelo menos 6 caracteres.");
            return false;
        }
        this.senha = senha;
        return true;
    }

    public boolean autenticar(String tentativa) {
        return senha.equals(tentativa);
    }
}
