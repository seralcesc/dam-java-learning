package simulacro;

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
 * EJERCICIO:  [12]
 * FECHA:      10/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * 1. Genera un array de 100 números enteros aleatorios comprendidos entre 0 y 99, ambos
 * incluidos.
 * 2. Solicita al usuario un número entero N.
 * 3. Muestra cuántas veces aparece en el array.
 * 4. Indica la primera y última posición donde aparece. Si no aparece, muestra un mensaje.
 * 5. Calcula la media de todos los elementos.
 * 6. Muestra cuántos elementos son superiores a la media y cuántos inferiores. Los
 * iguales no secontarán en ninguno de los dos grupos.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer12 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, cont, primero, ultimo, suma, superiores, inferiores;
        double media;

        int [] secuencia = new int[100];
        cont = 0;
        primero = 0;
        ultimo = 0;
        suma = 0;
        superiores = 0;
        inferiores = 0;

        System.out.println("¿Qué número buscas?");
        n = sc.nextInt();

        for (int i = 0; i < secuencia.length; i++) {
            secuencia[i] = (int) (Math.random()*100);
            if(n == secuencia[i]){
                cont ++;
            }
            suma += secuencia[i];
        }

        media = (double) suma / secuencia.length;

        System.out.println("La media es de " + media);

        for (int numero : secuencia) {
            if (numero > media) {
                superiores++;
            } else if (numero < media) {
                inferiores++;
            }
        }

        if (cont == 0) {
            System.out.println("El término buscado no aparece en la secuencia de números");
        } else if (cont == 1) {
            for (int i = 0; i < secuencia.length; i++) {
                if (secuencia[i] == n) {
                    primero = i;
                    break;
                }
            }
            System.out.println("El término aparece una vez, en la posición " + primero);
        } else {
            for (int i = 0; i < secuencia.length; i++) {
                if (secuencia[i] == n){
                    primero = i;
                    break;
                }
            }
            for (int i = secuencia.length-1; i >= 0; i++) {
                if (secuencia[i] == n){
                    ultimo = i;
                    break;
                }
            }
            System.out.println("Su primera posición es " + primero);
            System.out.println("Su última posición es " + ultimo);
        }

    } // main

} // class