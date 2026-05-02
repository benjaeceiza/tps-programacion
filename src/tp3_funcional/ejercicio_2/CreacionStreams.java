package tp3_funcional.ejercicio_2;

import java.util.stream.Stream;

public class CreacionStreams {

    public static void main(String[] args) {

        long cantidadFinal = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct() // Elimina duplicados
                .skip(1) // Salta el primer elemento
                .limit(3) // Se queda solo con los siguientes 3 elementos
                .count(); // Operación final: cuenta cuántos quedaron

        System.out.println("El número total de elementos resultantes es: " + cantidadFinal);
    }

}
