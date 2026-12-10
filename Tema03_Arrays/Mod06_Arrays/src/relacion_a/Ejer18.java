package relacion_a;

import java.util.Arrays;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [18]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que cree un array de tamaño 30 y lo rellene con valores aleatorios
 * entre 0 y 9 (utiliza Math.random()*10). Luego ordena los valores del array y los
 * mostrará por pantalla
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer18 {

    public static void main(String[] args) {

        final int LONG = 30;
        int [] enteros = new int [LONG];

        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = (int) (Math.random() * 10);
        }

        System.out.println("Original: " + Arrays.toString(enteros));

        Arrays.sort(enteros);

        System.out.println("Ordenado: " + Arrays.toString(enteros));

    } // main

} // class