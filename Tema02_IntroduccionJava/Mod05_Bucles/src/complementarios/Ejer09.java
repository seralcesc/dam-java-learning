package complementarios;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [09]
 *
 * ENUNCIADO:
 * Desarrolla un programa que permita invertir la palabra “Programación”.
 * El resultado debe ser “nóicamargorP”.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer09 {

    public static void main(String[] args) {
        String texto;

        texto = "Programación";

        for (int i = texto.length()-1; i >= 0; i--) {
            System.out.print(texto.charAt(i));
        }
        System.out.println();


    } // main

} // class
