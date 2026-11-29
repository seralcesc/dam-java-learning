package simulacros;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [SIMULACRO]
 * EJERCICIO: [05]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Diseña un programa que solicite un índice entero n, comprendido entre 0 y 46.
 *
 * El programa deberá imprimir la serie de Fibonacci desde F(0) hasta F(n) y, adicionalmente:
 * - Contar cuántos términos de la serie son pares.
 * - Calcular la suma de todos los términos mostrados.
 * - Indicar el valor de F(n).
 * Recuerda que el cero cuenta como número par.
 *
 * Ejemplo para n = 6:
 * Serie de Fibonacci:
 * 0 1 1 2 3 5 8
 *
 * Cantidad de términos pares: 3
 * Suma de los términos: 20
 * F(6) = 8
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer05 {

    public static void main(String[] args) {

        int numero, pares, anterior, actual, resultado;
        long suma;

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entre 0 y 46 para calcular F(n): ");
        numero = sc.nextInt();
        suma = 0;
        resultado = 0;
        pares = 0;
        anterior = 0;
        actual = 1;

        if (numero < 0 || numero > 46) {
            System.out.println("El número tiene que ser mayor de 0");
        } else {
            System.out.print("Serie de Fibonacci: \n");
            for (int i = 0; i <= numero; i++) {
                if (i == 0) {
                    resultado = 0;
                } else if (i == 1) {
                    resultado = 1;
                } else {
                    resultado = anterior + actual;
                    anterior = actual;
                    actual = resultado;
                }
                suma += resultado;
                System.out.print(resultado + " ");
                if (resultado % 2 == 0) {
                    pares++;
                }
            }
            System.out.println();
            System.out.println("Cantidad de términos pares: " + pares);
            System.out.println("Suma de los términos: " + suma);
            System.out.println(String.format("F(%d) = %d", numero, resultado));
        }

    } // main

} // class
