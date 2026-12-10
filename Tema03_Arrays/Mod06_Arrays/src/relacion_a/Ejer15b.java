package relacion_a;

import java.util.Scanner;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [15]
 * FECHA:      05/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que pida al usuario dos valores N y M y luego cree un array de
 * tamaño N que contenga M en todas sus posiciones. Luego muestra el array por pantalla
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer15b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, m;
        int [] coleccion;

        do {
            System.out.println("¿Tamaño del contenedor?");
            n = sc.nextInt();

            if (n < 1) {
                System.out.println("El tamaño debe mayor de 0.");
            }
        } while (n < 1);

        coleccion = new int[n];

        System.out.println("¿Número con el que rellenarlo?");
        m = sc.nextInt();

        for (int i = 0; i < coleccion.length; i++) {
                coleccion[i] = m;
        }

        for (int i : coleccion) {
            System.out.print(i + "\t");
        }


    } // main

} // class