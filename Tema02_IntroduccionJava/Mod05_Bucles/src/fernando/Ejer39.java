package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [39]
 * FECHA:      28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Según cierta cultura oriental, los números de la suerte son el 3, el 7, el 8 y el 9.
 * Los números de la mala suerte son el resto: el 0, el 1, el 2, el 4, el 5 y el 6.
 * Un número es afortunado si contiene más números de la suerte que de la mala suerte.
 * Realiza un programa que diga si un número introducido por el usuario es afortunado o no.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer39 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, contadorPos, contadorNeg;
        String buena, numeroString;

        buena = "3789";
        contadorNeg = 0;
        contadorPos = 0;

        System.out.println("Introduce un número: ");
        numero = sc.nextInt();
        numeroString = String.valueOf(Math.abs(numero));

        for (int i = 0; i < numeroString.length(); i++) {
            if (buena.indexOf(numeroString.charAt(i)) != -1) {
                contadorPos += 1;
            } else {
                contadorNeg += 1;
            }
        }

        if (contadorPos > contadorNeg ) {
            System.out.println("Número de la suerte.");
        } else if (contadorNeg > contadorPos) {
            System.out.println("No es un número de la suerte.");
        } else {
            System.out.println("Número neutro.");
        }
    } // main

} // class