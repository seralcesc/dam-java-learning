package simulacro;

import java.util.Arrays;
import java.util.Scanner;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [10]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita el número N de ventas de una tienda, que debe ser mayor que cero. Crea un
 * array de tipo double y pide los importes de las N ventas, que no podrán ser
 * negativos. Calcula la media de ventas y crea un segundo array que contenga
 * únicamente los importes estrictamente superiores a esa media, sin posiciones
 * sobrantes. Muestra ambos arrays, la media y el número de ventas seleccionadas. Si
 * ninguna supera la media, el segundo array deberá tener longitud cero.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int ventas, contVentas, posicion;
        double importe, media;
        do {
            System.out.println("¿Cuántas ventas ha realizado la tienda?");
            ventas = sc.nextInt();
            if (ventas < 1) {
                System.out.println("La cantidad de ventas debe ser mayor que cero.");
            }
        } while (ventas < 1);
        double [] tienda = new double [ventas];

        importe = 0;
        contVentas = 0;
        posicion = 0;

        System.out.println("Introduce el importe de cada venta: ");
        for (int i = 0; i < tienda.length; i++) {
            do {
                System.out.print("Importe: ");
                tienda[i] = sc.nextDouble();
              if (tienda[i] < 0) {
                  System.out.println("Importe incorrecto.");
              }
            } while (tienda[i] < 0);
            importe += tienda[i];
        }

        media = importe/tienda.length;

        for (double d : tienda) {
            if (d > media) {
                contVentas ++;
            }
        }

        double [] ventasSuperiores = new double [contVentas];

        for (int i = 0; i < tienda.length; i++) {
            if (tienda[i] > media) {
                ventasSuperiores[posicion] = tienda[i];
                posicion ++;
            }
        }

        System.out.println("Ventas totales de la tienda: " + Arrays.toString(tienda));
        System.out.println("La media de las ventas ha sido de " + media + " €");
        System.out.println("Ventas superiores a la media: " + Arrays.toString(ventasSuperiores));
        System.out.println("El total de ventas seleccionadas es de: " + contVentas);



    } // main

} // class