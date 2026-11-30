package fernando;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [07]
 *
 * ENUNCIADO:
 * Pedir dos números y decir si son iguales o no. Escribir la frase correspondiente de la
 * comparación
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b;

        System.out.println("Introduce dos números: ");
        System.out.print("Número 1: ");
        a = sc.nextInt();
        System.out.print("Número 2: ");
        b = sc.nextInt();
        System.out.println();

        if (a > b) {
            System.out.println(String.format("No son iguales, %d es mayor que %d", a, b));
        } else if (b > a) {
            System.out.println(String.format("No son iguales, %d es mayor que %d", b, a));
        } else {
            System.out.println("Son iguales.");
        }

    } // main

} // class
