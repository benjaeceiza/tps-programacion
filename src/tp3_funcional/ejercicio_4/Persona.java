package tp3_funcional.ejercicio_4;

public class Persona {

    private String nombre;
    private int dni;

    public Persona( int dni,String nombre) {

        this.nombre = nombre;
        this.dni = dni;
    }


    public String getNombre() {
        return nombre;
    }
   
    public int getDni() {
        return dni;
    }


}
