package proyecto_arrays;


/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [PROYECTO ARRAYS]
 * EJERCICIO: [07]
 * FECHA:     16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea una matriz cuadrada de​​ 5 x 5 ​​enteros donde cada celda​​ [i]​[j]​ ​almacene​​
 * (i + 1)​ * (j + 1)​. Imprímela alineada con​​ printf​​(​%4d​), calcula la suma de la
 * diagonal principal​ ​(​i == j​) y la de la diagonal secundaria (​i + j == n - 1).​
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer07 {

    public static void main(String[] args) {

        final int FILAS = 5;
        final int COLUMNAS = 5;
        int[][] enteros = new int [FILAS][COLUMNAS];
        int diagonalPrinc, diagonalSec;

        diagonalPrinc = 0;
        diagonalSec = 0;

        for (int i = 0; i < enteros.length; i++) {
            for (int j = 0; j < enteros[i].length; j++) {
                enteros[i][j] = (i + 1) * (j + 1);
                if (i == j) {
                    diagonalPrinc += enteros[i][j];
                }
                if (i + j == FILAS - 1) {
                    diagonalSec += enteros[i][j];
                }
            }
        }

        for (int i = 0; i < enteros.length; i++) {
            for (int j = 0; j < enteros[i].length; j++) {
                System.out.printf("%4d", enteros[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        System.out.println("Suma diagonal principal: " + diagonalPrinc);
        System.out.println("Suma diagonal secundaria: " + diagonalSec);

    } // main

} // class