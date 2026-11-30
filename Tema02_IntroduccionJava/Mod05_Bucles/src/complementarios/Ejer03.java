package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [03]
 *
 * ENUNCIADO:
 * Desarrollar un programa que, por medio de 3 números enteros,
 * determinar cuál es el mayor.
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer03 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, c, mayor;

        System.out.println("-- COMPARADOR DE NÚMEROS --");
        System.out.println("Introduce nº 1: ");
        a = sc.nextInt();
        System.out.println("Introduce nº 2: ");
        b = sc.nextInt();
        System.out.println("Introduce nº 3: ");
        c = sc.nextInt();

        mayor = Math.max(a, b);
        mayor = Math.max(c, mayor);
        // d = Math.max(Math.max(a, b), c);

        System.out.println(String.format("El mayor es: %d", mayor));


    } // main

} // class
