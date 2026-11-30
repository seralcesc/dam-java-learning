package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [10]
 *
 * ENUNCIADO:
 * Realiza un programa que lea una secuencia de notas (con valores que van de 0 a 10) que
 * termina con el valor -1 y nos dice si hubo o no alguna nota con valor 10.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        boolean congratulations;

        congratulations = false;
        nota = 0;

        do {
            System.out.println("Introduzca sus notas (-1 para salir): ");
            nota = sc.nextInt();
            if (nota < -1 || nota > 10) {
                System.out.println("Valor introducido incorrecto.");
            } else if (nota == 10) {
                congratulations = true;
            }
        } while (nota != -1);

        if (congratulations) {
            System.out.println("Enhorabuena, obtuviste un 10.");
        }
        System.out.println("FIN DEL PROGRAMA");

    } // main

} // class
