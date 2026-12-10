package simulacro;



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
 * EJERCICIO:  [08]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un array de 100 enteros aleatorios comprendidos entre -20 y 20, ambos incluidos.
 * Determina cuántos son positivos, cuántos negativos y cuántos son cero. Calcula por
 * separado la suma de los positivos y la suma de los negativos. Finalmente muestra qué
 * valor absoluto es mayor: el de la suma positiva o el de la suma negativa, o indica si
 * coinciden.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer08 {

    public static void main(String[] args) {

        final int CANTIDAD = 100;
        final int MIN = -20;
        final int MAX = 20;
        int [] numeros =  new int [CANTIDAD];
        int absoluto, sumaPositivos, sumaNegativos, contadorPositivos, contadorNegativos, contadorCeros;

        contadorCeros = 0;
        contadorNegativos = 0;
        contadorPositivos = 0;
        sumaNegativos = 0;
        sumaPositivos = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random()*(MAX-MIN+1))+MIN;
            if (numeros[i] == 0) {
                contadorCeros ++;
            } else if (numeros[i] < 0) {
                contadorNegativos ++;
                sumaNegativos += numeros[i];
            } else {
                contadorPositivos ++;
                sumaPositivos += numeros[i];
            }
        }

        for (int numero : numeros) {
            System.out.println(numero);
        }

        absoluto = Math.abs(sumaNegativos);

        System.out.println("Números positivos:" + contadorPositivos);
        System.out.println("Números negativos: " + contadorNegativos);
        System.out.println("Cantidad de ceros: " + contadorCeros);
        System.out.println("La suma de los números positivos es: " + sumaPositivos);
        System.out.println("La suma de los números negativos es: " + sumaNegativos);
        if (sumaPositivos > absoluto) {
            System.out.println("La suma de los positivos es mayor que el absoluto de los negativos.");
        } else if (absoluto > sumaPositivos) {
            System.out.println("El absoluto de los negativos es mayor que la suma de los positivos.");
        } else {
            System.out.println("Ambos absolutos son iguales.");
        }



    } // main

} // class