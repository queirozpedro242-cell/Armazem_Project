import java.util.ArrayList;

public class MenuGerente {

    public void abrir(GerenteArmazem gerente, ArrayList<Armazem> armazens) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n--- MENU DO GERENTE ---");
            System.out.println("1 - Cadastrar/editar armazem");
            System.out.println("2 - Cadastrar produto");
            System.out.println("3 - Listar produtos e alertas");
            System.out.println("4 - Editar produto");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Reabastecer produto");
            System.out.println("0 - Logout");
            opcao = Leitor.lerInteiro("Opcao: ");

            Armazem armazem = gerente.getArmazem();
            if (opcao == 1) {
                salvarArmazem(gerente, armazens);
            } else if (opcao != 0 && armazem == null) {
                System.out.println("Cadastre o armazem primeiro (opcao 1).");
            } else if (opcao == 2) {
                cadastrarProduto(armazem);
            } else if (opcao == 3) {
                listarProdutos(armazem);
            } else if (opcao == 4) {
                editarProduto(armazem);
            } else if (opcao == 5) {
                removerProduto(armazem);
            } else if (opcao == 6) {
                reabastecerProduto(armazem);
            } else if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        }
    }

    private void salvarArmazem(GerenteArmazem gerente, ArrayList<Armazem> armazens) {
        Armazem a = gerente.getArmazem();
        if (a == null) {
            a = new Armazem();
        }
        while (!a.setNome(Leitor.lerTexto("Nome do armazem: ")));
        while (!a.getEndereco().setRua(Leitor.lerTexto("Rua: ")));
        while (!a.getEndereco().setNumero(Leitor.lerInteiro("Numero: ")));
        while (!a.getEndereco().setCidade(Leitor.lerTexto("Cidade: ")));
        while (!a.setCapacidadeMaxima(Leitor.lerDecimal("Capacidade maxima (kg): ")));

        if (gerente.getArmazem() == null) {
            gerente.setArmazem(a);
            armazens.add(a);
        }
        System.out.println("Armazem salvo!");
    }

    private Produto criarProduto() {
        int tipo = Leitor.lerInteiro("Tipo (1 - Alimento, 2 - Bebida, 3 - Eletronico): ");
        Produto p;
        if (tipo == 1) {
            p = new Alimento();
        } else if (tipo == 2) {
            p = new Bebida();
        } else if (tipo == 3) {
            p = new Eletronico();
        } else {
            System.out.println("Tipo invalido.");
            return null;
        }

        while (!p.setNome(Leitor.lerTexto("Nome: ")));
        while (!p.setDescricao(Leitor.lerTexto("Descricao: ")));
        while (!p.setPreco(Leitor.lerDecimal("Preco unitario (R$): ")));
        while (!p.setPeso(Leitor.lerDecimal("Peso (kg): ")));
        while (!p.setQuantidade(Leitor.lerInteiro("Quantidade em estoque: ")));
        while (!p.setEstoqueMinimo(Leitor.lerInteiro("Estoque minimo: ")));
        while (!p.setTempoSeparacao(Leitor.lerInteiro("Separacao (min por unidade): ")));

        // Campos exclusivos de cada tipo
        if (p instanceof ProdutoPerecivel) {
            ProdutoPerecivel perecivel = (ProdutoPerecivel) p;
            while (!perecivel.setDataValidade(Leitor.lerData("Validade (dd/mm/aaaa): ")));
            perecivel.setTemperatura(Leitor.lerDecimal("Temperatura de conservacao (C): "));
        }
        if (p instanceof Alimento) {
            Alimento alimento = (Alimento) p;
            while (!alimento.setCategoria(Leitor.lerTexto("Categoria: ")));
            alimento.setOrganico(Leitor.lerSimNao("Organico?"));
        } else if (p instanceof Bebida) {
            Bebida bebida = (Bebida) p;
            while (!bebida.setVolume(Leitor.lerInteiro("Volume (ml): ")));
            bebida.setAlcoolica(Leitor.lerSimNao("Alcoolica?"));
        } else if (p instanceof Eletronico) {
            Eletronico eletronico = (Eletronico) p;
            while (!eletronico.setVoltagem(Leitor.lerInteiro("Voltagem (110/220): ")));
            while (!eletronico.setGarantiaMeses(Leitor.lerInteiro("Garantia (meses): ")));
        }
        return p;
    }

    private void cadastrarProduto(Armazem armazem) {
        Produto p = criarProduto();
        if (p != null && armazem.adicionarProduto(p)) {
            System.out.println("Produto cadastrado com codigo " + p.getCodigo());
        }
    }

    private void listarProdutos(Armazem armazem) {
        if (armazem.getProdutos().isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        }
        for (Produto p : armazem.getProdutos()) {
            System.out.println("------------------------------");
            if (p.estaVencido()) {
                System.out.println("!!! PRODUTO VENCIDO !!!");
            }
            if (p.estoqueBaixo()) {
                System.out.println("*** ESTOQUE BAIXO ***");
            }
            p.exibirDetalhes(); // polimorfismo
        }
    }

    private Produto escolherProduto(Armazem armazem) {
        Produto p = armazem.buscarProduto(Leitor.lerInteiro("Codigo do produto: "));
        if (p == null) {
            System.out.println("Produto nao encontrado.");
        }
        return p;
    }

    private void editarProduto(Armazem armazem) {
        Produto antigo = escolherProduto(armazem);
        if (antigo != null) {
            System.out.println("Digite os novos dados do produto.");
            Produto novo = criarProduto();
            if (novo != null && armazem.atualizarProduto(antigo.getCodigo(), novo)) {
                System.out.println("Produto atualizado!");
            }
        }
    }

    private void removerProduto(Armazem armazem) {
        Produto p = escolherProduto(armazem);
        if (p != null && Leitor.lerSimNao("Remover " + p.getNome() + "?")) {
            armazem.removerProduto(p.getCodigo());
            System.out.println("Produto removido.");
        }
    }

    private void reabastecerProduto(Armazem armazem) {
        Produto p = escolherProduto(armazem);
        if (p == null) {
            return;
        }
        int quantidade = Leitor.lerInteiro("Quantidade a adicionar: ");
        boolean deuCerto;
        if (p instanceof ProdutoPerecivel) {
            Data validade = Leitor.lerData("Validade do novo lote (dd/mm/aaaa): ");
            deuCerto = armazem.reabastecer((ProdutoPerecivel) p, quantidade, validade);
        } else {
            deuCerto = armazem.reabastecer(p, quantidade);
        }
        if (deuCerto) {
            System.out.println("Novo estoque: " + p.getQuantidade());
        }
    }
}
