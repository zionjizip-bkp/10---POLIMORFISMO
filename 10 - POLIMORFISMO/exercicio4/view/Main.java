public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercicio 4: Sobrescrita - Pagamentos ===\n");

        Pagamento p1 = new Pagamento();
        Pagamento p2 = new PagamentoCartao();
        Pagamento p3 = new PagamentoBoleto();

        p1.processarPagamento();
        p2.processarPagamento();
        p3.processarPagamento();

        System.out.println("\n--- Explicacao ---");
        System.out.println("Para adicionar um novo tipo de pagamento (ex: Pix),");
        System.out.println("basta criar uma nova subclasse e sobrescrever o metodo.");
        System.out.println("A classe base Pagamento nunca precisa ser alterada.");
    }
}
