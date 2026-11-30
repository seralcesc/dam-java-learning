package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [25]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir 10 sueldos. Mostrar su suma y cuantos hay mayores de 1000€.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer25 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        final int TOTAL_SUELDOS = 10;

        int mayorMil;
        double totalSueldos, sueldo;

        mayorMil = 0;
        totalSueldos = 0;

        System.out.println("=== CALCULADORA DE SUELDOS ===");

        for (int i = 1; i <= TOTAL_SUELDOS; i++) {
            System.out.println(String.format("Introduce sueldo %d/%d: ", i, TOTAL_SUELDOS));
            sueldo = sc.nextDouble();
            if (sueldo < 0) {
                sueldo = 0;
                System.out.println("El sueldo no puede ser inferior a 0. Se ha introducido 0€ por defecto.");
            } else {
                totalSueldos += sueldo;
                if (sueldo > 1000) {
                    mayorMil ++;
                }
            }
        }

        System.out.println(String.format("Suma total de los sueldos: %.2f €", totalSueldos));
        if (mayorMil == 0) {
            System.out.println("No se han introducido sueldos superiores a 1000 €.");
        } else {
            System.out.println("Sueldos superiores a 1.000 €: " + mayorMil);
        }

    } // main

} // class