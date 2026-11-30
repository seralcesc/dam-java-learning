package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [29]
 * FECHA:      20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número N, introducir N sueldos, y mostrar el sueldo máximo.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer29 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int cantidad;
        double sueldo, maximo;

        maximo = 0;

        System.out.println("¿Cuántos sueldos quieres cargar? (0. Salir)");
        cantidad = sc.nextInt();
        while (cantidad < 0) {
            System.out.println("Cantidad introducida incorrecta.");
            System.out.println("¿Cuántos sueldos quieres cargar? (0. Salir)");
            cantidad = sc.nextInt();
        }

        for (int i = 1; i <= cantidad; i++) {
            do {
                System.out.printf("Introduce sueldo %d de %d: %n" , i, cantidad);
                sueldo = sc.nextDouble();

                if (sueldo <= 0) {
                    System.out.println("El suelo no puede ser 0, ni negativo.");
                }
            } while (sueldo <= 0);

            maximo = Math.max(maximo, sueldo);

        }

        if (cantidad == 0) {
            System.out.println("Hasta la próxima");
        } else if (cantidad == 1) {
            System.out.println(String.format("Sólo se ha introducido un sueldo: %.2f €", maximo));
        } else {
            System.out.println(String.format("El sueldo más alto ha sido %.2f €", maximo));
        }



    } // main

} // class