public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercicio 1: Sobrescrita de Metodos - Veiculos ===\n");

        // Polimorfismo: referencia do tipo base, objeto do tipo filho
        Veiculo v1 = new Veiculo();
        Veiculo v2 = new Carro();
        Veiculo v3 = new Bicicleta();

        v1.mover();
        v2.mover();
        v3.mover();

        System.out.println("\n--- Explicacao ---");
        System.out.println("Cada objeto chama o metodo mover() da sua propria classe,");
        System.out.println("mesmo sendo referenciado como Veiculo (classe base).");
        System.out.println("Isso e polimorfismo por sobrescrita (override).");
    }
}
