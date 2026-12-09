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
 * EJERCICIO:  [09]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un array de 10 enteros, inicialmente con todas sus posiciones a cero. Implementa
 * un menú que se repita hasta que el usuario seleccione salir: opción 1, mostrar el
 * array; opción 2, introducir un valor entero en una posición elegida por el usuario
 * (posiciones de 1 a 10); opción 3, intercambiar los valores de dos posiciones
 * seleccionadas; opción 4, mostrar el mayor valor almacenado y su primera
 * posición; opción 5, salir. Valida las opciones del menú y las posiciones seleccionadas.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer09 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int LONGITUD = 10;
        int [] enteros = new int [LONGITUD];
        int opcion, mayor, aux, num, pos, pos1, pos2;

        mayor = -Integer.MIN_VALUE;

        do {
            System.out.println("::: MANEJO DE ARRAYS :::");
            System.out.println("Elige una opción:");
            System.out.println("1. Mostrar array");
            System.out.println("2. Introducir un número en la posición (1-10) a elegir");
            System.out.println("3. Intercambiar dos valores existentes");
            System.out.println("4. Mostrar el número mayor almacenado");
            System.out.println("5. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println(Arrays.toString(enteros));
                    break;
                case 2:
                    System.out.println("¿Qué número quieres introducir?");
                    num = sc.nextInt();
                    do {
                        System.out.println("¿En qué posición?");
                        pos = sc.nextInt();
                        if (pos < 1 || pos > 10) {
                            System.out.println("Recuerda: entre 1 y 10");
                        }
                    } while (pos < 1 || pos > 10);
                    enteros[pos-1] = num;
                    break;
                case 3:
                    do {
                        System.out.println("¿Qué dos posiciones quieres intercambiar?");
                        System.out.println("Posición 1:");
                        pos1 = sc.nextInt();
                        System.out.println("Posición 2:");
                        pos2 = sc.nextInt();
                        if ((pos1 < 1 || pos1 > 10) && (pos2 < 1 || pos2 > 10)) {
                            System.out.println("Las posiciones deben estar entre 1 y 10");
                        }
                    } while ((pos1 < 1 || pos1 > 10) || (pos2 < 1 || pos2 > 10));
                    aux = enteros[pos1-1];
                    enteros[pos1-1] = enteros[pos2-1];
                    enteros[pos2-1] = aux;
                    break;
                case 4:
                    mayor = enteros[0];
                    for (int i = 0; i < enteros.length; i++) {
                        mayor = Math.max(enteros[i], mayor);
                    }
                    System.out.println("El número mayor es: " + mayor);
                    for (int i = 0; i < 10; i++) {
                        if (enteros[i] == mayor) {
                            System.out.println("Está en la posición: " + (i+1));
                            break;
                        }
                    }
                    break;
                case 5:
                    System.out.println("Hasta la próxima");
                    break;
                default:
                    System.out.println("Opción no disponible");
            }
        } while (opcion != 5);



    } // main

} // class