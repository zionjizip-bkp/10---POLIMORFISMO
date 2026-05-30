public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercicio 3: Sobrecarga de Construtores - Produto ===\n");

        Produto p1 = new Produto("Caneta");
        Produto p2 = new Produto("Caderno", 15.90);
        Produto p3 = new Produto("Mochila", 129.90, 50);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\n--- Explicacao ---");
        System.out.println("Cada construtor aceita um conjunto diferente de dados.");
        System.out.println("Isso permite criar objetos com mais ou menos informacoes");
        System.out.println("dependendo do que estiver disponivel no momento.");
    }
}
