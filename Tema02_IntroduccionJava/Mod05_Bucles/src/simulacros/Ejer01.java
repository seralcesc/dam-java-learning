package simulacros;

import java.util.Scanner;

/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [01]
 * FECHA:      28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Diseña un programa que solicite un número entero positivo y determine si es un número especial.
 * Un número será especial cuando cumpla simultáneamente estas condiciones:
 * - Es múltiplo de 3.
 * - La suma de sus cifras es par.
 * - Contiene al menos una cifra 7.
 * No puedes convertir el número a String. Debes analizar sus cifras utilizando operaciones matemáticas.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, aux, cifra, suma;
        boolean condicion1, condicion2, condicion3;

        // inicializan variables para la correcta ejecución del código
        condicion1 = false;
        condicion2 = false;
        condicion3 = false;
        suma = 0;

        System.out.println("Introduce un número positivo: ");
        numero = sc.nextInt();

        if (numero <= 0) {
            System.out.println("El número debe ser positivo.");
        } else {
            aux = numero;

            // evaluamos condicion1: que sea múltiplo de 3
            if (aux % 3 == 0) {
                condicion1 = true;
            }
            System.out.println("Condición 1: " + condicion1);

            // evaluamos condicion2: la suma de sus cifras sea par
            do {
                cifra = aux % 10;
                suma += cifra;
                aux /= 10;
            } while (aux > 0);
            if (suma % 2 == 0) {
                condicion2 = true;
            }
            System.out.println("Condición 2: " + condicion2);

            //evaluamos condicion3: contiene al menos un 7
            aux = numero;
            do {
                cifra = aux % 10;
                if (cifra == 7) {
                    condicion3 = true;
                }
                aux /= 10;
            } while (aux > 0 && condicion3 == false);
            System.out.println("Condición 3: " + condicion3);

            if (condicion1 && condicion2 && condicion3) {
                System.out.println(String.format("El número %d ES especial.", numero));
            } else {
                System.out.println(String.format("El número %d NO es especial.", numero));
            }
        }

    } // main

} // class