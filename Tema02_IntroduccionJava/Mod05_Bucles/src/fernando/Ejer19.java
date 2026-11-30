package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [19]
 * FECHA:      18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir números hasta que se teclee un 0, mostrar la suma de todos los
 * números introducidos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, total;
        total = 0;

        do {
            System.out.println("Introduce un número (0. Salir): ");
            numero = sc.nextInt();
            total += numero;

        } while (numero != 0);

        System.out.println("Total introducido: " + total);

    } // main

} // class