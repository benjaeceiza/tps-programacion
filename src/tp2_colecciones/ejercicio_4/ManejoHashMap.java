package tp2_colecciones.ejercicio_4;

import java.util.HashMap;

public class ManejoHashMap {

    public static void main(String[] args) {
        
        HashMap<Integer, String> usuarios = new HashMap<>();

        // Insertamos elementos a la coleccion con su id 
        usuarios.put(1, "Benjamin");
        usuarios.put(2, "Leandro");
        usuarios.put(3, "Marta");

        // Mostramos coleccion inicial
        System.out.println("Coleccion inicial: "+usuarios);

        //Recuperamos un elemento usando el id
        String usuarioEncontrado = usuarios.get(2);

        System.out.println("Usuario encontrado: "+ usuarioEncontrado);
         
        // Reemplazamos un elemento
        usuarios.replace(3, "Agustin");
        
        // Removemos un elemento por su id
        usuarios.remove(1);
         
        // Mostramos coleccion actualizada
        System.out.println("Coleccion Actualizada: "+ usuarios);

    }
    
}
