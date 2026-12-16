package proyecto_arrays;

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
 * EJERCICIO:  [04]
 * FECHA:      16/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita por teclado 7 palabras y guárdalas en un array de String. Muestra cuál es la
 * palabra más larga (y su longitud) y cuál es la más corta. Si hay empate en longitud
 * máxima, muestra la primera que apareció.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int posicionLarga, posicionCorta, longitudLarga, longitudCorta;
        String palabraLarga, palabraCorta, palabra;
        final int TOTAL_PALABRAS = 7;
        String [] contenedor = new String [TOTAL_PALABRAS];

        posicionLarga = 0;
        posicionCorta = 0;
        longitudLarga = 0;
        longitudCorta = 0;
        palabraLarga = "";
        palabraCorta = "";


        System.out.println("Introduce las palabras: ");
        for (int i = 0; i < contenedor.length; i++) {
            System.out.println("Palabra " + (i+1) + ": ");
            contenedor[i] = sc.next().trim();
            if (i == 0){
                posicionLarga = i;
                posicionCorta = i;
                longitudLarga = contenedor[i].length();
                longitudCorta = contenedor[i].length();
                palabraLarga = contenedor[i];
                palabraCorta = contenedor[i];

            } else {
                if (contenedor[i].length() == palabraLarga.length()) {
                    posicionLarga = i;
                    longitudLarga = contenedor[i].length();
                    palabraLarga = contenedor[i];
                } else if (contenedor[i].length() > palabraLarga.length()) {
                    posicionLarga = i;
                    longitudLarga = contenedor[i].length();
                    palabraLarga = contenedor[i];
                } else {
                    posicionCorta = i;
                    longitudCorta = contenedor[i].length();
                    palabraCorta = contenedor[i];
                }
            }
        }

    } // main

} // class