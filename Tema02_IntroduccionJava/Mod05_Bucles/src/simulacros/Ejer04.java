package simulacros;

import java.util.Scanner;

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
