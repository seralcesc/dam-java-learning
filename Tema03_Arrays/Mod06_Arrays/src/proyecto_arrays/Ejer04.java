package proyecto_arrays;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [6]
 * RELACIÓN:  [PROYECTO ARRAYS]
 * EJERCICIO: [04]
 * FECHA:     16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita por teclado 7 palabras y guárdalas en un array de String. Muestra cuál es la
 * palabra más larga (y su longitud) y cuál es la más corta. Si hay empate en longitud
 * máxima, muestra la primera que apareció.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int posicionLarga, posicionCorta, posicionAux, longitudLarga, longitudCorta, longitudAux;
        String palabraLarga, palabraCorta, palabraAux;
        final int TOTAL_PALABRAS = 7;
        String[] contenedor = new String[TOTAL_PALABRAS];

        posicionLarga = 0;
        posicionCorta = 0;
        posicionAux = 0;
        longitudLarga = 0;
        longitudCorta = 0;
        longitudAux = 0;
        palabraLarga = "";
        palabraCorta = "";
        palabraAux = "";

        System.out.println("Introduce las palabras: ");
        for (int i = 0; i < contenedor.length; i++) {
            System.out.println("Palabra " + (i + 1) + ": ");
            contenedor[i] = sc.next().trim();
            if (i == 0) {
                posicionCorta = i;
                posicionLarga = i;
                longitudCorta = contenedor[i].length();
                longitudLarga = contenedor[i].length();
                palabraCorta = contenedor[i];
                palabraLarga = contenedor[i];

            } else {
                if (contenedor[i].length() < palabraCorta.length()) {
                    posicionCorta = i;
                    longitudCorta = contenedor[i].length();
                    palabraCorta = contenedor[i];
                } else if (contenedor[i].length() > palabraLarga.length()) {
                    posicionLarga = i;
                    longitudLarga = contenedor[i].length();
                    palabraLarga = contenedor[i];
                }
            }
        }

        System.out.printf("La palabra más corta que aparece es %s, "
                + "tiene %d carácteres, "
                + "y está en la posición %d.%n", palabraCorta, longitudCorta, posicionCorta+1);

        System.out.printf("La palabra más larga que aparece es %s, "
                + "tiene %d carácteres, "
                + "y está en la posición %d.%n", palabraLarga, longitudLarga, posicionLarga);

    } // main

} // class
