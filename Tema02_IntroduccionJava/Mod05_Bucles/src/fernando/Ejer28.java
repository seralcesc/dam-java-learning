package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [28]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicitamos 6 notas, escribir la cantidad de alumnos aprobados,
 * condicionados (=4) y suspensos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer28 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int TOTAL_NOTAS = 6;
        int aprobados, condicionados, suspensos, notas;

        aprobados = 0;
        condicionados = 0;
        suspensos = 0;

        for (int i = 1; i <= TOTAL_NOTAS; i++) {
            System.out.printf("Introducir nota %02d/%02d: %n", i, TOTAL_NOTAS);
            notas = sc.nextInt();
            while (notas < 0 || notas > 10) {
                System.out.println("Nota fuera de rango (0 - 10).");
                notas = sc.nextInt();
            }
            if (notas < 4) {
                    suspensos ++;
                } else if (notas == 4) {
                    condicionados ++;
                } else {
                    aprobados ++;
                }
        }

        System.out.println("__ ESTADÍSTICAS NOTAS __");
        System.out.println(String.format("Notas obtenidas: %02d", TOTAL_NOTAS));
        System.out.println(String.format("· Suspensos: %02d", suspensos));
        System.out.println(String.format("· Condicionados: %02d", condicionados));
        System.out.println(String.format("· Aprobados: %02d", aprobados));


    } // main

} // class