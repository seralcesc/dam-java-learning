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
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [03]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Desarrolla un programa que solicite el primer término V, la razón R y el número N de
 * términos de una progresión geométrica. Valida que N sea mayor que cero. Crea un array
 * de tipo double que almacene los N términos y muéstralos, junto con la suma total de
 * la progresión. El programa debe funcionar tanto con razones positivas como negativas
 * o fraccionarias.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        double v, r, suma;

        suma = 0;

        System.out.println("Introduce el valor inicial: ");
        v = sc.nextDouble();
        System.out.println("Introduce de la razón: ");
        r = sc.nextDouble();
        do {
            System.out.println("¿Cuántos números quieres guardar? ");
            n = sc.nextInt();
            if (n < 1) {
                System.out.println("La cantidad de números debe ser mayor de 0.");
            }
        } while (n < 1);

        double [] progresion = new double [n];

        for (int i = 0; i < progresion.length; i++) {
            progresion[i] = v * Math.pow(r, i);
            suma += progresion[i];
        }

        System.out.println(Arrays.toString(progresion));
        System.out.printf("Suma total: %.2f%n", suma);


    } // main

} // class