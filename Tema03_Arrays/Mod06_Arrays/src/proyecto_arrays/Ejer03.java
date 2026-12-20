package proyecto_arrays;

import java.util.Scanner;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [PROYECTO ARRAYS]
 * EJERCICIO:  [03]
 * FECHA:      16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pide 5 nombres completos (por ejemplo, "Ana María López") y guárdalos en un
 * String[]. Para cada uno, muestra su nombre completo y sus iniciales en
 * mayúsculas (por ejemplo, A.M.L.), cuidando posibles espacios dobles o al
 * principio/final.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int TOTAL_NOMBRES = 5;
        String [] nombres = new String [TOTAL_NOMBRES];
        String nombre;
        char letra;

        nombre = "";

        System.out.println("Introduce los nomnbres:");

        for (int i = 0; i < TOTAL_NOMBRES; i++) {
            System.out.print("Nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine().trim();
        }

        for (int i = 0; i < nombres.length; i++) {
            nombre = nombres[i];
            System.out.printf("Nombre Completo: %s%n", nombre.trim().toUpperCase());
            System.out.print("Iniciales: ");
            for (int j = 0; j < nombre.length(); j++) {
                letra = nombre.charAt(j);
                if (letra != ' ' && (j == 0 || nombre.charAt(j-1) == ' ')) {
                    System.out.print(Character.toUpperCase(letra) + ".");
                }
            }
            System.out.println();
        }

    } // main

} // class