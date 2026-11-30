package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [X]
 * RELACIÓN: [X]
 * EJERCICIO: [XX]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Escribe un programa que muestre los n primeros términos de la serie de Fibonacci.
 * El primer término de la serie de Fibonacci es 0, el segundo es 1 y el resto se calcula
 * sumando los dos anteriores, por lo que tendríamos que los términos son
 * 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144… El número n se debe introducir por teclado.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer38 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        long anterior, actual, resultado;

        System.out.println("::: Serie Fibonacci :::");
        System.out.println("¿Hasta que índice quieres llegar?");
        n = sc.nextInt();

        resultado = 0;
        anterior = 0;
        actual = 1;

        for (int i = 0; i < n; i++) {

            if (i == 0) {
                resultado = 0;
            } else if (i == 1) {
                resultado = 1;
            } else {
                resultado = anterior + actual;

                anterior = actual;
                actual = resultado;
            }
            System.out.print(resultado + " ");
        }
    } // main

} // class
