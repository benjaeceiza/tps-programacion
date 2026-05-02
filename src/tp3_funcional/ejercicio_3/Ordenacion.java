package tp3_funcional.ejercicio_3;

import java.util.List;


public class Ordenacion {

    public static void main(String[] args) {

        List<String> nombres = List.of("Leandro", "Marta", "Sol", "Ana");

        System.out.println("--- Orden Natural  ---");

        nombres.stream()
                .sorted()
                .forEach(nombre -> System.out.println(nombre));

        System.out.println("\n--- Orden por Longitud  ---");

        nombres.stream()
                .sorted((a, b) -> a.length() - b.length())
                .forEach(nombre -> System.out.println(nombre));
    }

}
