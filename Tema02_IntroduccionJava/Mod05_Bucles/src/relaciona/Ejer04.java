package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [04]
 *
 * ENUNCIADO:
 * Realiza un programa que muestre los números desde el 1 hasta un número N que se introducirá
 * por teclado.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        System.out.println("Introduce un número: ");
        num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            System.out.println(i);
        }

    } // main

} // class
