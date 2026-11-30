package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [39b]
 * FECHA: 28/11/2026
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
public class Ejer39b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, cifra, contadorPos, contadorNeg, aux;

        contadorPos = 0;
        contadorNeg = 0;

        System.out.println("Introduce un número: ");
        numero = sc.nextInt();
        aux = Math.abs(numero);

        do {
            cifra = aux % 10;

            aux /= 10;

            if (cifra == 3 || cifra == 7 || cifra == 8 || cifra == 9) {
                contadorPos++;
            } else {
                contadorNeg++;
            }

        } while (aux > 0);

        if (contadorPos > contadorNeg) {
            System.out.println("Número de la suerte.");
        } else if (contadorNeg > contadorPos) {
            System.out.println("No es un número de la suerte.");
        } else {
            System.out.println("Número neutro.");
        }

    } // main

} // class
