package fernando;




/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [01]
 *
 * ENUNCIADO:
 * Declara dos variables enteras con valores 10 y 25. Intercambia sus valores sin usar una tercera
 * variable y muestra el resultado por consola.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */

public class Ejer01 {

    public static void main(String[] args) {
        int a, b;

        a = 10;
        b = 25;

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println(String.format("El nuevo valor de A es %d", a));
        System.out.println(String.format("El nuevo valor de B es %d", b));

    } // main

} // class