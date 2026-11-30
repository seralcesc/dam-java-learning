package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [12]
 *
 * ENUNCIADO:
 * Realiza un programa que calcule el valor A elevado a B (A^B) sin hacer uso del operador de
 * potencia (^), siendo A y B valores introducidos por teclado, y luego muestre el resultado por
 * pantalla.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double base, resultado;
        int expo;

        resultado = 0;

        System.out.println("Introduce el valor de la base: ");
        base = sc.nextDouble();
        System.out.println("Introduce el valor del exponente: ");
        expo = sc.nextInt();

//        if (base == 0 && expo <= 0) {
//            System.out.println("Operación no definida.");
//        } else if (base == 0) {
//            resultado = 0;
//        } else if (expo == 0) {
//            resultado = 1;
//        } else if (expo < 0) {
//            resultado = 1;
//            int expoPositivo = Math.abs(expo);
//            double producto = 1;
//            for (int i = 1; i <= expoPositivo; i++) {
//                producto *= base;
//            }
//            resultado = 1.0 / producto;
//        } else {
//            resultado = 1;
//            for (int i = 1; i <= expo; i++) {
//                resultado *= base;
//            }
//        }
//


        if (base == 0 && expo <= 0) {
            System.out.println("Operación no definida.");
        } else if (base == 0) {
            resultado = 0;
        } else if (expo == 0) {
            resultado = 1;
        } else {
            resultado = Math.pow(base, expo);
        }

        if (!(base == 0 && expo <= 0)) {
            System.out.printf("El resultado de calcular %.2f elevado a %d es: %.2f%n", base, expo,
                    resultado);
        }
    } // main

} // class
