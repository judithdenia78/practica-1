/**
 * Clase que calcula el área de un rectángulo.
 * @author Judith Bartolomé
 * @version 1.0
 */

public class Actividad8 {

    /**
     * Método que sumando todos los lados nos de el área de un rectángulo
     * @param args
     */
    public static void main(String[] args){

        //Introducimos los datos del rectángulo.
        int alto = 4;
        int ancho = 6;

        //Hacemos la suma de todos los lados.
        int suma = alto + alto + ancho + ancho;

        // Imprimimos por pantalla el resultado.

        System.out.println("El área de un rectángulo es: " + suma);


    }
}
