package fernando;




/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [02]
 *
 * ENUNCIADO:
 * Convierte una temperatura de 36.6 grados Celsius a Farenheit (F=C*9/5+32) y a Kelvin (K=C+273.15)
 * Muestra los resultados por pantalla
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */

public class Ejer02 {

    public static void main(String[] args) {

        double temperatura, farenheit, kelvin;

        temperatura = 36.6;

        farenheit = temperatura * 9/5.0 + 32;
        kelvin = temperatura + 273.15;

        System.out.println(String.format("=== TEMPERATURA %.1fºC ===\n", temperatura));
        System.out.println(String.format("· FARENHEIT = %.2f", farenheit));
        System.out.println(String.format("· KELVIN = %.2f", kelvin));


    } // main

} // class