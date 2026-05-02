package tp2_colecciones.ejercicio_5;

/* * Implementamos Comparable y le decimos 
 * con que tipo de objeto se va a comparar (con otros Empleados)
 */
public class Empleado implements Comparable<Empleado> {

    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public int getEdad() {
        return this.edad;
    }

    public String getNombre() {
        return this.nombre;
    }

    @Override
    public int compareTo(Empleado otroEmpleado) {

        return Integer.compare(this.edad, otroEmpleado.getEdad());
    }

    // Sobrescribimos toString para que la consola muestre algo legible
    @Override
    public String toString() {
        return this.nombre + " (" + this.edad + " años)";
    }
}