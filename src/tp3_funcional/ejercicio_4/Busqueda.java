package tp3_funcional.ejercicio_4;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Busqueda {

    public static void main(String[] args) {

        List<Integer> numeros = new ArrayList<>(List.of(1, 1, 3, 4, 5, 6, 7, 8, 9));

        Optional<Integer> encontrado = numeros.stream().filter(n -> n % 2 == 0)
                .findFirst();

          if(encontrado.isPresent()){
            System.out.println("El numero encontrado es: "+ encontrado.get());
          }else{
            System.out.println("El numero no fue encontrado");
          }

    }
}
