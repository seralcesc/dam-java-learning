package proyecto_arrays;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [SIMULACRO]
 * EJERCICIO: [06]
 * FECHA:     16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Declara una matriz de​​ 2 ​​filas (fila​​ 0​: Rota; fila​​ 1​: Xerez) y​​ 7 ​​columnas
 * (días de la
 * semana)​ ​de tipo​​ double​, de manera que registremos las temperaturas de las dos
 * ciudades en cada​ ​día de la semana. Pide los datos por teclado, muestra la tabla
 * formateada a​​ 1​ ​decimal y​ ​calcula la media semanal de cada estación y qué día
 * hubo
 * mayor diferencia absoluta entre​ ​ambas.​
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int FILAS = 2;
        final int COLUMNAS = 7;
        double[][] temperaturas = new double[FILAS][COLUMNAS];
        double mediaRota, mediaJerez, diferencia, diferenciaMaxima;
        int dia;

        mediaJerez = 0;
        mediaRota = 0;
        dia = -1;
        diferenciaMaxima = -1;

        for (int i = 0; i < temperaturas.length; i++) {
            if (i == 0) {
                System.out.println("Registro de temperaturas de Rota:");
            } else {
                System.out.println("Registro de temperaturas de Jerez:");
            }
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.print("Día " + (j + 1) + ": ");
                temperaturas[i][j] = sc.nextDouble();
                if (i == 0) {
                    mediaRota += temperaturas[i][j];
                } else {
                    mediaJerez += temperaturas[i][j];
                }
            }
        }

        mediaJerez /= COLUMNAS;
        mediaRota /= COLUMNAS;

        System.out.println();

        for (int j = 0; j < COLUMNAS; j++) {
            diferencia = Math.abs(temperaturas[0][j] - temperaturas[1][j]);

            if (diferencia > diferenciaMaxima) {
                diferenciaMaxima = diferencia;
                dia = j;
            }
        }

        for (int i = 0; i < temperaturas.length; i++) {
            if (i == 0) {
                System.out.println("Rota:");
            } else {
                System.out.println("Jerez:");
            }
            for (int j = 0; j < temperaturas[i].length; j++) {
                System.out.printf("%6.1f", temperaturas[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        System.out.printf("Temperatura media de Rota: %.1fºC", mediaRota);
        System.out.printf("Temperatura media de Jerez: %.1fºC", mediaJerez);
        System.out.printf(
                "La mayor diferencia fue de %.1f ºC, el día %d.%n",
                diferenciaMaxima, dia + 1
        );

    } // main

} // class
