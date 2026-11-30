package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [19]
 *
 * ENUNCIADO:
 * Solicita una frase y genera una cadena nueva con el mismo contenido, pero sin espacios. Intenta
 * resolverlo recorriendo el texto con un for y concatenando caracteres, sin utilizar replace().
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer19 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto, sinespacios;

        System.out.println("Escribe una frase: ");
        texto = sc.nextLine();

        sinespacios = "";

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != ' ') {
                sinespacios += texto.charAt(i);
            }
        }
        System.out.println("Texto sin espacios:\n" + sinespacios);
    } // main

} // class
