package tp3_funcional.ejercicio_2;

import java.util.stream.Stream;

public class ProcesamientoStreams {

    public static void main(String[] args) {
        
        long enteros = Stream.of(1,2,3,4,5,6,7,8,9,10)
        .filter(s->s>3)
        .peek(n-> System.out.println(n))
        .count(); 

    }
    
}
