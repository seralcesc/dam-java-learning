package fernando;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [04]
 *
 * ENUNCIADO:
 * Calcula el área y el perímetro de un círculo de radio 7.5 usando Math.PI. Muestra los
 * resultados con 4 decimales.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer04 {

    public static void main(String[] args) {

        double area, radio, perimetro;

        radio = 7.5;

        area = Math.PI * Math.pow(radio, 2);
        perimetro = 2 * Math.PI * radio;

        System.out.println(String.format("Área del círculo = %.2f", area));
        System.out.println(String.format("Perímetro del círculo = %.2f", perimetro));
    } // main

} // class
