public interface GerenciavelEstoque {
    boolean adicionarProduto(Produto produto);

    boolean atualizarProduto(int codigo, Produto novo);

    boolean removerProduto(int codigo);

    Produto buscarProduto(int codigo);
}
