package examen;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN:  [EXAMEN]
 * EJERCICIO: [03]
 *
 * AUTOR: Sergio Alcántara Escudero
 * FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio03 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int suma, numero, cont;
		final int MULTIPLO = 5;

		suma = 0;
		cont = 0;

		System.out.printf("::: CONTADOR DE MÚLTIPLOS DE %d :::%n", MULTIPLO);
		System.out.println("Introduce hasta qué número llegar: ");
		numero = sc.nextInt();

		if (numero < 1) {
			System.out.println("Error. El número debe ser mayor que 0.");
		} else {
			for (int i = 1; i <= numero; i++) {
				if (i % MULTIPLO == 0) {
					suma += i;
					cont ++;
				}
			}
			System.out.printf("Total de múltiplos de %d hasta %d: %d.%n", MULTIPLO, numero, cont);
			System.out.printf("Suma de los múltiplos de %d: %d.%n", MULTIPLO, suma);
		}

	}

}
