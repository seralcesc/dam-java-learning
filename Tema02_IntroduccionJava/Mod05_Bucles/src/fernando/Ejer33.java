package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [33]
 * FECHA:     20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicitar dos números enteros y calcular el máximo común divisor
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer33 {

    public static void main(String[] args) {

        int mcd, menor, num1, num2;

        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULAR EL MCD ===");

        System.out.println("Introduce dos números positivos:");
        System.out.println("Numero 1:");
        num1 = sc.nextInt();
        System.out.println("Numero 2");
        num2 = sc.nextInt();

        menor = Math.min(num1, num2);
        mcd = 1;

        if (num1 < 1 || num2 < 1) {
            System.out.println("Los dos números deben ser positivos.");
        } else {
            for (int i = 1; i <= menor; i++) {
                if (num1 % i == 0 && num2 % i == 0) {
                    mcd = i;
                }
            }

            System.out.println("MCD = " + mcd);
        }



    } // main

} // class
