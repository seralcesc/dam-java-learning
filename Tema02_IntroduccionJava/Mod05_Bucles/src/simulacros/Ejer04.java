package simulacros;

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
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [SIMULACRO]
 * EJERCICIO: [04]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita una palabra y realiza las siguientes operaciones:
 * - Indica cuántas vocales y consonantes contiene.
 * - Cuenta cuántas veces aparece la primera letra.
 * - Muestra la palabra invertida.
 * - Determina si es capicúa, sin distinguir entre mayúsculas y minúsculas.
 *
 * Debes rechazar las cadenas vacías o formadas únicamente por espacios.
 * Puedes suponer que la palabra contiene solo letras del alfabeto español.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String palabra, vocales, auxiliar, inversa;
        char primeraLetra;
        int contador, contVocales, contConsonantes;

        System.out.println("Introduce una palabra: ");
        palabra = sc.nextLine();
        auxiliar = palabra.toLowerCase().trim();
        vocales = "aeiouáéíóú";
        inversa = "";
        contador = 0;
        contVocales = 0;
        contConsonantes = 0;

        if (palabra.isBlank()) {
            System.out.println("Palabra introducida incorrecta.");
        } else {
            primeraLetra = auxiliar.charAt(0);
            for (int i = auxiliar.length() - 1; i >= 0; i--) {
                inversa += auxiliar.charAt(i);
                if (primeraLetra == auxiliar.charAt(i)) {
                    contador++;
                }
                if (vocales.indexOf(auxiliar.charAt(i)) != -1) {
                    contVocales++;
                } else {
                    contConsonantes++;
                }
            }
            System.out.println(String.format("La palabra %s "
                    + "tiene %d vocales y %d consonantes.", palabra, contVocales, contConsonantes));
            System.out.println("La primera letra aparece " + contador + " veces.");
            System.out.println("Palabra invertida: " + inversa);

            if (auxiliar.equals(inversa)) {
                System.out.println("Son palabras capicúas (palíndromos).");
            } else {
                System.out.println("No son palabras capicúas (palíndromos).");
            }
        }
    } // main
} // class
