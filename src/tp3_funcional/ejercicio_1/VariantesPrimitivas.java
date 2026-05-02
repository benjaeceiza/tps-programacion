package tp3_funcional.ejercicio_1;

import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;

public class VariantesPrimitivas {

    public static void main(String[] args) {

        // Interfaz ToIntFunction
        ToIntFunction<String> longitud = (cadena) -> cadena.length();

        String cadena = "empanada";

        // lo ejecutamos con el metodo applyAsInt
        System.out.println("La longitud de la palabra: " + cadena + " Es: " + longitud.applyAsInt(cadena));


        // Interfaz IntPredicate
        IntPredicate esPar = (numero) -> numero % 2 == 0;

        int numeroPrueba = 13;

        // lo ejecutamos con el metodo test
        System.out.println("¿El número " + numeroPrueba + " es par?: " + esPar.test(numeroPrueba));


    } 
}
