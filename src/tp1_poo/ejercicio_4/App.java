package tp1_poo.ejercicio_4;

public class App {

   
    public static void enviarAImpresion(Exportable documentoExportable) {
        System.out.println("Iniciando proceso de impresión...");
        
        documentoExportable.exportar();
        
        System.out.println("Impresión finalizada.\n");
    }

    public static void main(String[] args) {
        
        // 1. Creamos nuestra instancia de Factura
        Factura miFactura = new Factura();

        // 2. Le pasamos la factura al método. 
        // ¡Magia del polimorfismo! La Factura entra disfrazada de Exportable.
        System.out.println("--- Enviando Factura ---");
        enviarAImpresion(miFactura);
        
    }
}