package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [16]
 *
 * ENUNCIADO:
 * Solicita una palabra o texto breve y determina cuántas consonantes contiene. No debes contar
 * vocales, espacios, números ni signos de puntuación.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto, consonantes, textoMinusculas;
        int contador;

        System.out.println("-- CONTADOR DE CONSONANTES --");
        System.out.println("Introduce el texto: ");
        texto = sc.nextLine();

        consonantes = "bcdfghijklmnñpqrstvwxyz";
        textoMinusculas = texto.toLowerCase();
        contador = 0;

        for (int i = 0; i < textoMinusculas.length(); i++) {
            if (consonantes.indexOf(textoMinusculas.charAt(i)) != -1) {
                contador++;
            }
        }

        System.out.println(String.format("El texto contiene %d consonantes.", contador));

    } // main

} // class
