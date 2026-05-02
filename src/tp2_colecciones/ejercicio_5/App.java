package tp2_colecciones.ejercicio_5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class App {

    public static void main(String[] args) {
        
        // 1. Creamos varios empleados
        Empleado e1 = new Empleado("Marta", 45);
        Empleado e2 = new Empleado("Benjamin", 22);
        Empleado e3 = new Empleado("Leandro", 30);

        // 2. Agregamos los empleados a una lista 
        ArrayList<Empleado> empleados = new ArrayList<>(List.of(e1, e2, e3));

        System.out.println("Lista ANTES de ordenar:");
        System.out.println(empleados);

        // Este metodo va a buscar automáticamente el compareTo() 
        Collections.sort(empleados);

        System.out.println("\nLista DESPUÉS de ordenar (por edad):");
        System.out.println(empleados);


        // Orden Personalizado (por nombre usando Comparator) ---
        // Instanciamos nuestro comparador personalizado
        ComparadorPorNombre comparador = new ComparadorPorNombre();
        
        // Le pasamos a sort() tanto la lista como el comparador
        Collections.sort(empleados, comparador);
        
        System.out.println("\nLista ORDENADA POR NOMBRE (Comparator):");
        System.out.println(empleados);
    }
}