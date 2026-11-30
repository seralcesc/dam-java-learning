package fernando2;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO2]
 * EJERCICIO: [05]
 * FECHA: 25/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Escribe un programa en Java que solicite al usuario un número entero positivo
 * que represente la altura (número de filas) de una pirámide. A continuación,
 * utilizando bucles anidados, el programa debe dibujar la figura geométrica por
 * consola. (ejemplo de 5 filas)
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer05 {

    public static void main(String[] args) {

        int altura = 5;

        for (int i = 1; i <= altura; i++) {

            // Espacios iniciales
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }

            // Símbolos de la fila
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }

            System.out.println();
        } // triangulo 1

        System.out.println();

        for (int i = 1; i <= altura; i++) {

            // Espacios iniciales
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }
            // Bordes y espacios interiores
            for (int j = 1; j <= 2 * i - 1; j++) {

                if (j == 1 || j == 2 * i - 1 || i == altura) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        } // triangulo 2

        System.out.println();

        for (int i = altura; i >= 1; i--) {

            // Espacios iniciales
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }

            // Símbolos de la fila
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("* ");
            }

            System.out.println();
        } // triangulo 3

        System.out.println();

        for (int i = altura; i >= 1; i--) {

            // Espacios iniciales
            for (int j = 1; j <= altura - i; j++) {
                System.out.print("  ");
            }

            // Bordes y espacios interiores
            for (int j = 1; j <= 2 * i - 1; j++) {

                if (j == 1 || j == 2 * i - 1 || i == altura) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        } // triangulo 4

    } // main

} // class
