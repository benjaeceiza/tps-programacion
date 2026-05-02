package tp2_colecciones.ejercicio_2;

import java.util.LinkedList;
import java.util.List;

public class Listas {

    public static void main(String[] args) {

        // Instanciamos lista inmutable
        List<String> listaInmutable = List.of("Manzana", "Banana", "Pera");

        // Si hacemos esto nos tira un UnsupportedOperationException
        // listaInmutable.add(0, "Frutilla");
      
        //Creamos una lista mutable
        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);

        //Insertamos un elemento
        listaMutable.add(1,"Frutilla");

        //Insertamos un elemento
        listaMutable.add(3,"Uva");

        System.out.println("Lista final: "+listaMutable);
    }

}
