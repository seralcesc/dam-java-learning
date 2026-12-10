package relacion_a;

import java.util.Arrays;
import java.util.Scanner;



/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [13]
 * RELACIÓN:   [A]
 * EJERCICIO:  [13]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que permita al usuario almacenar una secuencia aritmética en un
 * array y luego mostrarla. Una secuencia aritmética es una serie de números que
 * comienza por un valor inicial V, y continúa con incrementos de I. Por ejemplo,
 * con V=1 e I=2, la secuencia sería 1, 3, 5, 7, 9… Con V=7 e I=10, la secuencia
 * sería 7, 17, 27, 37… El programa solicitará al usuario V, I además de N (nº de
 * valores a crear).
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int [] secuencia;

        int i, v, n, aux;
        System.out.println("::: SECUENCIAS ARITMÉTICAS :::");
        System.out.print("Introduce el valor inicial: ");
        v = sc.nextInt();
        System.out.print("Introduce el incremento: ");
        i = sc.nextInt();
        do {
            System.out.println("¿Cuántos números quieres imprimir? (>0).");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("El número debe ser mayor de 0.");
            }
        } while (n <= 0);
        secuencia = new int[n];
        aux = v;

//        for (int j = 0; j < secuencia.length; j++) {
//            secuencia[j] = v + j * i;
//        }

        for (int j = 0; j < secuencia.length; j++) {
            if (j == 0) {
                secuencia[0] = v;
            } else {
                aux += i;
                secuencia[j] = aux;
            }
        }
        System.out.println("Imprimiendo secuencia: ");
        System.out.println(Arrays.toString(secuencia));

    } // main

} // class