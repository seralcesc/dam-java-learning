package relacion_a;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [A]
 * EJERCICIO:  [10]
 * FECHA:      03/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa para realizar cálculos relacionados con la altura (en metros) de personas.
 * Pedirá un valor N y luego almacenará en un array N alturas introducidas por teclado.
 * Luego mostrará la altura media, máxima y mínima así como cuántas personas miden por
 * encima y por debajo de la media.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double sumaAlturas, media, max, min, valor;
        int contSuperior, contInferior, n;

        sumaAlturas = 0;
        min = 0;
        max = 0;
        contInferior = 0;
        contSuperior = 0;

        do {
            System.out.println("¿Cuántas alturas quieres almacenar?");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("El valor introducido no puede ser menor de 1.");
            }
        } while (n <= 0);

        double[] alturas = new double[n];

        for (int i = 0; i < alturas.length; i++) {
            do {
                System.out.println(String.format("Introduce altura %d | %d: ", i + 1, n));
                valor = sc.nextDouble();
                alturas[i] = valor;
                if (alturas[i] <= 0) {
                    System.out.println("La altura debe ser mayor de 0.");
                }
            } while (alturas[i] <= 0);
            if (i == 0) {
                min = alturas[i];
                max = alturas[i];
            } else {
                min = Math.min(min, alturas[i]);
                max = Math.max(max, alturas[i]);
            }

            sumaAlturas += alturas[i];
        } // for

        media = sumaAlturas / n;

        for (double altura : alturas) {
            if (altura < media) {
                contInferior++;
            } else if (altura > media) {
                contSuperior++;
            }
        }

        System.out.println(String.format("Altura media: %.2f m.", media));
        System.out.println(String.format("Altura máxima registrada: %.2f m.", max));
        System.out.println(String.format("Altura mínima registrada: %.2f m.", min));
        System.out.println(String.format("Personas que que miden por encima de la media: %d",
                contSuperior));
        System.out.println(String.format("Personas que que miden por debajo de la media: %d",
                contInferior));
    } // main

} // class
