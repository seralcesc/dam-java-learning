package fernando;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [09]
 * FECHA: [14/11/2026]
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicitar dos números y decir si uno es múltimo de otro
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer09 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b;
        System.out.println("Escribe dos números: ");
        System.out.println("Número 1: ");
        a = sc.nextInt();
        System.out.println("Número 2: ");
        b = sc.nextInt();

        if (a == 0 || b == 0) {
            System.out.println("Ninguno de los números puede ser el 0.");
        } else {
            if (a % b == 0) {
                System.out.println(String.format("El número %d es múltiplo de %d", a, b));
            } else if (b % a == 0) {
                System.out.println(String.format("El número %d es múltiplo de %d", b, a));
            } else {
                System.out.println("No son múltiplos el uno del otro.");
            }
        }

    } // main

} // class
