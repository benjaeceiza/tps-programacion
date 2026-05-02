package tp3_funcional.ejercicio_1;

import java.util.ArrayList;
import java.util.List;

public class OrdenacionComparator { 

    public static void main(String[] args) {
        
        List<String> comidas = new ArrayList<>(List.of("Hamburguesa", "Pan", "Empanada", "Fideos", "Pizza"));

        System.out.println("Lista original:");
        System.out.println(comidas);

        comidas.sort((a, b) -> a.length() - b.length());

        System.out.println("\nLista ordenada por longitud:");
        System.out.println(comidas);    
    }
}