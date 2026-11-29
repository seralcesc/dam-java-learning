package simulacros;

import java.util.Scanner;


/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [SIMULACRO]
 * EJERCICIO: [08]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita la altura y anchura de un rectángulo, ambas como mínimo de 3.
 *
 * Debes dibujarlo hueco, pero incorporando sus dos diagonales interiores mediante el símbolo X.
 *
 * Los bordes se dibujarán con *.
 *
 * Cuando una diagonal coincida con un borde, tendrá prioridad el borde.
 *
 * Para simplificar, exige que la figura tenga la misma altura y anchura; es decir, será un
 * cuadrado.
 *
 * Ejemplo para lado 7:
 *  * * * * * * *
 *  * X       X *
 *  *   X   X   *
 *  *     X     *
 *  *   X   X   *
 *  * X       X *
 *  * * * * * * *
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int lado;

        System.out.println("DIBUJANDO CUADRADOS");
        System.out.println("Introduce el valor de la base:");
        do {
            lado = sc.nextInt();
        } while (lado < 3);
        System.out.println("Se ha asignado el mismo valor a la altura.");

        for (int i = 1; i <= lado; i++) {
            for (int j = 1; j <= lado; j++) {
                // 1. Bordes del cuadrado
                if (i == 1 || i == lado || j == 1 || j == lado) {
                    System.out.print("* ");
                // 2. Cualquiera de las dos diagonales
                } else if (i == j || i + j == lado + 1) {
                    System.out.print("X ");
                // 3. Espacios interiores
                } else {
                    System.out.print("  ");
                }
            }
    System.out.println();
}
    } // main

} // class
