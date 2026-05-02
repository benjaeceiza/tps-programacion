package tp4_excepciones.ejercicio_1;

public class MultiCatch {

    public static void main(String[] args) {

        String entrada = "0";

        try {

            int numero = Integer.parseInt(entrada);

            int resultado = 100 / numero;

            System.out.println("El resultado de la division es: " + resultado);

        } catch (NumberFormatException | ArithmeticException e) {

            System.out.println("Error de cálculo o conversion");

        }

    }

}
