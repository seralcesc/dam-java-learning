package examen;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN: [EXAMEN]
 * EJERCICIO: [01]
 *
 * AUTOR: Sergio Alcántara Escudero FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("::: Cálculos sobre un triángulo rectángulo :::");
        System.out.println("1. Introducir los dos catetos");
        System.out.println("2. Introducir un cateto y la hipotenusa");
        System.out.print("Elige una opción: ");
        int opcion = sc.nextInt();

        if (opcion < 1 || opcion > 2) {
            System.out.println("Opción inválida.");
        } else if (opcion == 1) {
            System.out.print("Introduce el primer cateto: ");
            double cateto1 = sc.nextDouble();
            System.out.print("Introduce el segundo cateto: ");
            double cateto2 = sc.nextDouble();

            if (cateto1 <= 0 || cateto2 <= 0) {
                System.out.println("Los lados deben ser mayores que cero.");
            } else {
                double hipotenusa = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
                System.out.printf("Hipotenusa = %.2f%n", hipotenusa);
            }
        } else {
            System.out.print("Introduce el cateto conocido: ");
            double cateto1 = sc.nextDouble();
            System.out.print("Introduce la hipotenusa: ");
            double hipotenusa = sc.nextDouble();

            if (cateto1 <= 0 || hipotenusa <= 0) {
                System.out.println("Los lados deben ser mayores que cero.");
            } else if (hipotenusa <= cateto1) {
                System.out.println("Triángulo no válido: la hipotenusa debe ser mayor que el cateto.");
            } else {
                double cateto2 = Math.sqrt(Math.pow(hipotenusa, 2) - Math.pow(cateto1, 2));
                System.out.printf("Cateto restante = %.2f%n", cateto2);
            }
        }

        System.out.println("Fin del programa.");

    }
    
}