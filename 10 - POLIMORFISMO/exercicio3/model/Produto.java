public class Produto {

    private String nome;
    private double preco;
    private int quantidade;

    // Construtor 1: so nome
    public Produto(String nome) {
        this.nome = nome;
        this.preco = 0.0;
        this.quantidade = 0;
    }

    // Construtor 2: nome e preco
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    // Construtor 3: nome, preco e quantidade
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return "Produto: " + nome +
               " | Preco: R$ " + String.format("%.2f", preco) +
               " | Estoque: " + quantidade;
    }
}
