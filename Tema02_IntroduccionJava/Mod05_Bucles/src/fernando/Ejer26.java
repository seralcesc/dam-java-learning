package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [26
 * FECHA:     20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Dadas las edades y alturas de 5 alumnos, mostrar la edad y la estatura media, la cantidad de
 * alumnos mayores de 18 años, y la cantidad de alumnos que miden más de 1.75.
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer26 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int TOTAL_ALUMNOS = 5;
        final int EDAD_LIMITE = 18;
        final double ALTURA_LIMITE = 1.75;
        int edad, contEdad, contAltura;
        double altura, mediaEdad, mediaAltura;

        contEdad = 0;
        contAltura = 0;
        mediaEdad = 0;
        mediaAltura = 0;

        System.out.println("=== CARGA DE DATOS ===");

        for (int i = 1; i <= TOTAL_ALUMNOS; i++) {
            do {
                System.out.println(String.format("Introduce la edad del "
                        + "alumno %d/%d: ", i, TOTAL_ALUMNOS ));
                edad = sc.nextInt();
            } while (edad < 1);
            mediaEdad += edad;
            if (edad > EDAD_LIMITE) {
                contEdad ++;
            }

            do {
                System.out.println(String.format("Introduce la altura "
                        + "(en metros, separador:\",\") del alumno  %d/%d: ", i, TOTAL_ALUMNOS ));
                altura = sc.nextDouble();
            } while (altura < 0.01);
            mediaAltura += altura;
            if (altura > ALTURA_LIMITE) {
                contAltura ++;
            }

        }

        mediaEdad = (double) mediaEdad / TOTAL_ALUMNOS;
        mediaAltura = mediaAltura / TOTAL_ALUMNOS;

        System.out.println("=== ESTADÍSTICAS DE ALMUNOS ===");
        System.out.println("Total alumnos: " + TOTAL_ALUMNOS);
        System.out.println(String.format("· Edad media de alumnos: %.2f.", mediaEdad));
        System.out.println(String.format("· Altura media de alumnos: %.2f.", mediaAltura));
        System.out.println(String.format("· Alumnos mayores de %d años: %d", EDAD_LIMITE,contEdad));
        System.out.println(String.format("· Alumnos que superan %.2f m.: %d", ALTURA_LIMITE, contAltura));



    } // main

} // class