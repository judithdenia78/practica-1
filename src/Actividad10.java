/**
 * Programa donde el usuario de indique que operación quiere realizar
 * @author Judith Bartolome
 * @version 1.0
 */

import java.util.Scanner;

public class Actividad10 {
    public static void main(String[] args){

        //Creamos una variable resultado para luego darle un valor con las operaciones.
        int resultado = 0;

        //Creamos un Scanner y mostramos por pantalla las opciones que queremos que el usuario elija.
        Scanner sca = new Scanner(System.in);
        System.out.println("Dime que operación quieres realizar:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. Division");
        //Creamos un entero para que el usuario elija una de las opciones.
        int opcionUsuario = sca.nextInt();

        //Creamos un nuevo Scanner para que el usuario elija los dos números.
        Scanner sca2 = new Scanner(System.in);
        System.out.println("Indica el primer número:");
        int a = sca.nextInt();

        System.out.println("Indica el segundo número:");
        int b = sca.nextInt();

        //Creamos un if que explique que si la variable que ha elegido el usuario es una de las opciones.
        //Si es 1, que haga una resta.
        if (opcionUsuario == 1) {
            //Como anteriormente hemos creado la variable resultado, toda operacion que elija el usuario sera hha ya que la variable resultado es 0.
            resultado += a + b;
        }
       //Si no es suma (1) que sea lo que elija el usuario depende de la variable.
        else if (opcionUsuario == 2) {
            resultado += a - b;
        } else if (opcionUsuario == 3) {
            resultado += a * b;
        }
        else if (opcionUsuario == 4) {
            resultado += a/b;
        }

        //Mostramos por pantalla el resultado de la variable resultado, es decir, las operaciones.
        System.out.println("El resultado de la operación es: " + resultado);

        }

    }
