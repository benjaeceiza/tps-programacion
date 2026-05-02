package tp3_funcional.ejercicio_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReduccionToColeccion {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(List.of(1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9));

        List<Integer> nuevaLista = numeros.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Lista vieja: ");
        System.out.println(numeros);
        System.out.println("Lista nueva: ");
        System.out.println(nuevaLista);

        // Segunda parte
        List<Persona> listaPersonas = new ArrayList<>();
        listaPersonas.add(new Persona(11111111, "Juan"));
        listaPersonas.add(new Persona(22222222, "Maria"));
        listaPersonas.add(new Persona(33333333, "Ana"));

        Map<Integer, String> mapaPersonas = listaPersonas.stream()
                .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));

        // Imprimimos el mapa resultante
        System.out.println("Mapa generado:");
        System.out.println(mapaPersonas);
    }

}
