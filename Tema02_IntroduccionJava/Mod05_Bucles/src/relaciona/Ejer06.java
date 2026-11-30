package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [06]
 *
 * ENUNCIADO:
 * Realiza un programa que lea 10 números no nulos y luego muestre un mensaje de si ha leído
 * algún número negativo o no.
 *
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer06 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //declaración de variables
        int i, num;
        boolean negativo;

        //incialización de variables
        negativo = false;
        i = 0;

        do {
            i++;
            System.out.println(String.format("Introduce un número (%02d/10): ", i));
            num = sc.nextInt();

            if (num == 0) {
                negativo = true;
            } // if
        } while (i<10); // do-while

        if (negativo) {
            System.out.println("Has introducido un número nulo.");
        } else {
            System.out.println("No has introducido un número nulo.");
        } // if

//        for (int j = 1; j <= 10;) {
//            System.out.println(String.format("Introduce un número (%d/10): ", j));
//            num = sc.nextInt();
//
//            if (num != 0) {
//                j++;
//                if (num < 0) {
//                    negativo = true;
//                } // if
//            } // if
//        } // for
//        if (negativo) {
//            System.out.println("Has introducido un número negativo.");
//        } else {
//            System.out.println("No has introducido un número negativo.");
//        } // if
    } // main

} // class
