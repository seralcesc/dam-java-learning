package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [20]
 * FECHA:      18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir números hasta que se introduzca uno negativo, y calcular la
 * media.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, total, contador;
        double media;

        total = 0;
        contador = 0;

        do {
            System.out.println("Introduce un número (< 0 para salir):");
            numero = sc.nextInt();

            if (numero >= 0) {
                contador ++;
                total += numero;
            }

        } while (numero >= 0);

        media = (double) total / contador;

        if (contador < 1) {
            System.out.println("No se han introducido números.");
       } else {
            System.out.println(String.format("Media: %.2f", media));
        }



    } // main

} // class