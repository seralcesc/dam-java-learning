package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [13]
 * FECHA:      18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número entre 0 y 9.999 y escribirlo en pantalla al revés
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer13 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero;
        String cifra, cifraConvertida;


        System.out.println("Escribe un numero (0 - 9999): ");
        numero = sc.nextInt();
        cifraConvertida = "";

        if (numero < 0 || numero > 9999) {
            System.out.println("El número introducido está fuera de rango.");
        } else {
            cifra = String.valueOf(numero);

            for (int i = cifra.length()-1; i >= 0; i--) {
                cifraConvertida += cifra.charAt(i);

            }

            System.out.println(cifraConvertida);
        }

    } // main

} // class