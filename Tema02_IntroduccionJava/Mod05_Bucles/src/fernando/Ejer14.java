package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [14]
 * FECHA:      18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número entre 0 y 9.999 y decir si es capicúa.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero1, numero2;
        String cifra, invertida;

        System.out.println("Escribe un numero (0 - 9999): ");
        numero1 = sc.nextInt();
        numero2 = 0;
        invertida = "";

        if (numero1 < 0 || numero1 > 9999) {
            System.out.println("El número introducido está fuera de rango.");
        } else {
            cifra = String.valueOf(numero1);

            for (int i = cifra.length()-1; i >= 0; i--) {
                invertida += cifra.charAt(i);
            }
            
            numero2 = Integer.parseInt(invertida);

            if (numero1 == numero2) {
                System.out.println(String.format("El número %d es capicúa.", numero1));
            } else {
                System.out.println(String.format("El número %d no es capicúa.", numero1));
            }

        }

    } // main

} // class