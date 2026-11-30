package fernando;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [FERNANDO]
 * EJERCICIO: [03]
 *
 * ENUNCIADO:
 * Dado un total de 86523, desglósalo en horas, minutos y segundos restantes
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer03 {

    public static void main(String[] args) {

        int horas, minutos, segundos, resto, cantidad;

        cantidad = 86523;

        horas = cantidad / 3600;

        resto = cantidad % 3600;

        minutos = resto / 60;

        segundos = resto % 60;

        System.out.println("SEGUNDOS A TRANSFORMAR: " + cantidad);

        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundos);

    } // main

} // class
