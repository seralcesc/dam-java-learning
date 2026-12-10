package simulacro;

import java.util.Arrays;
import java.util.Scanner;



// <editor-fold defaultstate="collapsed" desc="RECORDATORIOS NETBEANS / JAVA">
/*
 * ========== RECORDATORIOS NETBEANS / JAVA ==========
 *
 * EDICIÓN:
 * --------
 * Home + Shift + End   : Seleccionar línea completa
 * Alt + Shift + Flecha : Desplazar línea seleccionada
 * Ctrl + E             : Eliminar línea actual
 * Ctrl + 7             : Comentar o descomentar (Tambiém Ctrl + Shift + C)
 * Alt + Shift + F      : Formatear y aplicar sangría
 * Ctrl + R             : (sobre la variable) Cambia el nombre a todas las variables iguales
 *
 * AYUDAS:
 * -------
 * Ctrl + Shift + I   : Corregir y añadir imports
 * Alt + Shift + I    : Importar clase seleccionada
 * Ctrl + Espacio     : Autocompletado
 * Alt + Insert       : Generar código
 * Shift + F6         : Ejecutar archivo actual
 * scaner + Tab       : Crear Scanner sc con import automático
 *
 * STRING.FORMAT:
 * --------------
 * println()        | System.out.println("Texto" + variable);       |    Mostrar texto y valores
 * printf()         | System.out.printf("Texto %.2f%n", variable);  |    Mostrar texto con formato
 * String.format()	| String.format("Texto %.2f", variable);        |    Crear un String formateado
 *
 * %d       entero
 * %f       decimal (6 decimales por defecto)
 * %.1f     decimal (con 1 decimal)
 * %.2f     decimal (con 2 decimales)
 * %03d     Mínimo 3 posiciones, rellenando con ceros	(005)
 * %s       cadena de texto
 * %c       char
 * %n       salto de linea (printf no lo hace por defecto)
 * \t       tabulación
 * \n       Salto de línea (print o println)
 * \'       Mostrar comilla simple '
 * %%       muestra el símbolo %
 * \"       \"Teclado\" => "Teclado"
 *
 * ARRAYS:
 * -------
 * java.util.Arrays
 *
 * ELIMINAR ESTE BLOQUE ANTES DE ENTREGAR.
 * ====================================================
 */
// </editor-fold>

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