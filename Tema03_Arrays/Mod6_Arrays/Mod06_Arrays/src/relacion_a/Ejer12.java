package relacion_a;

import java.util.Arrays;
import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [A]
 * EJERCICIO: [12]
 * FECHA:     04/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que cree un array de 10 enteros y luego muestre el
 * siguiente menú con distintas opciones: a. Mostrar valores. b. Introducir
 * valor. c. Salir. La opción ‘a’ mostrará todos los valores por pantalla.
 * La opción ‘b’ pedirá un valor V y una posición P, luego escribirá V en la
 * posición P del array. El menú se repetirá indefinidamente hasta que el
 * usuario elija la opción ‘c’ que terminará el programa.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char opcion;
        final int LONGITUD = 10;
        int numero, posicion;

        int[] numeros = new int[LONGITUD];

        do {
            System.out.println("::: MENÚ PRINCIPAL :::");
            System.out.println(
                    " · a. Mostrar valores.\n · b. Introducir valor.\n · c. Salir\n");
            System.out.println(">>> Introduce una opción: ");
            opcion = sc.next().toLowerCase().charAt(0);

            switch (opcion) {
                case 'a':
                    System.out.println("[SISTEMA] Mostrando array...");
                    System.out.println(Arrays.toString(numeros));
                    System.out.println();
                    break;
                case 'b':
                    System.out.println("[SISTEMA] Introduciendo un valor...");
                    System.out.println(">>> ¿Qué número (entero) quiere introducir?");
                    numero = sc.nextInt();
                    do {
                        System.out.println(
                                ">>> ¿En cuál posición introducirlo? (1-10):");
                        posicion = sc.nextInt();
                        if (posicion < 1 || posicion > numeros.length) {
                            System.out.
                                    println("[SISTEMA] La posición debe estar entre 1 y 10.");
                        }
                    } while (posicion < 1 || posicion > numeros.length);
                    numeros[posicion - 1] = numero;
                    break;
                case 'c':
                    System.out.println("Hasta la próxima.");
                    break;
                default:
                    System.out.println("[SISTEMA] Opción incorrecta.");
            }
        } while (opcion != 'c');

    } // main

} // class
