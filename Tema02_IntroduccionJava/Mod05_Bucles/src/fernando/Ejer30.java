package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [30]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir 10 números, y mostrar al final si se ha introducido alguno negativo
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer30 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int TOTAL_NUMEROS = 10;
        int numero;
        boolean negativo;

        negativo = false;

        System.out.println("Introduce diez números: ");
        for (int i = 1; i <= TOTAL_NUMEROS; i++) {
            System.out.println(String.format("· Número %d de %d: ", i, TOTAL_NUMEROS));
            numero = sc.nextInt();

            if (numero < 0) {
                negativo = true;
            }
        }

        if (negativo == true) {
            System.out.println("Has introducido algún número negativo");
        } else {
            System.out.println("No se han introducido números negativos.");
        }
    } // main

} // class