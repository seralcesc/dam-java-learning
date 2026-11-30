package fernando2;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO2]
 * EJERCICIO: [03]
 *
 * ENUNCIADO:
 * Escribe un programa en Java que solicite al usuario el número de filas (ancho
 * de un triángulo equilátero y rectángulo). y el carácter con el que desea dibujarla.
 * (ejemplo de 5 filas )
 * 		*****
 * 		****
 * 		***
 * 		**
 * 		*
 *
 * AUTOR: Sergio Alcántara Escudero
 * FECHA: 23 nov 2026
 * =========================================
 */
public class Ejer03 {

    /**
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int base;
        String simbolo;

        System.out.println("Introduce la base del triángulo: ");
        base = sc.nextInt();

        System.out.println("¿Qué símbolo quieres utilizar?");
        simbolo = sc.next();

        for (int i = base; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(simbolo + " ");
            }
            System.out.println();
        }
        System.out.println();

        for (int i = base; i >= 1; i--) {
            // Primero imprimimos los espacios
            for (int j = 1; j <= base - i; j++) {
                System.out.print("  ");
            }
            // Después imprimimos los asteriscos
            for (int j = 1; j <= i; j++) {
                System.out.print(simbolo + " ");
            }
            // Cambiamos de fila
            System.out.println();
        }

        System.out.println();

        for (int i = base; i >= 1; i--) {

            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i || i == base) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        System.out.println();

        for (int i = base; i >= 1; i--) {

            // Espacios iniciales
            for (int j = 1; j <= base - i; j++) {
                System.out.print("  ");
            }

            // Símbolos y espacios interiores
            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i || i == base) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

    }
}
