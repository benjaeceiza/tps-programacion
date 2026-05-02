package tp2_colecciones.ejercicio_3;

import java.util.HashSet;

public class ColeccionesSets {

    public static void main(String[] args) {

        HashSet<Integer> numeros = new HashSet<>();

        // Insertamos un numero 3 veces
        numeros.add(1);
        numeros.add(1);
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);

        System.out.println("Tamaño de la collecion: " + numeros.size());

        int numeroEliminar = 2;

        if (numeros.contains(numeroEliminar)) {

            numeros.remove(numeroEliminar);
            
            System.out.println("Numero removido");
            System.out.println(numeros);
        } else {
            System.out.println("No se encuentra el numero en la coleccion");
        }

    }
}
