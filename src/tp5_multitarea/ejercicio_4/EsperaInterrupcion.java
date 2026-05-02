package tp5_multitarea.ejercicio_4;

public class EsperaInterrupcion {

    public static void main(String[] args) {
        
        // Hilo que simula una tarea larga (5 segundos)
        Thread hiloLargo = new Thread(() -> {
            try {
                System.out.println("[Hilo Secundario] Arrancando tarea pesada...");
                for (int i = 1; i <= 5; i++) {
                    System.out.println("[Hilo Secundario] Trabajando... segundo " + i);
                    Thread.sleep(1000); // Se bloquea por 1 segundo
                }
                System.out.println("[Hilo Secundario] Tarea finalizada");
            } catch (InterruptedException e) {
                // El interrupt() hace que el sleep() explote y caiga acá
                System.err.println("[Hilo Secundario] Hilo interrumpido");
            }
        });

        hiloLargo.start();

        // --- ESCENARIO A: Usando join() ---
        /*
        try {
            System.out.println("[Main] Esperando a que el hilo termine con join()...");
            hiloLargo.join(); 
            System.out.println("[Main] El hilo terminó, sigue el main");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        */

        // --- ESCENARIO B: Usando interrupt() --
        
        try {
            Thread.sleep(2500); 
            System.out.println("Interrumpiendo desde main");
            hiloLargo.interrupt(); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
    }
}