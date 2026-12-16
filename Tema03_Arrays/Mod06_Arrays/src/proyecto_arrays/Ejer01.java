package proyecto_arrays;

import java.util.Scanner;
import java.util.Arrays;

/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [02]
 * FECHA:      15/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * ENUNCIADO:
 * Crea un array de String con los nombres de 6 alumnos introducidos por teclado.
 * Luego pide un nombre por teclado e indica si está en la lista y en qué posición
 * (1º a 6º) aparece, ignorando mayúsculas y minúsculas (equalsIgnoreCase)
 *
 * =========================================
 */
public class Ejer01 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		final int ALUMNOS = 6;

		String buscar;
        int cont;
        boolean presente;

		String [] nombres = new String [ALUMNOS];
        cont = 0;
        presente = false;

		System.out.println("::: ALUMNOS :::");
		for (int i = 0; i < nombres.length; i++) {
			System.out.println("Introduce un nombre:");
			nombres[i] = sc.nextLine().trim();
		}
		System.out.println();

		System.out.println("¿Qué nombre buscas?");
		buscar = sc.nextLine().trim();
		for (int i = 0; i < nombres.length; i++) {
			if (buscar.equalsIgnoreCase(nombres[i])) {
                presente = true;
			}
		}

        if (presente) {
            System.out.printf("El nombre de %s se encuentra en el listado.%n", buscar);
            System.out.print("Posición: ");
            for (int i = 0; i < nombres.length; i++) {
                if (buscar.equalsIgnoreCase(nombres[i])) {
                    if (i < nombres.length-2) {
                        System.out.print((i+1) + ", ");
                    } else {
                        System.out.print((i+1));
                    }
                }
            }
        } else {
            System.out.printf("El nombre %s no se encuentra en el listado.%n", buscar);
        }

	} // main

} // class