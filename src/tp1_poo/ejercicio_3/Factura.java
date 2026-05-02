package tp1_poo.ejercicio_3;

public class Factura extends Documento {
    
       
    @Override
    public void procesar(){
       System.out.println("La clase Factura sobreescribe el metodo procesar");
    }

    //@Override
    /* 
      Si ponemos Override y sobrecargamos al metodo heredado, java nos da error
      - Solo podemos sobrecargar los metodos propios de la clase
    */
    public void procesar(boolean esUrgente){
         
    }

}
