package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [17]
 * FECHA:     18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Leer números hasta que se introduzca un 0. Para cada uno indicar si
 * es par o impar.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;

        do {
            System.out.println("Introduce un número (0. Salir):");
            numero = sc.nextInt();

            if (numero != 0) {
                if (numero % 2 == 0) {
                    System.out.println("Par");
                } else {
                    System.out.println("Impar");
                }
            }

        } while (numero != 0);

        System.out.println("Fin del programa.");

    } // main

} // class
