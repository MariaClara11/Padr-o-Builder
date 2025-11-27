package padroescriacao.builder;

public class ProdutoBuilder {

    private Produto produto;

    public ProdutoBuilder() {
        produto = new Produto();
    }

    public Produto build() {
        if (produto.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
        return produto;
    }

    public ProdutoBuilder setNome(String nome) {
        produto.setNome(nome);
        return this;
    }

    public ProdutoBuilder setPreco(double preco) {
        produto.setPreco(preco);
        return this;
    }

    public ProdutoBuilder setCategoria(String categoria) {
        produto.setCategoria(categoria);
        return this;
    }
}
