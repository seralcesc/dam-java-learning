package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [08]
 *
 * ENUNCIADO:
 * Realiza un programa que lea una secuencia de números no nulos hasta que se introduzca un 0, y
 * luego muestre si ha leído algún número negativo, cuantos positivos y cuantos negativos.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, positivo, negativo;
        boolean neg;

        neg = false;
        negativo = 0;
        positivo = 0;

        System.out.println("Introduce un número (0 para salir):");
        num = sc.nextInt();

        while (num != 0) {
            if (num > 0) {
                positivo += 1;
            } else {
                negativo += 1;
                neg = true;
            }
            System.out.println("Introduce un número (0 para salir):");
            num = sc.nextInt();
        } // while

        if (neg) {
            System.out.println("He leído números negativos.");
        } else {
            System.out.println("No he leído números negativos.");
        }
        System.out.println(String.format("Has introducido %d número/s positivo/s, y %d número/s negativo/s.",
                positivo, negativo));

    } // main

} // class
