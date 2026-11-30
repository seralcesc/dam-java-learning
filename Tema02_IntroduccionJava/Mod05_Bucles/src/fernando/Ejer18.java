package fernando;

import java.util.Scanner;




/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [18]
 * FECHA:     18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir números hasta que se teclee uno negativo, y mostrar cuántos
 * números se han introducido.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int contador, numero;

        contador = 0;

        do {
            System.out.println("Introduce un número (Negativo para salir): ");
            numero = sc.nextInt();

            if (numero >= 0) {
                contador ++;
            }
        } while (numero >= 0);

        System.out.println("Has introducido " + contador + " números.");

    } // main

} // class