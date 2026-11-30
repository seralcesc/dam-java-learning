package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [08]
 *
 * ENUNCIADO:
 * Crear 2 variables enteras, una llamada “Base” y la otra “Exponente”,
 * asignar valores a su criterio.
 * - Calcular la potencia utilizando el método Math.pow.
 * - Mostrar el resultado de la operación.
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer08 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int base, expo;
        double potencia;

        System.out.println("Introduce el valor de la base: ");
        base = sc.nextInt();
        System.out.println("Introduce el valor del exponente: ");
        expo = sc.nextInt();

        if (base == 0 && expo <= 0) {
            System.out.println("Error.");
        } else if (base == 0 && expo == 0) {
            System.out.println("Resultado = 0.");
        } else if (expo == 0) {
            System.out.println("Resultado = 1.");
        } else {
            potencia = Math.pow(base, expo);
            System.out.println("Resultado = " + potencia);

        }

    } // main

} // class
