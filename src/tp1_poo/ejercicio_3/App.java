package tp1_poo.ejercicio_3;

public class App {
    public static void main(String[] args) {
        
        Documento doc1 = new Factura();
        Documento doc2 = new Recibo();

       doc1.procesar();
       doc2.procesar();
    }
}
