package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [13b]
 * FECHA: 18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número entre 0 y 9.999 y escribirlo en pantalla al revés
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer13b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, auxiliar, cifra;

        System.out.println("Introduce un número entre 0 y 9999: ");
        numero = sc.nextInt();

        if (numero < 0 || numero > 9999) {
            System.out.println("Número fuera de rango.");
        } else {

            auxiliar = numero;

            do {
                cifra = auxiliar % 10;
                System.out.print(cifra);
                auxiliar /= 10;

            } while (auxiliar != 0);

        }
        System.out.println();
    } // main
} // class
