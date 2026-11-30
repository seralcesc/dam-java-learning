package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [07]
 *
 * ENUNCIADO:
 * Desarrollar un programa que realice la sumatoria de todas las
 * iteraciones de un ciclo desde 0 hasta un número entero definido
 * previamente, al resultado de la suma realizar las siguientes
 * operaciones.
 * - Raíz cuadrada.
 * - Generar un número aleatorio entre 1 y la sumatoria de las iteraciones.
 * - Determinar los divisores.
 * - Hallar la factorial.
 * - Definir si es un número perfecto.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int suma, numero, aleatorio, perfecto;
        long factorial;
        double rc;

        System.out.println("Introduce un número: ");
        numero = sc.nextInt();
        suma = 0;
        factorial = 1;
        perfecto = 0;

        for (int i = 1; i <= numero; i++) {
            suma += i;
        }

        for (int i = 1; i <= suma; i++) {
            factorial *= i;
        }

        rc = Math.sqrt(suma);
        aleatorio = (int) (Math.random() * suma) + 1;

        System.out.println("NUMERO INTRODUCIDO = " + numero);
        System.out.println(String.format("SUMATORIA hasta %d = %d", numero, suma));
        System.out.println("RAÍZ CUADRADA = " + rc);
        System.out.println(String.format("NÚMERO ALEATORIO hasta %d = %d ", suma, aleatorio));
        System.out.println("FACTORIAL = " + factorial);
        System.out.print(String.format("Divisores de %d = ", suma));

        for (int i = 1; i <= suma; i++) {
            if (suma % i == 0) {
                System.out.print(i + " ");
                if (i != suma) {
                    perfecto += i;
                }
            }
        }
        System.out.println();
        if (suma == perfecto & suma > 0) {
            System.out.println(String.format("%d, es un número PERFECTO.", suma));
        } else {
            System.out.println(String.format("%d, NO es un número PERFECTO.", suma));
        }

    } // main

} // class
