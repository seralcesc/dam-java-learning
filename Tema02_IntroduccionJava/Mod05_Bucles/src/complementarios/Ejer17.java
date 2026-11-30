package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [17]
 *
 * ENUNCIADO:
 * Solicita un texto y muestra por separado cuántas vocales, consonantes, cifras numéricas y
 * espacios contiene
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer17 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contVocales, contConsonantes, contCifras, contEspacios;
        String cifras, consonantes, vocales, texto;

        cifras = "1234567890";
        consonantes = "bcdfghjklmnñpqrstvwxyz";
        vocales = "aeiouáéíóóàèìòùü";

        contCifras = 0;
        contConsonantes = 0;
        contVocales = 0;
        contEspacios = 0;

        System.out.println("Introduce una palabra o un texto: ");
        texto = sc.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            if (cifras.indexOf(texto.charAt(i)) != -1) {
                contCifras++;
            } else if (vocales.indexOf(texto.toLowerCase().charAt(i)) != -1) {
                contVocales++;
            } else if (consonantes.indexOf(texto.toLowerCase().charAt(i)) != -1) {
                contConsonantes++;
            } else if (texto.charAt(i) == ' ') {
                contEspacios++;
            }
        } // for

        System.out.printf("El texto tiene %d vocales.%n", contVocales);

        System.out.printf("El texto tiene %d consonantes.%n", contConsonantes);

        System.out.printf("El texto tiene %d cifras.%n", contCifras);

        System.out.printf("El texto tiene %d espacios.%n", contEspacios);

    } // main

} // class
