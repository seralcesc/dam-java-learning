package proyecto_arrays;

import java.util.Scanner;
import java.util.Arrays;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [PROYECTO ARRAYS]
 * EJERCICIO:  [02]
 * FECHA:      15/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Declara un array con 8 palabras o nombres introducidos por teclado. Muestra cada
 * elemento recortando espacios sobrantes (trim()) y en mayúsculas (toUpperCase()),
 * e indica cuántas cadenas tienen una longitud mayor que 5 caracteres.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */


public class Ejer02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int CANTIDAD = 8;
        final int CORTE = 5;
        String [] palabras = new String[CANTIDAD];

        int letras, contador;
        String texto;
        contador = 0;

        System.out.println("Introduce " + CANTIDAD + " palabra/s:");
        // rellena el array
        for (int i = 0; i < palabras.length; i++) {
            System.out.print("Palabra " + (i+1) + ": ");
            palabras[i] = sc.nextLine().trim().toUpperCase();
        }

        System.out.println(Arrays.toString(palabras));

        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].length() > CORTE) {
                contador++;
            }
        }

        System.out.printf("Total de palabras que tienen más de %d carácteres: %d%n", CORTE, contador);

    } // main

} // class