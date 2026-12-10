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
 * EJERCICIO:  [14]
 * FECHA:      10/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * 1. Solicita un número entero N comprendido entre 1 y 15.
 * 2. Calcula la longitud necesaria para crear una secuencia donde el número 1 aparezca
 * una vez, el 2 dos veces, y así sucesivamente hasta que N aparezca N veces.
 * 3. Crea el array y rellénalo utilizando obligatoriamente Arrays.fill().
 * 4. Muestra la secuencia completa.
 * 5. Crea un segundo array con los mismos valores, pero en orden inverso.
 * 6. Compara ambos arrays e indica si son iguales.
 * 7. Muestra cuántas posiciones contienen el valor N
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer14 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int longitud, n, inicio, fin;

        do {
            System.out.println("Hasta que número quieres almacenar, entre 1 y 15): ");
            n = sc.nextInt();
            if (n < 1 || n > 15) {
                System.out.println("Tiene que ser entre 1 y 15 (a.i.).");
            }
        } while (n < 1 || n > 15);

        longitud = 0;
        inicio = 0;
        fin = 1;

        for (int i = 0; i <= n ; i++) {
            longitud += i;
        }


        int[] numeros = new int[longitud];
        int[] inverso = new int[longitud];

        for (int i = 1; i <= n; i++) {
            Arrays.fill(numeros, inicio, fin, i);
            inicio = fin;
            fin = inicio + i + 1;
        }

        System.out.println(Arrays.toString(numeros));

        for (int i = 0; i < inverso.length; i++) {
            inverso[i] = numeros[numeros.length-1-i];
        }

        if (Arrays.equals(numeros, inverso)) {
            System.out.println("Son arrays iguales");
        } else {
            System.out.println("No son arrays iguales");
        }

        System.out.println("El número N aparece " + n + " veces");


    } // main

} // class