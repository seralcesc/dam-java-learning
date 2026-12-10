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
 * EJERCICIO:  [11]
 * FECHA:      10/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * 1. Solicita al usuario el primer término V, la razón R y el número de términos N de
 * una progresión geométrica.
 * 2. Valida que N sea mayor que cero.
 * 3. Crea un array que almacene los N términos de la progresión.
 * 4. Muestra la progresión completa.
 * 5. Calcula y muestra la suma de todos sus términos.
 * 6. Muestra el valor máximo y mínimo de la progresión y sus posiciones.
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        double r, v, suma, max, min, pos1, pos2;

        suma = 0;
        max = -1;
        min = -1;
        pos1 = 0;
        pos2 = 0;

        System.out.println("Introduce el valor inicial");
        v = sc.nextDouble();
        System.out.println("Introduce la razón");
        r = sc.nextDouble();
        do {
            System.out.println("Di cuantos términos quieres");
            n = sc.nextInt();
            if (n < 1) {
                System.out.println("Debe ser mayor de 0");
            }
        } while (n < 1);

        double [] progresion = new double [n];

        for (int i = 0; i < progresion.length; i++) {
            progresion[i] = (v * Math.pow(r, i));
            suma += progresion[i];
        }

        for (int i = 0; i < progresion.length; i++) {
            if (i == 0) {
                min = progresion[i];
                max = progresion[i];
            } else {
                if (progresion[i] < min) {
                    min = progresion[i];
                    pos1 = i;
                }
                if (progresion[i] > max) {
                    max = progresion[i];
                    pos2 = i;
                }
            }
        }

        System.out.println(Arrays.toString(progresion));
        System.out.println("La suma de sus términos es: " + suma);
        System.out.println("El término menor es: " + min);
        System.out.println("Y está en la posición: " + pos1);
        System.out.println("El término mayor es: " + max);
        System.out.println("Y está en la posición: " + pos2);

    } // main

} // class