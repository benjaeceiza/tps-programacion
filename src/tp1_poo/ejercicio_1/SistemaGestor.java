package tp1_poo.ejercicio_1;

/**
 * Ejercicio 1.1 y 1.2: La clase SistemaGestor actúa como el núcleo central para la 
 * administración de recursos y operaciones dentro de la aplicación.
 * 
 * @author Benjamin
 * @version 1.1
 */
public class SistemaGestor {

    /*
     * EJERCICIO 1.2: Declaración de una constante.
     * 
     * ¿Por qué usamos 'static'? 
     * Porque este campo le pertenece a la CLASE SistemaGestor en sí misma, 
     * y no a los objetos (instancias) que podamos crear de ella. Es decir, no hace 
     * falta hacer un 'new SistemaGestor()' para acceder a MAX_CONEXIONES, y 
     * su valor se comparte en todo el sistema.
     * 
     * ¿Por qué usamos 'final'? 
     * Porque lo convierte en una CONSTANTE. Una vez que se le asigna el valor (10),
     * es imposible reasignarlo o modificarlo en cualquier otra parte del código.
     */
    public static final int MAX_CONEXIONES = 10;

    /**
     * Método creado para el Ejercicio 1.2 que imprime el valor de la constante.
     */
    public static void imprimirMaxConexiones() {
        System.out.println("Límite máximo de conexiones permitidas: " + MAX_CONEXIONES);
    }

    public static void main(String[] args) {
        
        // --- Código del Ejercicio 1.1 ---
        String estadoCarga = "INICIANDO";
        boolean sistemaActivo = true;
        double versionSoftware = 1.1;
        int procesosActivos = 5;

        System.out.println("Sistema Gestor v" + versionSoftware + " - Estado: " + estadoCarga);
        System.out.println("Procesos en cola: " + procesosActivos);
        System.out.println("--------------------------------------------------");

        // --- Código del Ejercicio 1.2 ---
        // Llamamos al método directamente porque también es static
        imprimirMaxConexiones();
        
        // Si intentamos hacer esto, Java nos tiraría un error de compilación:
        // MAX_CONEXIONES = 15; // ERROR: Cannot assign a value to final variable
    }
}