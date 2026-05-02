package tp2_colecciones.ejercicio_2;

import java.util.ArrayList;


public class Arraylist {
    public static void main(String[] args) {

        ArrayList<String> lista = new ArrayList<>();

         lista.add("Frutas");
         lista.add("Verduras");
         lista.add("Carne");

         System.out.println("Array inicial: "+ lista);

         lista.set(1, "Bolsas");

         String primerValor = lista.get(0); 

         System.out.println("Primer valor: "+ primerValor);

         lista.remove(2);

         System.out.println("Lista actualizada:" + lista);
        
    }
}
