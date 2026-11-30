package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [07]
 *
 * ENUNCIADO:
 * Realiza un programa que lea 10 números no nulos y luego muestre un mensaje indicando
 * cuántos son positivos y cuantos negativos
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int negativo, positivo, num, i;

        negativo = 0;
        positivo = 0;
        i = 1;

        while (i <= 10) {
            System.out.println(String.format("Introduce un número (%02d/10): ", i));
            num = sc.nextInt();

            if (num != 0) {
                i++;
                if (num > 0) {
                    positivo += 1;
                } else {
                    negativo += 1;
                }

            } // if

        } // while

        System.out.printf("Has introducido:%n · POSITIVOS: %d.%n · NEGATIVOS: %d.%n", positivo,
                negativo);

    } // main

} // class
