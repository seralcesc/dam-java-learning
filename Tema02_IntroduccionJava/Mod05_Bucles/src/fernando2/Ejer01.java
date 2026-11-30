package fernando2;

import java.util.Scanner;


/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5
 * RELACIÓN: [FERNANDO2]
 * EJERCICIO: [01]
 *
 * ENUNCIADO:
 * Escribe un programa en Java que solicite al usuario el número de filas (alto de la
 * caja),el número de columnas (ancho de la caja). (ejemplo de 3 filas y 5 columnas)
 * 		********
 * 		********
 * 		********
 *
 * AUTOR: Sergio Alcántara Escudero
 * FECHA: 23 nov 2026
 * =========================================
 */
public class Ejer01 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int filas, columnas;
		String simbolo;
		
		System.out.println("Introduce cuantas filas quieres:");
		filas = sc.nextInt();
		System.out.println("Introduce cuantas columnas quieres:");
		columnas = sc.nextInt();
		
		System.out.println("¿Qué símbolo quieres utilizar?");
		simbolo = sc.next();
		
		for (int i = 1; i <= filas; i++) {
			for (int j = 1; j <= columnas; j++) {
				System.out.print(simbolo + " ");
			}
		System.out.println();

		}

	}

}
