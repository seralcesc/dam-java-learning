package simulacros;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [X]
 * RELACIÓN:   [X]
 * EJERCICIO: [XX]
 * FECHA:     28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un acuario rectangular hueco con una altura mínima de 5 y una anchura mínima de 8.
 *
 * El programa debe colocar dos peces, representados inicialmente por el carácter P, en
 * posiciones interiores aleatorias.
 *
 * Condiciones:
 * - Ningún pez puede aparecer sobre el borde.
 * - Los dos peces no pueden ocupar la misma posición.
 * - Los peces deben conservar su posición durante todo el dibujo.
 * - El resto del interior estará vacío.
 * - Después de mostrarlo, pregunta si el usuario quiere generar otro acuario.
 * Ejemplo ilustrativo:
 *     * * * * * * * * *
 *     *               *
 *     *     P         *
 *     *               *
 *     *           P   *
 *     * * * * * * * * *
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int BASE, ALTURA;
        final char PEZ1, PEZ2;
        int pez1Base, pez2Base, pez1Altura, pez2Altura, repetir;

        BASE = 10;
        ALTURA = 6;
        PEZ1 = 'P';
        PEZ2 = 'P';

        do {
            pez1Base = (int) (Math.random() * (9 - 2 + 1) + 2);
            pez1Altura = (int) (Math.random() * (5 - 2 + 1) + 2);
            pez2Base = (int) (Math.random() * (9 - 2 + 1) + 2);
            pez2Altura = (int) (Math.random() * (5 - 2 + 1) + 2);
        } while (pez1Altura == pez2Altura && pez1Base == pez2Base);


        do {
            for (int i = 1; i <= ALTURA; i++) {
                for (int j = 1; j <= BASE; j++) {
                    if (i == 1 || i == ALTURA || j == 1 || j == BASE) {
                        System.out.print("* ");
                    } else if (i == pez1Altura && j == pez1Base) {
                        System.out.print(PEZ1 + " ");
                    } else if (i == pez2Altura && j == pez2Base) {
                        System.out.print(PEZ2 + " ");
                    } else {
                        System.out.print("  ");
                    }
                }
                System.out.println();
            }
            System.out.println("¿Quieres generar otro acuario? (1. SI | 2. NO)");
            repetir = sc.nextInt();
        } while (repetir == 1);


    } // main

} // class