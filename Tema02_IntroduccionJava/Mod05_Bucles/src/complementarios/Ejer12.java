package complementarios;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [12]
 *
 * ENUNCIADO:
 * Desarrollar un programa que continúe con la serie sumatoria de 11 –
 * 22 – 33 – 44. Debe mostrar únicamente los primeros 25 valores de la
 * serie.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer12 {

    public static void main(String[] args) {

        int i=
        i = 0;

        while (i < 25) {
            i++;
            System.out.print(i*11 + " ");
            if (i % 10 == 0) {
                System.out.println();
            }
        }

    } // main

} // class
