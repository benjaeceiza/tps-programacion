package tp2_colecciones.ejercicio_4;

import java.util.TreeMap;

public class OrdenamientoTreeMap {

    public static void main(String[] args) {
    TreeMap<Integer, String> usuarios = new TreeMap<>();

        // Insertamos elementos a la coleccion con su id 
        usuarios.put(40, "Benjamin");
        usuarios.put(10, "Marta");
        usuarios.put(11, "Leandro");
 


        System.out.println("Claves de los elementos:"+ usuarios.keySet());

        // Mostramos coleccion inicial
        System.out.println("Coleccion inicial: "+usuarios);

        //Recuperamos un elemento usando el id
        String usuarioEncontrado = usuarios.get(11);

        System.out.println("Usuario encontrado: "+ usuarioEncontrado);
         
        // Reemplazamos un elemento
        usuarios.replace(10, "Agustin");
        
        // Removemos un elemento por su id
        usuarios.remove(11);
         
        // Mostramos coleccion actualizada
        System.out.println("Coleccion Actualizada: "+ usuarios);

    }

}
