package complementarios;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [14]
 *
 * ENUNCIADO:
 * Generar 2 números con decimales aleatorios entre 1 y 50, que serán
 * almacenados en dos variables.
 * - Redondear las dos variables anteriormente creadas por medio del método
 * Math.round, Math.floor o Math.ceil.
 * - Calcular el número mayor por medio de Math.max.
 * - Mostrar el número mayor entre ambas variables.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer14 {

    public static void main(String[] args) {
        double a, b, max;

        a = (Math.random() * 49) + 1;
        b = (Math.random() * 49) + 1;

        System.out.println(String.format("\t%f\t%f", a, b));
        System.out.println(String.format("Round:  %d\t\t%d", Math.round(a), Math.round(b)));
        System.out.println(String.format("Floor:  %f\t%f", Math.floor(a), Math.floor(b)));
        System.out.println(String.format("Ceil:   %f\t%f", Math.ceil(a), Math.ceil(b)));
        System.out.println();

        max = Math.max(a, b);
        System.out.println(String.format("Número máximo: %f", max));
    } // main

} // class
