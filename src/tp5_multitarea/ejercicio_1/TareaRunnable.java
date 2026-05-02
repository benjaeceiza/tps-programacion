package tp5_multitarea.ejercicio_1;

public class TareaRunnable implements Runnable {

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Tarea en [" + nombreHilo + "] - Paso: " + i);
            
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println("El hilo fue interrumpido");
            }
        }
        System.out.println(">>> " + nombreHilo + " ha finalizado.");
    }

    public static void main(String[] args) {
     
        TareaRunnable tarea = new TareaRunnable();

    
        Thread hilo1 = new Thread(tarea, "Hilo-A");
        Thread hilo2 = new Thread(tarea, "Hilo-B");
        Thread hilo3 = new Thread(tarea, "Hilo-C");

        // Iniciamos los hilos
        System.out.println("Iniciando hilos simultáneos...");
        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}