package fernando;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [FERNANDO]
 * EJERCICIO:  [37]
 * FECHA:      28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Escribe un programa que recibe como datos de entrada una hora expresada
 * en horas, minutos y segundos que nos calcula y escribe la hora, minutos
 * y segundos que serán, transcurrido un segundo.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer37 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int horas, minutos, segundos;

        System.out.println("Introduce horas, minutos y segundos: ");
        System.out.println("· Horas: ");
        horas = sc.nextInt();
        System.out.println("· Minutos: ");
        minutos = sc.nextInt();
        System.out.println("· Segundos: ");
        segundos = sc.nextInt();

        System.out.println(String.format("Hora introducida: "
                + "%02d:%02d:%02d", horas, minutos, segundos));

        if ((horas < 0 || horas > 23) ||
                (minutos < 0 || minutos > 59) ||
                (segundos < 0 || segundos > 59)) {
            System.out.println("Alguno de los parámetros introducidos son incorrectos.");
        } else {
            if (segundos < 59) {
                segundos += 1;
            } else {
                segundos = 0;
                if (minutos < 59) {
                    minutos += 1;
                } else {
                    minutos = 0;
                    if (horas < 23) {
                        horas += 1;
                    } else {
                        horas = 0;
                        }
                }
            }
            System.out.println(String.format("La hora pasada un segundo es: "
                    + "%02d:%02d:%02d", horas, minutos, segundos));
        }


    } // main

} // class