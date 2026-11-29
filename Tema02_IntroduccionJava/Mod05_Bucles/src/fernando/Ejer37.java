package fernando;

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