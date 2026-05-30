public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercicio 5: Sobrecarga de Metodos - Conversor ===\n");

        Conversor conv = new Conversor();

        double fahrenheit = conv.converter(100.0);
        System.out.println("100 Celsius      = " + fahrenheit + " Fahrenheit");

        double milhas = conv.converter(10.0, true);
        System.out.println("10 km            = " + String.format("%.4f", milhas) + " milhas");

        String maiusculo = conv.converter("hello world");
        System.out.println("'hello world'    = '" + maiusculo + "'");

        System.out.println("\n--- Explicacao ---");
        System.out.println("O mesmo nome 'converter' funciona para temperatura, distancia e texto.");
        System.out.println("O Java diferencia as versoes pelo tipo/quantidade dos parametros.");
        System.out.println("Isso evita nomes como converterCelsius(), converterKm(), etc.");
    }
}
