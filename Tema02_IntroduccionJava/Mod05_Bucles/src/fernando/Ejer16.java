package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:    [5]
 * RELACIÓN:  [FERNANDO]
 * EJERCICIO: [16]
 * FECHA:     18/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Pedir dos fechas y mostrar el número de días que hay de diferencia.
 * Suponiendo todos los meses de 30 días.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalA, totalB, diasA, diasB, mesA, mesB, anioA, anioB, diferencia;

        System.out.println("=== CALCULADORA DE DÍAS ===");
        System.out.println("Introduce la primera fecha:");
        System.out.println("· Dia: ");
        diasA = sc.nextInt();
        System.out.println("· Mes: ");
        mesA = sc.nextInt();
        System.out.println("· Año: ");
        anioA = sc.nextInt();
        System.out.println();
        System.out.println("Introduce la segunda fecha:");
        System.out.println("· Dia: ");
        diasB = sc.nextInt();
        System.out.println("· Mes: ");
        mesB = sc.nextInt();
        System.out.println("· Año: ");
        anioB = sc.nextInt();

        if (diasA < 1 || diasA > 30 || mesA < 1 || mesA > 12 || anioA < 1 || diasB < 1 || diasB > 30 || mesB < 1 || mesB > 12 || anioB < 1) {
            System.out.println("Fechas introducidas incorrectas.");
        } else {
            totalA = (anioA * 360) + (mesA * 30) + diasA;
            totalB = (anioB * 360) + (mesB * 30) + diasB;
            diferencia = Math.abs(totalA - totalB);
            System.out.printf("Fecha 1 introducida: %d/%d/%d%n", diasA, mesA, anioA);
            System.out.printf("Fecha 2 introducida: %d/%d/%d%n", diasB, mesB, anioB);
            System.out.println("Diferencia en dias: " + diferencia);
        }

    } // main

} // class
