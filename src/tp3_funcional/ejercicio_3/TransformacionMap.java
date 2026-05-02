package tp3_funcional.ejercicio_3;

import java.util.stream.Stream;

public class TransformacionMap {

    public static void main(String[] args) {
        Stream.of("Juan", "Maria", "Ana")
                .map(s -> s.toUpperCase())
                .forEach(nombre -> System.out.println(nombre));
    }
}
