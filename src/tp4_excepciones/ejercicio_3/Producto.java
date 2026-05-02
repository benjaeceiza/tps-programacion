package tp4_excepciones.ejercicio_3;

public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (precio <= 0) {

            throw new ProductoInvalidoException("El precio del producto debe ser mayor a cero. Recibido: " + precio);
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    public static void main(String[] args) {
        System.out.println("Intentando crear un producto con precio inválido...");
        
        Producto p1 = new Producto("Coca-cola", -50);

        System.out.println("Este mensaje nunca se imprimira porque el programa fallo arriba.");
    }
}