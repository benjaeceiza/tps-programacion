package tp4_excepciones.ejercicio_2;

public class FailFast {

    public static void main(String[] args) {
        System.out.println("--- Prueba 1: Datos correctos ---");
        registrarUsuario("Leandro", 25);

        System.out.println("\n--- Prueba 2: Datos incorrectos ---");
        try {

            registrarUsuario("   ", -5);
        } catch (IllegalArgumentException e) {

            System.out.println("El Error: " + e.getClass().getName());
        }
    }

    public static void registrarUsuario(String nombre, int edad) {

        if (nombre == null || nombre.isEmpty() || edad < 0) {
            throw new IllegalArgumentException();
        }
    }

}
