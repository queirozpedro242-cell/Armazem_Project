import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        ArrayList<Armazem> armazens = new ArrayList<>();
        MenuGerente menuGerente = new MenuGerente();
        MenuCliente menuCliente = new MenuCliente();

        System.out.println("=== SISTEMA DE ARMAZEM ===");
        System.out.println("Informe a data de hoje.");
        Data.setHoje(Leitor.lerData("Data (dd/mm/aaaa): "));

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU INICIAL ---");
            System.out.println("1 - Login");
            System.out.println("2 - Cadastrar usuario");
            System.out.println("3 - Alterar data de hoje");
            System.out.println("0 - Sair");
            opcao = Leitor.lerInteiro("Opcao: ");

            if (opcao == 1) {
                Usuario u = login(usuarios);
                
                if (u instanceof GerenteArmazem) {
                    menuGerente.abrir((GerenteArmazem) u, armazens);
                } else if (u instanceof Cliente) {
                    menuCliente.abrir((Cliente) u, armazens);
                }
            } else if (opcao == 2) {
                cadastrarUsuario(usuarios);
            } else if (opcao == 3) {
                Data.setHoje(Leitor.lerData("Nova data (dd/mm/aaaa): "));
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
        System.out.println("Sistema encerrado.");
    }

    public static void cadastrarUsuario(ArrayList<Usuario> usuarios) {
        int perfil = Leitor.lerInteiro("Perfil (1 - Cliente, 2 - Gerente): ");
        Usuario novo;
        if (perfil == 1) {
            novo = new Cliente();
        } else if (perfil == 2) {
            novo = new GerenteArmazem();
        } else {
            System.out.println("Perfil invalido.");
            return;
        }

        // Cada while repete a pergunta ate o set aceitar o valor
        while (!novo.setNome(Leitor.lerTexto("Nome: ")));
        while (!novo.setEmail(Leitor.lerTexto("E-mail: ")));
        while (!novo.setSenha(Leitor.lerTexto("Senha: ")));

        if (buscarUsuario(usuarios, novo.getEmail()) != null) {
            System.out.println("Erro: e-mail ja cadastrado.");
        } else {
            usuarios.add(novo);
            System.out.println("Usuario cadastrado!");
        }
    }

    public static Usuario buscarUsuario(ArrayList<Usuario> usuarios, String email) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                return u;
            }
        }
        return null;
    }

    public static Usuario login(ArrayList<Usuario> usuarios) {
        Usuario u = buscarUsuario(usuarios, Leitor.lerTexto("E-mail: "));
        String senha = Leitor.lerTexto("Senha: ");
        if (u != null && u.autenticar(senha)) {
            System.out.println("Bem-vindo(a), " + u.getNome() + "!");
            return u;
        }
        System.out.println("E-mail ou senha incorretos.");
        return null;
    }
}
