public class Main {
    public static void main(String[] args) {
        System.out.println("=== Exercicio 2: Sobrecarga de Metodos - Calculadora ===\n");

        Calculadora calc = new Calculadora();

        System.out.println("somar(3, 5)         = " + calc.somar(3, 5));
        System.out.println("somar(3, 5, 7)      = " + calc.somar(3, 5, 7));
        System.out.println("somar(2.5, 4.8)     = " + calc.somar(2.5, 4.8));

        System.out.println("\n--- Explicacao ---");
        System.out.println("Sobrecarga (overload): mesmo nome de metodo, assinaturas diferentes.");
        System.out.println("O Java escolhe qual versao chamar pelo tipo e quantidade de argumentos.");
        System.out.println("Diferente da sobrescrita, tudo acontece na mesma classe.");
    }
}
