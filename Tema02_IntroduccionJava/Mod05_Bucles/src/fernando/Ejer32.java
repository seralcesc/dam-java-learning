package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [32]
 * FECHA: 20/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Realizar un programa que nos pida un número n, y nos diga cuántos
 * números hay entre 1 y n que son primos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer32 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, contador, primo;
        primo = 0;

        System.out.println("¿CUÁNTOS NÚMEROS PRIMOS HAY ENTRE 1 Y...");
        System.out.print("Y...(Introduce un número)? :");
        numero = sc.nextInt();

        for (int i = numero; i >= 1; i--) {
            contador = 0;
            for (int j = i; j >= 1; j--) {
                if (i % j == 0) {
                    contador++;
                }
            }
            if (contador == 2) {
                primo++;
            }
        }

        System.out.println("Cantidad de números primos: " + primo);

    } // main

} // class
