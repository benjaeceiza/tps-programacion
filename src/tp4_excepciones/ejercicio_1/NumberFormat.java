package tp4_excepciones.ejercicio_1;

public class NumberFormat {

    public static void main(String[] args) {

        String cadena = "abc";

        try {

            int number = Integer.parseInt(cadena);

        } catch (NumberFormatException e) {

            System.out.println("Mensaje de error: " + e.getMessage());
            System.out.println("Tipo de clase: " + e.getClass().getName());

        }
    }
}
