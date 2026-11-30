package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [05]
 *
 * ENUNCIADO:
 * Desarrollar un programa que determine los divisores de un número
 * definido previamente.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */

public class Ejer05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, contador;

        System.out.println("Introduce un número para saber sus divisores: ");
        num = sc.nextInt();

        contador = 0;

        for (int i = num; i > 0; i--) {
            if (num % i == 0) {
                System.out.print(i + " ");
                contador ++;

                // al imprimir diez numeros, hace salto de línea
                if (contador % 10 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("");
    } // main

} // class
