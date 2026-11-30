package complementarios;

import java.awt.BorderLayout;
import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [04]
 *
 * ENUNCIADO:
 * Un postulante a un empleo, realiza un test de capacitación, se obtuvo
 * la siguiente información: cantidad total de preguntas que se le
 * realizaron y la cantidad de preguntas que contestó correctamente.
 * Desarrolle un programa que informe el nivel según el porcentaje de
 * respuestas correctas que ha obtenido, y sabiendo que:
 * 1. Nivel máximo: Porcentaje >= 90%.
 * 2. Nivel medio: Porcentaje >= 75% y <90%.
 * 3. Nivel regular: Porcentaje >= 50% y <75%.
 * 4. Fuera de nivel: Porcentaje < 50%.
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer04 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aciertos;
        final int PREGUNTAS;
        double porcentaje;

        PREGUNTAS = 50;

        System.out.println("-- RESULTADOS --");
        System.out.println("Introduzca sus aciertos: ");
        aciertos = sc.nextInt();

        if (aciertos < 0 || aciertos > PREGUNTAS) {
            System.out.println("Valor introducido incorrecto");
        } else {
            porcentaje = aciertos * 100.0 / PREGUNTAS;
            System.out.println("");
            System.out.println("###################################");
            System.out.println(" ###### TABLA DE PUNTUACIÓN ######");
            System.out.println("###################################");
            System.out.println("1. Nivel máximo: Porcentaje >= 90%\n"
                    + "2. Nivel medio: Porcentaje >= 75% y <90%.\n"
                    + "3. Nivel regular: Porcentaje >= 50% y <75%.\n"
                    + "4. Fuera de nivel: Porcentaje < 50%.");
            System.out.println("#################################");
            System.out.println("");

            System.out.println(String.format("Porcentaje de aciertos: %.2f\n", porcentaje));

            System.out.print("Nivel del aspirante: ");
            if (porcentaje < 50) {
                System.out.println(" FUERA DE NIVEL");
            } else if (porcentaje < 75) {
                System.out.println(" REGULAR");
            } else if (porcentaje < 90) {
                System.out.println(" MEDIO");
            } else {
                System.out.println(" MÁXIMO");
            }
        }

    } // main

} // class
