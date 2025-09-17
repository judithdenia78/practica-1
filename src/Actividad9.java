/**
 * Programa que comprueba si el número elegido esta entre 1 y 100
 * @author Judith Bartolomé
 * @version 1.0
 */

import java.util.Scanner;

public class Actividad9 {
    public static void main(String[] args){

        //Creamos un scanner para que el usuario nos de un valor
        Scanner sca = new Scanner(System.in);

        //Mostramos por pantalla un mensaje para que elija un número
        System.out.println("Elije un número: ");
        int numero = sca.nextInt();

        //Creamos un if donde cuando el usuario indique un numero, el programa lea que si esta entre la lista o no.
        if (numero <=100 && numero >=1) {

            System.out.println("El " + numero + " está entre el 1 y el 100");

        }
        else {
            System.out.println("El " + numero + " no está entre el 1 y el 100" );
        }


    }
}
