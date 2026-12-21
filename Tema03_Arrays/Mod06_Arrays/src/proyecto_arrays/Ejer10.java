package proyecto_arrays;

import java.util.Scanner;



/**
 * ================================================
 *              PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [PROYECTO ARRAYS]
 * EJERCICIO:  [10]
 * FECHA:      20/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un array de String con 4 productos y una matriz int[][] stock de 4 filas
 * (productos) por 3 columnas (almacenes). Rellena las unidades por teclado (sin
 * permitir negativos), muestra un informe por producto con el total de unidades
 * sumando los 3 almacenes e indica qué producto tiene mayor stock global.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] productos = {"Teclado", "Ratón", "Monitor", "Impresora"};
        int [][] stock = new int[productos.length][3];
        int total, mayorStock, posicion;

        total = 0;
        posicion = 0;
        mayorStock = 0;

        // rellenar stock
        System.out.println("INTRODUCCIÓN DE CANTIDADES:");
        for (int i = 0; i < stock.length; i++) {
            for (int j = 0; j < stock[i].length; j++) {
                do {
                    System.out.printf("Producto: %s | Almacén %d: ", productos[i], j+1);
                    stock[i][j] = sc.nextInt();
                    if (stock[i][j] < 0) {
                        System.out.println("La cantidad no puede ser negativa.");
                    }
                } while (stock[i][j] < 0);
            }
        }
        System.out.println();

        // mostrar stock
        System.out.println("INFORME DEL STOCK:");
        for (int i = 0; i < stock.length; i++) {
            total = 0;
            for (int j = 0; j < stock[i].length; j++) {
                total += stock[i][j];
            }
            System.out.printf("%s: %d unidades%n", productos[i], total);
            if (total > mayorStock) {
                mayorStock = total;
                posicion = i;
            }
        }
        System.out.println();

        System.out.println("MAYOR STOCK DISPONIBLE:");
        System.out.printf("Producto: %s | Total unidades: %d%n",
            productos[posicion], mayorStock);


    } // main

} // class