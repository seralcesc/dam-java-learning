package relacion_a;

import java.util.Arrays;
import java.util.Scanner;



/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [19]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Necesitamos crear un programa para mostrar el ranking de puntuaciones de un torneo
 * de ajedrez con 8 jugadores. Se le pedirá al usuario que introduzca las puntuaciones
 * de todos los jugadores (habitualmente valores entre 1000 y 2800, de tipo entero) y
 * luego muestre las puntuaciones en orden descendente (de la más alta a la más baja).
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer19 {

    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         final int PARTICIPANTES = 8;
         int [] tabla = new int [PARTICIPANTES];
         int [] tablaInvertida = new int [PARTICIPANTES];

         System.out.println("Introduce las puntuaciones de los participantes (1000-2800).");
         for (int i = 0; i < tabla.length; i++) {
             do {
                 System.out.print("Puntuación: ");
                 tabla[i] = sc.nextInt();
                 if (tabla[i] < 1000 || tabla[i] > 2800) {
                     System.out.println("Error. Recuerda, la puntuación debe ser mayor o igual de 1000, y menor o igual a 2800.");
                 }
             } while (tabla[i] < 1000 || tabla[i] > 2800);
        }

         Arrays.sort(tabla);
         for (int i = 0; i < tabla.length; i++) {
             tablaInvertida[i] = tabla[(tabla.length - 1) - i];
         }


         System.out.println("::: TABLA DE PUNTUACIÓN::: ");
         for (int i = 0; i < tablaInvertida.length; i++) {
             System.out.println(String.format("Pos. %d - %d puntos.", i+1, tablaInvertida[i]));
        }

    } // main

} // class