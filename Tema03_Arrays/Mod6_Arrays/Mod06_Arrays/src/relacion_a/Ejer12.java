package relacion_a;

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
 * RELACIÓN:   [A]
 * EJERCICIO:  [12]
 * FECHA:      04/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa que cree un array de 10 enteros y luego muestre el
 * siguiente menú con distintas opciones: a. Mostrar valores. b. Introducir
 * valor. c. Salir. La opción ‘a’ mostrará todos los valores por pantalla.
 * La opción ‘b’ pedirá un valor V y una posición P, luego escribirá V en la
 * posición P del array. El menú se repetirá indefinidamente hasta que el
 * usuario elija la opción ‘c’ que terminará el programa.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String opcion;
        final int LONGITUD = 10;
        int numero, posicion;

        int [] numeros = new int [LONGITUD];

        do {
            System.out.println("::: MENÚ PRINCIPAL :::");
            System.out.println("· a. Mostrar valores.\n · b. Introducir valor.\n · c. Salir");
            System.out.println("Introduce una opción: ");
            opcion = sc.next().toLowerCase().trim();
            if (opcion != "a" || opcion != "b" || opcion != "c") {
                System.out.println("Opción incorrecta");
            } else {
                switch (opcion) {
                    case "a":
                        if (numeros.length == 0) {
                            System.out.println(">>> El array está vacío");
                        } else {
                            System.out.println(">>> Mostrando array:");
                            for (int num : numeros) {
                                System.out.print(num + "\t");
                            }
                        }
                        break;
                    case "b":
                        System.out.println(">>> Introduciendo un valor...");
                        System.out.println(">>> ¿Qué número (entero) quiere introducir?");
                        numero = sc.nextInt();
                        do {
                            System.out.println(">>> ¿En cuál posición introducirlo? (1-10):");
                            posicion = sc.nextInt();
                            if (posicion < 1 || posicion > 10) {
                                System.out.println("La posición debe estar entre 1 y 10.");
                            }
                        } while (posicion < 1 || posicion > 10);
                        numeros[posicion-1] == numero;
                        break;
                    case "c":

                        break;
                    default:
                        System.out.println("Opción incorrecta.");;
                }
            }
        } while (opcion != "c");

    } // main

} // class