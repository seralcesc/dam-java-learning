package simulacro;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [01]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que solicite al usuario las temperaturas registradas durante 12 días
 * y las almacene en un array de tipo double. Una vez introducidas, deberá mostrar la
 * temperatura media, la máxima, la mínima y cuántos días estuvieron por encima de la
 * media. Los días cuya temperatura coincida exactamente con la media no se considerarán
 * superiores.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int DIAS = 12;
        double [] temperaturas = new double [DIAS];
        double max, min, media, suma;
        int superanMedia;

        media = 0;
        superanMedia = 0;
        suma = 0;
        min = Double.MAX_VALUE;
        max = -Double.MAX_VALUE;

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Registra la temperatura del día " + (i+1) + " : ");
            temperaturas[i] = sc.nextDouble();
            suma += temperaturas[i];
                min = Math.min(min, temperaturas[i]);
                max = Math.max(max, temperaturas[i]);
        }

        media = suma / temperaturas.length;
        for (double temperatura : temperaturas) {
            if (temperatura > media) {
                superanMedia ++;
            }
        }

        System.out.println("::: ESTADÍSTICAS :::");
        System.out.printf("Temperatura media: %.2f ºC%n", media);
        System.out.println("Temperatura mínima registrada: " + min + " ºC");
        System.out.println("Temperatura máxima registrada: " + max + " ºC");
        System.out.println("Días que superan la temperatura media: " + superanMedia);



    } // main

} // class