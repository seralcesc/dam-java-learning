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
 * EJERCICIO:  [05]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita un número entero N comprendido entre 1 y 15. Crea un array que contenga el
 * número 1 una vez, el 2 dos veces, el 3 tres veces, y así sucesivamente hasta
 * almacenar N exactamente N veces.
 * Debes calcular la longitud necesaria antes de crear el array y utilizar
 * obligatoriamente Arrays.fill() para rellenarlo.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, longitud, inicio, fin;

        do {
            System.out.println("Hasta que número quieres almacenar, entre 1 y 15): ");
            n = sc.nextInt();
            if (n < 0 || n > 15) {
                System.out.println("Tiene que ser entre 1 y 15 (a.i.).");
            }
        } while (n < 1 || n > 15);

        longitud = 0;
        inicio = 0;
        fin = 1;

        for (int i = 0; i <= n; i++) {
            longitud += i;
        }

        int [] numeros = new int [longitud];
        for (int i = 1; i <= n; i++) {
            Arrays.fill(numeros, inicio, fin, i);
            inicio = fin;
            fin = inicio + i + 1;
        }

        System.out.println(Arrays.toString(numeros));

    } // main

} // class