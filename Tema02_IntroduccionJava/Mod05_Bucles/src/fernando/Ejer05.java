package fernando;

import java.util.Scanner;




/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [05]
 *
 * ENUNCIADO:
 * Escribe un programa JAVA que permita resolver una ecuación de segundo grado de la forma ax² + bx
 * + c = 0
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */

public class Ejer05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a, b, c, discriminante;

        System.out.println("Introduce el valor de A: ");
        a = sc.nextDouble();
        System.out.println("Introduce el valor de B: ");
        b = sc.nextDouble();
        System.out.println("Introduce el valor de C: ");
        c = sc.nextDouble();

        if (a == 0) {
            System.out.println("El valor de 'a' no puede ser 0 en una ecuación de segundo grado.");
        } else {

            discriminante = Math.pow(b, 2) - (4 * a * c);

            if (discriminante > 0) {
                double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
                double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
                System.out.println("La ecuación tiene dos soluciones reales:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            } else if (discriminante == 0) {
                double x = -b / (2 * a);
                System.out.println("La ecuación tiene una única solución real:");
                System.out.println("x = " + x);
            } else {
                System.out.println("La ecuación no tiene soluciones reales (el discriminante es negativo).");
            }
        }



    } // main

} // class