package fernando;

import java.util.Scanner;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [14b]
 * FECHA:      18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número entre 0 y 9.999 y decir si es capicúa.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer14b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, auxiliar, cifra, invertido;

        System.out.print("Introduce un número entre 0 y 9999: ");
        numero = sc.nextInt();

        if (numero < 0 || numero > 9999) {
            System.out.println("Número fuera de rango.");

        } else {

            auxiliar = numero;
            invertido = 0;

            do {
                cifra = auxiliar % 10;
                invertido = invertido * 10 + cifra;
                auxiliar /= 10;

            } while (auxiliar != 0);

            if (numero == invertido) {
                System.out.printf("El número %d es capicúa.%n", numero);
            } else {
                System.out.printf("El número %d no es capicúa.%n", numero);
            }
        }

    } // main

} // class