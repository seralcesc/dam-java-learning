package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [31]
 * FECHA: 20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir 5 números e indicar si alguno es múltiplo de 3
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer31 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;
        final int TOTAL_NUMEROS = 5;
        boolean multiplo;

        multiplo = false;

        System.out.println("=== ¿ES MÚLTIPLO DE TRES? ===");

        for (int i = 1; i <= TOTAL_NUMEROS; i++) {

            System.out.println("Introduce un número: ");
            numero = sc.nextInt();

            if (numero % 3 == 0) {
                multiplo = true;
            }
        }

        if (multiplo) {
            System.out.println("Has introducido un múltiplo de 3.");
        } else {
            System.out.println("No has introducido ningún múltiplo de 3.");
        }

    } // main

} // class
