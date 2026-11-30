package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [06]
 *
 * ENUNCIADO:
 * Desarrollar un programa que permita definir si un número entero ya
 * establecido es un número perfecto o no.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer06 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, suma;

        System.out.println("Introduce un número para saber si es perfecto: ");
        numero = sc.nextInt();
        suma = 0;

        for (int i = numero - 1; i > 0; i--) {
            if (numero % i == 0) {
                suma += i;
            }
        }

        if (numero == suma && numero > 0) {
            System.out.println(String.format("El número %d, es PERFECTO.", numero));
        } else {
            System.out.println(String.format("El número %d, NO es PERFECTO.", numero));
        }

    } // main

} // class
