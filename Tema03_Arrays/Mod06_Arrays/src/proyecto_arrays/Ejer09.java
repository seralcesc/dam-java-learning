package proyecto_arrays;

import java.util.Scanner;


/**
 * ================================================
 *              PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [PROYECTO ARRAYS]
 * EJERCICIO:  [09]
 * FECHA:      20/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un array String[] asignaturas = {"Programación", "Bases de Datos",
 * "Entornos", "Lenguajes"} y una matriz double[][] notas = new double[3]
 * [asignaturas.length] para 3 alumnos. Pide las notas (validando entre 0.0 y 10.0),
 * muestra una tabla con el nombre de cada asignatura en cabecera y calcula la nota
 * media de cada alumno (con 2 decimales) y cuántos suspensos (< 5.0) acumula cada uno.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer09 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] asignaturas = {"Programación","Bases de Datos","Entornos","Lenguajes"};
        double[][] notas = new double[3][asignaturas.length];
        double media;
        int contadorSuspensos;


        // rellenar la matriz con las notas
        System.out.println("Notas de los alumnos:");
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                do {
                    System.out.printf("Nota de %s del alumno %d: ", asignaturas[j], i + 1);
                    notas[i][j] = sc.nextDouble();
                    if ((notas[i][j] < 0 || notas[i][j] > 10)) {
                        System.out.println(
                                "Nota incorrecta: debe estar comprendida entre 0 y 10.");
                    }
                } while (notas[i][j] < 0 || notas[i][j] > 10);
            }
        }

        System.out.println();

        // tabla de notas
        System.out.println("NOTAS:");
        for (int i = 0; i < asignaturas.length; i++) {
            System.out.printf("%15s", asignaturas[i]);
        }
        System.out.println();
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.printf("%15.2f", notas[i][j]);
            }
            System.out.println();
        }
        System.out.println();

        // nota media, suspensos de cada alumno
        System.out.println("ESTADÍSTICAS: ");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Alumno %d.%n", i+1);
            contadorSuspensos = 0;
            media = 0;
            for (int j = 0; j < notas[i].length; j++) {
                if (notas[i][j] < 5) {
                    contadorSuspensos ++;
                }
                media += notas[i][j];
            }
            media /= notas[i].length;
            System.out.println("Suspensos: " + contadorSuspensos);
            System.out.printf("Nota media: %.2f", media);
            System.out.println();
        }

    } // main

} // class
