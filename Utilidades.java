import java.util.Random;

public class Utilidades {

    public static int calcularFactorial(int n) {
        if (n < 0) {
            return -1; 
        }

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * calcularFactorial(n - 1);
    }

    public static String generarCodigoUnico(int longitud) {
        if (longitud <= 0) {
            return "";
        }

        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random rand = new Random();
        char c = caracteres.charAt(rand.nextInt(caracteres.length()));

        return c + generarCodigoUnico(longitud - 1);
    }

    public static int contarDigitos(int numero) {
        numero = Math.abs(numero); 

        if (numero < 10) {
            return 1;
        }

        return 1 + contarDigitos(numero / 10);
    }
}
