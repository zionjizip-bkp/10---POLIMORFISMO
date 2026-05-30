public class Conversor {

    // Versao 1: Celsius para Fahrenheit
    public double converter(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // Versao 2: Quilometros para Milhas
    public double converter(double km, boolean paraMillhas) {
        return km * 0.621371;
    }

    // Versao 3: String para maiusculas
    public String converter(String texto) {
        return texto.toUpperCase();
    }
}
