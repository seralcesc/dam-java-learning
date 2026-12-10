package simulacro;

import java.util.Scanner;
import java.util.Arrays;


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
 * EJERCICIO:  [07]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita las puntuaciones de 10 participantes de una competición. Cada puntuación debe
 * ser un entero comprendido entre 0 y 500. Repite la petición de cualquier puntuación
 * incorrecta. Una vez introducidos todos los datos, muestra el ranking de mayor a menor,
 * indicando el puesto y los puntos obtenidos. También debes mostrar cuántos
 * participantes han alcanzado al menos 250 puntos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer07 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int PARTICIPANTES = 10;
        final int CORTE = 250;
        int [] tablaPuntuaciones = new int [PARTICIPANTES];
        int cantidad;

        cantidad = 0;

        System.out.println("||| REGISTRO DE PUNTUACIONES |||");
        for (int i = 0; i < tablaPuntuaciones.length; i++) {
            do {
                System.out.println("Puntuación Jugador " + (i+1));
                tablaPuntuaciones[i] = sc.nextInt();
                if (tablaPuntuaciones[i] < 0 || tablaPuntuaciones[i] > 500) {
                    System.out.println("Puntuación introducida incorrecta.");
                }
            } while (tablaPuntuaciones[i] < 0 || tablaPuntuaciones[i] > 500);
            if (tablaPuntuaciones[i] >= CORTE) {
                cantidad ++;
            }
        }

        Arrays.sort(tablaPuntuaciones);

        System.out.println("=== CLASIFICACIÓN ===");
        System.out.println();
        System.out.println("POS.\t\tPUNTOS");
        for (int i = 0; i <tablaPuntuaciones.length; i++) {
            System.out.printf("%-3s\t\t%s%n", (i+1), tablaPuntuaciones[tablaPuntuaciones.length-i-1]);
        }
        System.out.println();

        System.out.printf("Superan los %d puntos, %d participantes%n", CORTE, cantidad);
    } // main

} // class