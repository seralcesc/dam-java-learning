package fernando;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [23]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Diseñar un programa que muestre el producto de los 10 primeros
 * números impares.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer23 {

    public static void main(String[] args) {

        long total;
        int contador;

        total = 1;
        contador = 1;

        for (int i = 1; contador <= 10; i++) {
            if (i % 2 != 0) {
                total *= i;
                contador ++;
            }

        }

        System.out.println("Total: " + total);



    } // main

} // class