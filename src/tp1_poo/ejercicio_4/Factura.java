package tp1_poo.ejercicio_4;

// Le sacamos el "abstract" a la clase para que sea instanciable
public class Factura extends Documento implements Exportable, Auditable {
    
    @Override
    public void procesar(){
        System.out.println("La clase Factura sobreescribe el metodo procesar");
    }

    /* 
      Sobrecarga del método propio de la clase (sin @Override)
    */
    public void procesar(boolean esUrgente){
        System.out.println("Procesando factura urgente: " + esUrgente);
    }

    @Override
    public void exportar() {
        System.out.println("La clase Factura implementa el metodo de la interfaz Exportable");
    }
      
    @Override
    public void registrarAuditoria() {
        System.out.println("La clase Factura implementa el metodo de la interfaz Auditable");
    }
}