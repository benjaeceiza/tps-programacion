package tp3_funcional.ejercicio_4;

import java.util.stream.Stream;

public class Comprobacioneslogicas {

    public static void main(String[] args) {

        boolean valor = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .anyMatch(n -> n > 5);

        boolean valor2 = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .allMatch(n -> n > 5);

        boolean valor3 = Stream.of(2, 5, 7, 3, 6, 2, 3)
                .noneMatch(n -> n > 5);

                System.out.println("Valor 1: "+ valor);
                System.out.println("Valor 2: "+ valor2);
                System.out.println("Valor 3: "+ valor3);
    }

}
