package tp4_excepciones.ejercicio_4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWhithResources {
    
    public static void main(String[] args) {

        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            
            String linea;

            // Leemos línea por línea hasta que el archivo se termine 
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            // Este bloque captura errores como el archivo no existe o no hay permisos
            System.err.println("Error: No se pudo procesar el archivo. Detalle: " + e.getMessage());
        }
        
        // Aca el archivo ya estaria cerrado
    }
}
