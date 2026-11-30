package complementarios;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [18]
 *
 * ENUNCIADO:
 * Solicita una palabra y una letra. Muestra las posiciones de la primera y la
 * última aparición de esa letra. Si no aparece, informa al usuario.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto, letra, letraMinuscula, textoMinuscula;
        int primera, ultima;

        System.out.println("Introduce una palabra: ");
        texto = sc.nextLine().trim();
        System.out.println("Y ahora la letra a buscar: ");
        letra = sc.next();

        if (texto.isEmpty() || texto.contains(" ")) {
            System.out.println("Error, introduce una palabra");
        } else if (letra.length() != 1) {
            System.out.println("Error, introduce exactamente una letra.");
        } else {
            textoMinuscula = texto.toLowerCase().trim()
                    .replace('á', 'a')
                    .replace('é', 'e')
                    .replace('í', 'i')
                    .replace('ó', 'o')
                    .replace('ú', 'u')
                    .replace('ü', 'u');

            letraMinuscula = letra.toLowerCase().trim()
                    .replace('á', 'a')
                    .replace('é', 'e')
                    .replace('í', 'i')
                    .replace('ó', 'o')
                    .replace('ú', 'u')
                    .replace('ü', 'u');

            primera = textoMinuscula.indexOf(letraMinuscula);
            ultima = textoMinuscula.lastIndexOf(letraMinuscula);

            if (primera == -1) {
                System.out.println(
                        String.format("La palabra introducida no contiene la letra %s", letra));
            } else {
                System.out.println(String.format("· Primera posicion: %d\n· Última posición: %d\n",
                        primera + 1, ultima + 1));
            }
        }



    } // main

} // class
