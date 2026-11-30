package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [15]
 * FECHA:     18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir el día, mes y año de una fecha e indicar si la fecha es correcta.
 * Con meses de 28, 30 y 31 días. Sin años bisiestos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int dia, mes, anio;
        boolean valida;

        valida = false;

        System.out.println("Introduce una fecha para validarla: ");
        System.out.println("· Día:");
        dia = sc.nextInt();
        System.out.println("· Mes:");
        mes = sc.nextInt();
        System.out.println("· Año");
        anio = sc.nextInt();

        if ((dia < 1 || dia > 31) || (mes < 1 || mes > 12) || anio < 1) {
            System.out.println("La fecha introducida NO es válida.");

        } else {

            switch (mes) {
                case 2:
                    if (dia <= 28) {
                        valida = true;
                    }
                    break;
                case 1, 3, 5, 7, 8, 10, 12:
                    if (dia <= 31) {
                        valida = true;
                    }
                    break;
                case 4, 6, 9, 11:
                    if (dia <= 30) {
                        valida = true;
                    }
                    break;

            }
            if (valida) {
                System.out.println("La fecha introducida es válida.");
            } else {
                System.out.println("La fecha introducida NO es válida.");
            }
        }

    } // main

} // class
