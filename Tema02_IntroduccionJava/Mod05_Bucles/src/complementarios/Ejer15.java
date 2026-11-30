package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [14]
 *
 * ENUNCIADO:
 * Solicita una palabra y una letra al usuario. Muestra cuántas veces aparece esa letra en la
 * palabra, sin distinguir entre mayúsculas y minúsculas.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer15 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String palabra, letra, palabraMinuscula, letraMinuscula;
        int contador;

        System.out.println("Introduce una palabra: ");
        palabra = sc.next();
        palabraMinuscula = palabra.toLowerCase();

        System.out.println("Indica la letra a buscar: ");
        letra = sc.next();
        letraMinuscula = letra.toLowerCase();

        contador = 0;

        for (int i = 0; i < palabraMinuscula.length(); i++) {
            if (palabraMinuscula.charAt(i) == letraMinuscula.charAt(0)) {
                contador++;
            }
        }
        if (contador == 0) {
            System.out.println(String.format("La palabra %s no contiene esa letra",
                    palabra.toUpperCase()));
        } else {
            System.out.println(String.format("La palabra %s tiene %d %s.", palabra.toUpperCase(),
                    contador, letra.toUpperCase()));
        }

    } // main

} // class
