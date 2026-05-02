package tp5_multitarea.ejercicio_1;

public class TareaHilo extends Thread {

    @Override
    public void run() {
   
        String nombreHilo = Thread.currentThread().getName();
        
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hilo [" + nombreHilo + "] imprimiendo: " + i);
        }
    }

    public static void main(String[] args) {
       
        TareaHilo hilo1 = new TareaHilo();
        TareaHilo hilo2 = new TareaHilo();
        TareaHilo hilo3 = new TareaHilo();

     
        hilo1.start();
        hilo2.start();
        hilo3.start();
        
    }
}