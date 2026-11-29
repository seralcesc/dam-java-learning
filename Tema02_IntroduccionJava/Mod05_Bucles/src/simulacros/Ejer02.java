package simulacros;

import java.util.Scanner;


/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [02]
 * FECHA:      28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Solicita números enteros hasta que el usuario introduzca 0.
 *
 * Al finalizar, muestra:
 * - Cantidad de números positivos y negativos.
 * - Suma de todos los números introducidos, excluyendo el cero final.
 * - Media de los positivos.
 * - Número mayor y número menor introducidos.
 * Si el usuario introduce directamente 0, el programa deberá indicarlo sin
 * mostrar medias inexistentes.
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numero, contPos, contNeg, cont, suma, sumaPos, mayor, menor;
        double mediaPos;

        cont = 0;
        contNeg = 0;
        contPos = 0;
        suma = 0;
        sumaPos = 0;
        mayor = 0;
        menor = 0;

        do {
            System.out.println("Introduce un número (0.Salir):");
            numero = sc.nextInt();
            if (numero == 0) {
                System.out.println("Fin del programa.");
            } else {
                cont += 1;
                if (numero < 0) {
                    contNeg ++;
                } else {
                    contPos ++;
                    sumaPos += numero;
                }
                suma += numero;

                if (cont == 1) {
                    mayor = numero;
                    menor = numero;
                } else {
                    mayor = Math.max(mayor, numero);
                    menor = Math.min(menor, numero);
                }

            }

        } while (numero != 0);

        if (sumaPos == 0){
            mediaPos = 0;
        } else {
            mediaPos = (double) sumaPos / contPos;
        }


        if (cont > 0) {
            System.out.println("::: ESTADÍSTICAS :::");
            System.out.println(String.format("Números positivos introducidos: %d", contPos));
            System.out.println(String.format("Números negativos introducidos: %d", contNeg));
            System.out.println(String.format("Suma de todos los números introducidos: %d", suma));
            System.out.println(String.format("Media de los positivos: %.2f", mediaPos));
            System.out.println(String.format("Número mayor introducido: %d", mayor));
            System.out.println(String.format("Número menor introducido: %d", menor));
        }

    } // main

} // class