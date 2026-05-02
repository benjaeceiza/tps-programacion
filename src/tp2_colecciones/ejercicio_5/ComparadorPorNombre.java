package tp2_colecciones.ejercicio_5;

import java.util.Comparator;

public class ComparadorPorNombre implements Comparator<Empleado> {

    @Override
    public int compare(Empleado e1, Empleado e2) {
        
        return e1.getNombre().compareToIgnoreCase(e2.getNombre());
    }
}