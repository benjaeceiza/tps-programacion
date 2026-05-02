package tp5_multitarea.ejercicio_2;

class Contador {
    int cuenta = 0;

    public synchronized void incrementar() {
        cuenta++; 
    }

    public int getCuenta() {
        return cuenta;
    }
}

public class SimulacionCarrera {
    public static void main(String[] args) throws InterruptedException {
        Contador miContador = new Contador();

        // Definimos la tarea que van a hacer los hilos
        Runnable tarea = () -> {
            for (int i = 0; i < 1000000; i++) {
                miContador.incrementar();
            }
        };

        // Creamos dos hilos que comparten el mismo objeto contador
        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();

        // Esperamos a que ambos para ver el resultado final
        hilo1.join();
        hilo2.join();

        System.out.println("Resultado esperado: 2000000");
        System.out.println("Resultado real:     " + miContador.getCuenta());
        
        if (miContador.getCuenta() < 2000000) {
            System.out.println("Hubo desincronizacion");
        }
    }
}