package tp3_funcional.ejercicio_1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class InterfaceBase {

    public static void main(String[] args) {

        // Interfaz Predicate
        Predicate<Integer> esPar = (numero) -> numero % 2 == 0;

        int numeroPrueba = 14;

        // lo ejecutamos con el metodo test
        System.out.println("¿El número " + numeroPrueba + " es par?: " + esPar.test(numeroPrueba));

        // Interfaz Function
        Function<String, Integer> longitud = (cadena) -> cadena.length();

        String cadena = "empanada";

        // lo ejecutamos con el metodo apply
        System.out.println("La longitud de la palabra: " + cadena + " Es: " + longitud.apply(cadena));

        // Interfaz Consumer
        Consumer<Integer> imprimir = (numero) -> System.out.println("El numero es: " + numero);

        int numero = 10;
        
        // lo ejecutamos con el metodo accept
        imprimir.accept(numero);


        // Interfaz supplier
        Supplier<Double> generarAleatorio = () -> Math.random();

        // lo ejecutamos con el metodo get
        double numeroAleatorio = generarAleatorio.get();

        System.out.println("El numero aleatorio generado es: "+numeroAleatorio);

    }
}
