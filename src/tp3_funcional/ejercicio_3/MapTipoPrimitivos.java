package tp3_funcional.ejercicio_3;

import java.util.stream.Stream;

public class MapTipoPrimitivos {

    public static void main(String[] args) {
        int totalLetras = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();

                
        System.out.println("El total de letras es: "+ totalLetras);               
    }

}
