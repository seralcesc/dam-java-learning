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
 * EJERCICIO:  [02]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita dos números enteros A y B, siendo A menor o igual que B. Crea un array que
 * contenga todos los números enteros comprendidos entre A y B, ambos incluidos.
 * Muéstralo en el mismo orden y después en orden inverso, sin modificar sus valores
 * originales. Debe funcionar también con números negativos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, longitud;
        int [] enteros;

        do {
            System.out.println("Introduce A:");
            a = sc.nextInt();
            System.out.println("Introduce B:");
            b = sc.nextInt();
            if (a > b){
                System.out.println("A debe ser menor o igual que B");
            }
        } while (a > b);

        // Calcular la longitud y crear el array
        longitud = b - a + 1;
        enteros = new int[longitud];

        // Rellenar el array desde A hasta B
        for (int i = 0; i < enteros.length; i++) {
            enteros[i] = a + i;
        }

        // Mostrar en orden original
        System.out.println("Orden original: " + Arrays.toString(enteros));

        // Mostrar en orden inverso sin modificar el array
        System.out.print("Orden inverso: [");

        for (int i = enteros.length - 1; i >= 0; i--) {
            System.out.print(enteros[i]);

            if (i > 0) {
                System.out.print(", ");
            }
        }

        System.out.println("]");




    } // main

} // class