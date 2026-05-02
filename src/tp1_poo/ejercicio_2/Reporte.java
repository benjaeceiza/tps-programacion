package tp1_poo.ejercicio_2;

public class Reporte {

    private String encabezado;

    public Reporte(String encabezado) {
        this.encabezado = encabezado;
    }

    public void generarEncabezado() {

        System.out.println("Imprimiendo encabezado: " + this.encabezado);
    }

    public String obtenerCuerpo() {
        return "Este es el cuerpo del reporte correspondiente a: " + this.encabezado;
    }

    /*
     * EJERCICIO 2.3: Método con var-args 
     */
    public void imprimirSecciones(String... secciones) {
        System.out.println("Imprimiendo " + secciones.length + " secciones:");

        for (String seccion : secciones) {
            System.out.println(" - " + seccion);
        }
    }

    // Método main para ejecutar y comprobar la flexibilidad
    public static void main(String[] args) {
        Reporte miReporte = new Reporte("Reporte General");

        System.out.println("--- Prueba 1: Pasando TRES cadenas distintas ---");
        miReporte.imprimirSecciones("Introducción", "Desarrollo", "Conclusión");

        System.out.println("\n--- Prueba 2: SIN pasarle ningún argumento ---");
        // Comprobamos la flexibilidad: no tira error, el for-each simplemente no se ejecuta
        miReporte.imprimirSecciones();
    }

}