package proyecto_arrays;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [PROYECTO ARRAYS]
 * EJERCICIO: [08]
 * FECHA:     20/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pide por teclado las dimensiones F y C (validando F >= 1 y C >= 1), crea una
 * matriz double[F][C] y rellénala con valores reales. Muestra la matriz formateada
 * a 2 decimales e indica el valor máximo, el mínimo y en qué fila y columna se
 * encuentran.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int f, c, fMin, fMax, cMin, cMax;
        double valorMax, valorMin;

        valorMax = 0;
        valorMin = 0;
        fMin = 0;
        fMax = 0;
        cMin = 0;
        cMax = 0;

        System.out.println("TAMAÑO DE LA MATRIZ:");
        do {
            System.out.print("Introduce el valor de F: ");
            f = sc.nextInt();
            if (f < 1) {
                System.out.println("El número de filas debe ser mayor de 0.");
            }
        } while (f < 1);

        do {
            System.out.print("Introduce el valor de C: ");
            c = sc.nextInt();
            if (c < 1) {
                System.out.println("El número de columnas debe ser mayor de 0.");
            }
        } while (c < 1);

        double[][] valores = new double[f][c];

        System.out.println("INTRODUCE DATOS EN LA MATRIZ:");

        for (int i = 0; i < valores.length; i++) {
            for (int j = 0; j < valores[i].length; j++) {
                System.out.printf("Matriz -Valores-[%d][%d]: ", i, j);
                valores[i][j] = sc.nextDouble();
                if (i == 0 && j == 0) {
                    valorMax = valores[i][j];
                    valorMin = valores[i][j];
                }
                if (valores[i][j] < valorMin) {
                    valorMin = valores[i][j];
                    fMin = i;
                    cMin = j;
                }
                if (valores[i][j] > valorMax) {
                    valorMax = valores[i][j];
                    fMax = i;
                    cMax = j;
                }
            }
        }

        for (int i = 0; i < valores.length; i++) {
            for (int j = 0; j < valores[i].length; j++) {
                System.out.printf("%6.2f", valores[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        System.out.printf("Valor máximo: %.2f%n", valorMax);
        System.out.printf("Fila: %d | Columna: %d%n", fMax, cMax);

        System.out.printf("Valor mínimo: %.2f%n", valorMin);
        System.out.printf("Fila: %d | Columna: %d%n", fMin, cMin);
    } // main

} // class
