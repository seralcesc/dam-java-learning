package simulacros;

import java.util.Scanner;


/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [SIMULACRO]
 * EJERCICIO: [03]
 * FECHA:     28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita dos números enteros positivos, inicio y fin.
 *
 * El programa debe mostrar todos los números primos comprendidos entre ambos extremos,
 * incluidos estos si son primos, y finalmente indicar cuántos ha encontrado.
 *
 * Debes validar que inicio no sea mayor que fin. El número 1 no se considera primo.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int inicio, fin, primo, contador;
        primo = 0;

        System.out.println("=== CONTADOR DE PRIMOS ===");
        System.out.println("Dónde quieres empezar (debe ser mayor que 0): ");
        inicio = sc.nextInt();
        System.out.println("Dónde quieres terminar (debe ser mayor que el número anterior): ");
        fin = sc.nextInt();

        if (inicio <= 0 || fin < inicio) {
            System.out.println("Error de ejecución: datos introducidos incorrectos.");
        } else {
            for (int i = inicio; i <= fin; i++) {
                contador = 0;

                for (int j = 1; j <= i; j++) {
                    if (i % j == 0) {
                        contador++;
                    }
                } // for j

                if (contador == 2) {
                    primo++;
                    System.out.println(i);
                }
            } // for i

            System.out.println("Números primos encontrados en total: " + primo);

        } // validador

    } // main

} // class
