package fernando2;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO2]
 * EJERCICIO: [04]
 * FECHA: 25/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Escribe un programa en Java que solicite al usuario el número de filas (ancho
 * de un triángulo equilátero y rectángulo). y el carácter con el que desea dibujarla.
 * (ejemplo de 5 filas )
 *      *
 *      **
 *      ***
 *      ****
 *      *****
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int altura;
        String simbolo;

        System.out.println("Introduce la altura del triángulo: ");
        altura = sc.nextInt();

        System.out.println("¿Qué símbolo quieres utilizar?");
        simbolo = sc.next();

        for (int i = 1; i <= altura; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(simbolo + " ");
            }
            System.out.println();
        }

        System.out.println();

        for (int i = 1; i <= altura; i++) {

            // Imprimir espacios iniciales
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }

            // Imprimir símbolos
            for (int j = 1; j <= i; j++) {
                System.out.print(simbolo + " ");
            }

            // Cambiar de línea
            System.out.println();
        }

        System.out.println();

        for (int i = 1; i <= altura; i++) {

            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i || i == altura) {
                    System.out.print(simbolo + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        System.out.println();

        for (int i = 1; i <= altura; i++) {

            // Espacios de alineación
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }

            // Símbolos y espacios interiores
            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i || i == altura) {
                    System.out.print(simbolo + " ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

    } // main

} // class
