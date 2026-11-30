package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [22]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir 15 números y escribir la suma total.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, total;

        total = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.println("SUMANDO 15 NúMEROS:");
            System.out.printf("Número %d: %n", i);
            numero = sc.nextInt();
            total += numero;
            System.out.println("Total: " + total);
        }

        System.out.println("Fin del programa.");

    } // main

} // class