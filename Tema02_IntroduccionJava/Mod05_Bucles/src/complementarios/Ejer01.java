package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [01]
 *
 * ENUNCIADO:
 * Desarrollar un programa que permita por medio de la edad de una
 * persona, determinar la categoría en la que pertenece a raíz de la
 * siguiente tabla:
 * Rango de edad Categoría
 * 0 - 5 Infante
 * 6 - 10 Niño
 * 11 - 15 Pre adolescente
 * 16 - 18 Adolescente
 * 19 - 25 Pre adulto
 * 26 - 40 Adulto
 * 41 - 55 Pre anciano
 * 56+ Anciano
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edad;

        System.out.println("Introduce tu edad: ");
        edad = sc.nextInt();

        if (edad < 0 || edad > 120) {
            System.out.println("Edad introducida incorrecta.");
        } else {
            System.out.println("-- CATEGORÍA: --");
            if (edad <= 5) {
                System.out.println("INFANTE");
            } else if (edad <= 10) {
                System.out.println("NIÑO");
            } else if (edad <= 15) {
                System.out.println("PRE-ADOLESCENTE");
            } else if (edad <= 18) {
                System.out.println("ADOLESCENTE");
            } else if (edad <= 25) {
                System.out.println("PRE-ADULTO");
            } else if (edad <= 40) {
                System.out.println("ADULTO");
            } else if (edad <= 55) {
                System.out.println("PRE-ANCIANO");
            } else {
                System.out.println("ANCIANO");
            }
        }

    } // main

} // class
