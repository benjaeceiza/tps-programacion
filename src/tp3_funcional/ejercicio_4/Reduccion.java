package tp3_funcional.ejercicio_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Reduccion {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(List.of(1, 1, 3, 4, 5, 6, 7, 8, 9));

        Optional<Integer> sumaTotal = numeros.stream()
                .reduce((a, b) -> a + b);

        if (sumaTotal.isPresent()) {
            System.out.println("EL resultado de la suma es: " + sumaTotal.get());
        } else {
            System.out.println("No se pudo realizar la suma");
        }
    }
}
