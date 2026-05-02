package tp2_colecciones.ejercicio_1;

public class Arreglo {

    public static void main(String[] args) {

        int[] numeros = new int[5];

        numeros[0] = 2;
        numeros[1] = 4;
        numeros[2] = 6;
        numeros[3] = 8;
        numeros[4] = 10;

        System.out.println("Valor original del tercer elemento: " + numeros[2]);

        numeros[2] = 200;

        System.out.println("Valor actualizado del tercer elemento: " + numeros[2]);

        int ultimoIndice = numeros.length - 1;
        int ultimoElemento = numeros[ultimoIndice];

        System.out.println("El último elemento (índice " + ultimoIndice + ") es: " + ultimoElemento);
    }

}
