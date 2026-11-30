package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIO]
 * EJERCICIO: [21]
 *
 * ENUNCIADO:
 * Solicita dos palabras e indica si son iguales sin distinguir mayúsculas y minúsculas. Si no lo
 * son, indica cuál tiene más caracteres.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String a, b;

        System.out.println("Comparador de palabras");
        System.out.println("Palabra 1:");
        a = sc.nextLine().trim();
        System.out.println("Palabra 2:");
        b = sc.nextLine().trim();

        if (a.contains(" ") || b.contains(" ") || a.isBlank() || b.isBlank()) {
            System.out.println("Error. Has introducido palabras incompatibles.");
        } else {
            if (a.equalsIgnoreCase(b)) {
                System.out.println("Ambas palabras son iguales.");
            } else if (a.length() > b.length()) {
                System.out.println("La palabra con más carácteres es " + a);
            } else if (a.length() < b.length()) {
                System.out.println("La palabra con más carácteres es " + b);
            } else {
                System.out.println("Las dos palabras son distintas pero tienen la misma cantidad de caracteres");
            }
        }


    } // main

} // class
