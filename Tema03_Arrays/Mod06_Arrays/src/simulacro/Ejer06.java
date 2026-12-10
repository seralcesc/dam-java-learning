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
 * EJERCICIO:  [06]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Genera un array de 200 números enteros aleatorios comprendidos entre 0 y 49, ambos
 * incluidos. Después solicita un código de producto N. Indica cuántas veces aparece en
 * el array, la primera posición en la que se encuentra y la última. Si no aparece,
 * muestra un mensaje indicando que no hay existencias. No es obligatorio validar que N
 * esté dentro del intervalo de generación
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int codigo, cantidad;
        final int TOTAL = 200;
        int [] almacen = new int [TOTAL];
        cantidad = 0;

        for (int i = 0; i < almacen.length; i++) {
            almacen[i] = (int) (Math.random() * 50);
        }

        System.out.println("::: BUSCADOR :::");
        System.out.print("Introduce el código del producto: ");
        codigo = sc.nextInt();


        for (int i : almacen) {
            if (i == codigo) {
                cantidad ++;
            }
        }
        System.out.println();

        if (cantidad == 0) {
            System.out.println("No hay unidades de ese artículo.");
        } else {
            for (int i = 0; i < almacen.length; i++) {
                if (cantidad == 1 && almacen[i] == codigo) {
                    System.out.println("Hay " + cantidad + " unidad de ese artículo.");
                    System.out.println("Su posición es la " + (i+1));
                } else if (cantidad > 1 && almacen[i] == codigo) {
                    System.out.println("Hay " + cantidad + " unidades de ese artículo.");
                    System.out.println("Su primera posición es la " + (i+1));
                    break;
                }
            }
        }

        if (cantidad > 1) {
            for (int i = almacen.length-1; i >= 0; i--) {
                if (almacen[i] == codigo) {
                    System.out.println("Su última posición es la " + (i+1));
                    break;
                }
            }
        }


    } // main

} // class