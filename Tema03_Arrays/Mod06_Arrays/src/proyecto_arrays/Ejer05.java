package proyecto_arrays;

import java.util.Scanner;



/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [SIMULACRO]
 * EJERCICIO: [05]
 * FECHA:     16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea una matriz de​​ 4 ​​filas por​​ 5 ​​columnas de enteros (​​int[]​[]​​) para representar la​
 * ​ocupación de un aula (0 ​​= libre, ​​1 ​​= ocupado). Rellénala por teclado (validando que solo sea​ ​​0
 * ó 1​)​, muéstrala en forma de cuadrícula alineada y calcula cuántas plazas libres hay en​ ​total
 * y cuántas en cada fila.​
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int FILAS = 4;
        final int COLUMNAS = 5;
        int [][] aula = new int[FILAS][COLUMNAS];

        for (int i = 0; i < aula.length; i++) {
            for (int j = 0; j < aula[i].length; j++) {
                do {
                    System.out.print("Introduce el valor para [" + i + "][" + j + "]: ");
                    System.out.println("Debe ser 0 ó 1.");
                    aula[i][j] = sc.nextInt();
                    if (aula[i][j] < 0 || aula[i][j] > 1){
                        System.out.println("Valor introducido incorrecto.");
                    }
                } while (aula[i][j] < 0 || aula[i][j] > 1);
            }
        }

        for (int i = 0; i < aula.length; i++) {
            for (int j = 0; j < aula[i].length; j++) {
                System.out.printf("%5d", aula[i][j]);
            }
            System.out.println();
        }


    } // main

} // class