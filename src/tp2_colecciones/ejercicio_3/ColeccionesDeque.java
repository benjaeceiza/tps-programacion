package tp2_colecciones.ejercicio_3;

import java.util.ArrayDeque;

public class ColeccionesDeque {
    
    public static void main(String[] args) {

        ArrayDeque<Integer> numeros = new ArrayDeque<>();

        // Insertamos numeros
        numeros.addFirst(2);
        numeros.addFirst(3);
        numeros.addLast(1);
        numeros.addLast(4);

        System.out.println("Coleccion: "+ numeros);
  
        // Removemos los numeros en los extremos
        int eliminadoPrincipio = numeros.removeFirst();
        int eliminadoFinal = numeros.removeLast();

        // Guardamos y mostramos
        System.out.println("Numero eliminado al pricipio: " + eliminadoPrincipio);
        System.out.println("Numero eliminado al final: " + eliminadoFinal);

        System.out.println("Coleccion actualizada: "+ numeros);
        
    }
}
