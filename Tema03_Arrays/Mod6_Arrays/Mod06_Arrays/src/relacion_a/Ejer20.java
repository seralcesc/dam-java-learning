package relacion_a;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [20]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que cree un array de tamaño 1000 y lo rellene con valores enteros
 * aleatorios entre 0 y 99 (utiliza Math.random()*100). Luego pedirá por teclado un
 * valor N y se mostrará por pantalla si N existe en el array, además de cuantas veces.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int LONG = 1000;
        int [] enteros = new int [LONG];
        int n, cont;

        cont = 0;

        System.out.print("Introduce un número: ");
        n = sc.nextInt();

        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = (int) (Math.random() * 100);
            if (enteros[i] == n) {
                cont ++;
            }
        }

        if (cont == 0) {
            System.out.println("El número buscado no existe en el array.");
        } else {
            System.out.println("El número buscado aparece un total de " + cont + " veces.");
        }



    } // main

} // class