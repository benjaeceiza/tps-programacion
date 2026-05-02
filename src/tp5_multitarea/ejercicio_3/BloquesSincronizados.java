package tp5_multitarea.ejercicio_3;

class Contador {
    private int cuenta = 0;

    public void incrementar() {
    
        synchronized (this) {
        
            cuenta++;
        }
        
    }

    public int getCuenta() {
        return cuenta;
    }
}

public class BloquesSincronizados {
    public static void main(String[] args) throws InterruptedException {
        Contador miContador = new Contador();

        Runnable tarea = () -> {
            for (int i = 0; i < 10000; i++) {
                miContador.incrementar();
            }
        };

        Thread h1 = new Thread(tarea);
        Thread h2 = new Thread(tarea);

        h1.start();
        h2.start();

        h1.join();
        h2.join();

        System.out.println("Resultado con bloque sincronizado: " + miContador.getCuenta());
    }
}