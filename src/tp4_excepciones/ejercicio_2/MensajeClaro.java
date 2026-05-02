package tp4_excepciones.ejercicio_2;

public class MensajeClaro {
       
    public static void main(String[] args) {
        
        try {
            registrarUsuario("Agustin", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("El Error: " + e.getMessage());
        }
    }

    public static void registrarUsuario(String nombre, int edad) {

        if (nombre == null || nombre.isEmpty() || edad < 0) {
            throw new IllegalArgumentException("La edad no debe ser menor a 0");
        }
    }
}
