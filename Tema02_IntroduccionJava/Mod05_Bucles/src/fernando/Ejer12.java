package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [12]
 * FECHA:      14/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir un número mayor o igual que cero y decir cuántas cifras tiene
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        long longitud;
        String cifra;

        System.out.println("Escribe un número (>=0) para saber cuantas cifras tiene: ");
        numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Número introducido incorrecto.");
        } else {
            cifra = String.valueOf(numero);
            longitud = cifra.length();
            System.out.println(String.format("El número %d tiene %d cifras.", numero, longitud));
        }

    } // main

} // class