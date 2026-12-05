package relacion_a;

import java.util.Arrays;
import java.util.Scanner;


/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [A]
 * EJERCICIO: [17]
 * FECHA:     05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que pida al usuario 20 valores enteros e introduzca los 10
 * primeros en un array y los 10 últimos en otro array. Por último, comparará ambos
 * arrays y le dirá al usuario si son iguales o no.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int LONGITUD = 20;
        int x;
        x = LONGITUD / 2;
        int[] coleccion1 = new int[x];
        int[] coleccion2 = new int[LONGITUD - x];

        System.out.println(String.format("Introduce %d números." , LONGITUD));
        for (int i = 0; i < coleccion1.length; i++) {
            System.out.println(String.format("Número %d:", i+1));
            coleccion1[i] = sc.nextInt();
        }

        for (int i = 0; i < coleccion2.length; i++) {
            System.out.println(String.format("Número %d:", i+11));
             coleccion2[i] = sc.nextInt();
        }

//      CON UN SOLO BUCLE
//        for (int i = 0; i < LONGITUD; i++) {
//
//            System.out.printf("Introduce el número %d: ", i + 1);
//
//            if (i < coleccion1.length) {
//                coleccion1[i] = sc.nextInt();
//            } else {
//                coleccion2[i - coleccion1.length] = sc.nextInt();
//            }
//        }

        System.out.println(Arrays.toString(coleccion1));
        System.out.println(Arrays.toString(coleccion2));
        Arrays.equals(coleccion1, coleccion2);
        if (Arrays.equals(coleccion1, coleccion2)) {
            System.out.println("Son dos arrays iguales.");
        } else {
            System.out.println("No son arrays iguales.");
        }

    } // main

} // class
