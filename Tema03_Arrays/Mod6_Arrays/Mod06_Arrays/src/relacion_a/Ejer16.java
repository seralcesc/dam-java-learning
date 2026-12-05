package relacion_a;

import java.util.Arrays;



/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [16]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que cree un array de enteros e introduzca la siguiente secuencia de
 * valores: 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, etc. hasta introducir 10 diez
 * veces, y luego la muestre por pantalla. En esta ocasión has de utilizar Arrays.fill().
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer16 {

    public static void main(String[] args) {

        final int LIMITE = 10;
        int longitud, inicio, fin;

        longitud = 0;
        inicio = 0;
        fin = 1;

        for (int i = 0; i <= LIMITE; i++) {
            longitud += i;
        }

        int [] numeros = new int [longitud];

        for (int i = 1; i <= LIMITE; i++) {
            Arrays.fill(numeros, inicio, fin, i);
            inicio = fin;
            fin = inicio + i + 1;
        }

        System.out.println(Arrays.toString(numeros));

    } // main

} // class