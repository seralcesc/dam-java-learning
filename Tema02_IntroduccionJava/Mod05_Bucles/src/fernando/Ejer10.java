package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [10]
 * FECHA: [14/11/2026]
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicitar tres números y ordenarlos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c, menor, mayor, medio;
        System.out.println("Introduce tres números a ordenar: ");
        System.out.println("Número 1: ");
        a = sc.nextInt();
        System.out.println("Número 2: ");
        b = sc.nextInt();
        System.out.println("Número 3: ");
        c = sc.nextInt();

        menor = Math.min(Math.min(a, b), c);

        mayor = Math.max(Math.max(a, b), c);

        medio = (a + b + c) - menor - mayor;

        System.out.println(String.format("%d, %d, %d", menor, medio, mayor));

    } // main

} // class
