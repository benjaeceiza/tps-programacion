package tp3_funcional.ejercicio_3;

import java.util.ArrayList;
import java.util.List;

public class AplanamientoFlatMap {

    public static void main(String[] args) {
         
   
        List<List<String>> listaDeListas = new ArrayList<>();
        listaDeListas.add(List.of("Juan", "Maria", "Ana"));      
        listaDeListas.add(List.of("Benjamin", "Luz"));           
        listaDeListas.add(List.of("Leandro", "Marta", "Sol"));   


        // Encadenamos el Stream 
        long cantidadNombresLargos = listaDeListas.stream()
            .flatMap(l -> l.stream()) 
            .filter(nombre -> nombre.length() > 4) 
            .count(); 

        // Resultado
        System.out.println("Nombres con más de 4 caracteres: " + cantidadNombresLargos);
    }
}