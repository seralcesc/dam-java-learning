package relaciona;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [11]
 *
 * ENUNCIADO:
 * Realiza un programa que sume independientemente los pares y los impares de los números
 * comprendidos entre 100 y 200, y luego muestra por pantalla ambas sumas.
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer11 {

    public static void main(String[] args) {
        int pares, impares;
        pares = 0;
        impares = 0;

        for (int i = 100; i <= 200; i++) {
            if (i % 2 == 0) {
                pares += i;
            } else {
                impares += i;
            }
        }
        System.out.println(String.format("RESULTADO:\n · PARES = %d\n · IMPARES = %d", pares, impares));

    } // main

} // class
