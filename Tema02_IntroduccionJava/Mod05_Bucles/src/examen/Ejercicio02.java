package examen;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN: [EXAMEN]
 * EJERCICIO: [02]
 *
 * AUTOR: Sergio Alcántara Escudero
 * FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio02 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int segundosTotales, horas, minutos, segundos, resto;

		System.out.println("::: CONVERSOR DE HORAS, MINUTOS Y SEGUNDOS :::");
		System.out.println("Indica la cantidad total de segundos: ");
		segundosTotales = sc.nextInt();

		if (segundosTotales < 0) {
			System.out.println("Dato introducido incorrecto.");
		} else {
			horas = segundosTotales / 3600;
			resto = segundosTotales % 3600;

			minutos = resto / 60;

			segundos = resto % 60;

			System.out.printf("· Horas: %d | "
					+ "· Minutos: %d | "
					+ "· Segundos: %d%n", horas, minutos, segundos);
		}

	}

}
