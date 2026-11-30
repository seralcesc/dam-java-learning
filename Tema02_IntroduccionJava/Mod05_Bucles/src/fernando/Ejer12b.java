package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [12b]
 * FECHA:      18/11/2026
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
public class Ejer12b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, auxiliar, contador;

        System.out.print("Introduce un número mayor o igual que cero: ");
        numero = sc.nextInt();

        if (numero < 0) {
            System.out.println("Error. El número no puede ser negativo.");
        } else {

            auxiliar = numero;
            contador = 0;

            do {
                auxiliar /= 10;
                contador++;
            } while (auxiliar != 0);

            System.out.printf("El número %d tiene %d cifras.%n",
                    numero, contador);
        }

    } // main

} // class
