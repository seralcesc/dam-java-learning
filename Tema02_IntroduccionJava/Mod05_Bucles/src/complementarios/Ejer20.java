package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [20]
 *
 * ENUNCIADO:
 * Solicita una frase y genera una nueva cadena en la que todas las vocales se sustituyan por un
 * asterisco (*). Conserva consonantes, espacios y signos de puntuación.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer20 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto, resultado, vocales;

        System.out.println("Introduce un texto para transformar: ");
        texto = sc.nextLine();
        vocales = "aeiouáéíóúáÉÍÓÚAEIOUüÜ";

        resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            if (vocales.indexOf(texto.charAt(i)) != -1) {
                resultado += "*";
                continue;
            }
            resultado += texto.charAt(i);
        }

        System.out.println(resultado);


    } // main

} // class
