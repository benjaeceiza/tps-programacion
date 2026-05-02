package tp4_excepciones.ejercicio_1;

public class BloqueFinally {

    public static void main(String[] args) {

        try {
            int division = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Mensaje de error: " + e.getMessage());
            System.out.println("Tipo de clase: " + e.getClass().getName());
        } finally {

            System.out.println("Limpieza final");
        }

    }

}
