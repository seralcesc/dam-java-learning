package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [X]
 * RELACIÓN: [X]
 * EJERCICIO: [XX]
 *
 * ENUNCIADO:
 * Desarrollar un programa que permita determinar la cantidad de cifras
 * de un número X teniendo en cuenta que el número únicamente puede
 * tener 4 cifras. Mostrar un mensaje por defecto si el número supera las
 * 4 cifras.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, evaluacion;
        String texto;

        System.out.println("·· CONTADOR DE CIFRAS ··");
        System.out.println("Introduce una cantidad:");
        num = sc.nextInt();

        if (num < 0) {
            num = Math.abs(num);
        }

        texto = String.valueOf(num);
        evaluacion = texto.length();

        switch (evaluacion) {
            case 1:
                System.out.println("El número tiene 1 cifra.");
                break;
            case 2:
            case 3:
            case 4:
                System.out.printf("El número tiene %d cifras.%n", evaluacion);
                break;
            default:
                System.out.println("El número supera las 4 cifras.");
        }

    } // main

} // class
