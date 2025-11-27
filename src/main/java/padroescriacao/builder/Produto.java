package padroescriacao.builder;

public class Produto {

    private String nome;
    private double preco;
    private String categoria;

    public Produto() {
        this.nome = "";
        this.preco = 0.0;
        this.categoria = "";
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
