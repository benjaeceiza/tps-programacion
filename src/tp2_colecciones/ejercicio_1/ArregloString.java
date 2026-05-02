package tp2_colecciones.ejercicio_1;

import java.util.Arrays;

public class ArregloString {

    public static void main(String[] args) {

        String[] nombres = { "Laura", "Benjamin", "Martin" };

        System.out.println("Array desordenado");

        for (String n : nombres) {
            System.out.println("Nombre: " + n);
        }

        Arrays.sort(nombres);

        System.out.println("--------------------------");
        System.out.println("Array ordenado");

        for (String n : nombres) {
            System.out.println("Nombre: " + n);
        }

        String nombreABuscar = "Benjamin";
        int posicion = Arrays.binarySearch(nombres, nombreABuscar);

        if (posicion >= 0) {
            System.out.println("\nEncontrado! El nombre '" + nombreABuscar + "' se encuentra en el índice: " + posicion);
        } else {
            System.out.println("\nEl nombre '" + nombreABuscar + "' no se encuentra en el arreglo.");
        }

    }

}
