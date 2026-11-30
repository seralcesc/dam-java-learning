package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [11]
 * FECHA:      [14/11/2026]
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número entre 0 y 9999 y decir cuántas cifras tiene.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int longitud, numero;
        String numeroString;

        System.out.println("Introduce un número (0 - 9999): ");
        numero = sc.nextInt();

        if (numero < 0 || numero > 9999) {
            System.out.println("El número introducido es erróneo.");
        } else {
            numeroString = String.valueOf(numero);
            longitud = numeroString.length();
            System.out.printf("El número %d tiene %d cifras.", numero, longitud);
        }
    } // main
} // class