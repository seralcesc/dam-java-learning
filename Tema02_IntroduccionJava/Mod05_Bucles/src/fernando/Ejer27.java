package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [27]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pide un número (que debe estar entre 0 y 10) y muestra la tabla de
 * multiplicar de dicho número.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer27 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;

        System.out.println("::: TABLAS DE MULTIPLICAR :::");
        System.out.println("Introduce la tabla que quieres ver (0 - 10): ");
        numero = sc.nextInt();

        while (numero < 0 || numero > 10) {
            System.out.println("Fuera de rango. (0 - 10):");
            numero = sc.nextInt();
        }
        System.out.println();
        System.out.println(String.format("::: TABLA DE MULTIPLICAR DEL %d :::", numero));
        System.out.println("-----------------------------------");

        for (int i = 0; i <= 10; i++) {
            System.out.println(String.format("%d x %d = " + numero * i, numero, i));

        }
    } // main

} // class