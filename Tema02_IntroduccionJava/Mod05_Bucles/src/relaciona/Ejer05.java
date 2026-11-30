package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [05]
 *
 * ENUNCIADO:
 * Realiza un programa que lea un número positivo N y calcule y visualice su factorial N!
 * Siendo el factorial:
 * 0! = 1
 * 1! = 1
 * 2! = 2 * 1
 * 3! = 3 * 2* 1
 * N! = N * (N-1) * (N-2)........* 3*2*1
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, factorial;
        factorial = 1;

        System.out.println("Introduce un número: ");
        num = sc.nextInt();

        if (num < 0) {
            System.out.println("Error: el factorial no está definido para números negativos.");
        } else {
            for (int i = 1; i <= num; i++) {
                factorial *= i;
            }

            System.out.printf("El factorial de %d es: %d%n", num, factorial);
        }

    } // main

} // class
