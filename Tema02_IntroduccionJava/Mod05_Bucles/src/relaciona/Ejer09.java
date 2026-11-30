package relaciona;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [09]
 *
 * ENUNCIADO:
 * Realiza un programa que calcule y escriba la suma y el producto de los 10 primeros números
 * naturales.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer09 {

    public static void main(String[] args) {

        int suma, producto;
        suma = 0;
        producto = 1;

        for (int i = 1; i <= 10; i++) {
            suma += i;
            producto *= i;
        }

        System.out.printf("Resultados:%n · SUMA = %d.%n · PRODUCTO = %d.%n", suma, producto);

    } // main

} // class
