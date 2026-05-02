package tp5_multitarea.ejercicio_4;

public class IdentidadPrioridades {

    public static void main(String[] args) {
        
     
        Runnable tarea = () -> {
       
            System.out.println(">>> Identidad: " + Thread.currentThread().toString());
            
            for (int i = 1; i <= 10; i++) {
                System.out.println(Thread.currentThread().getName() + " procesando paso " + i);
            
                Thread.yield(); 
            }
        };

        // Creamos los hilos
        Thread hiloBajo = new Thread(tarea, "Hilo-Bajo");
        Thread hiloAlto = new Thread(tarea, "Hilo-Alto");

        // Asignamos prioridades (Antes de llamar a start)
        // El rango es de 1 a 10 
        hiloBajo.setPriority(Thread.MIN_PRIORITY); // 1
        hiloAlto.setPriority(Thread.MAX_PRIORITY); // 10

        // Iniciamos la ejecución
        System.out.println("Iniciando hilos con diferentes prioridades...");
        hiloBajo.start();
        hiloAlto.start();
    }
}