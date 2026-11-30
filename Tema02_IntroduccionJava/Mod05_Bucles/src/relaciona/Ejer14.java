package relaciona;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [A]
 * EJERCICIO: [14]
 *
 * ENUNCIADO:
 * Realiza un programa que dada una cantidad de euros que el usuario introduce por teclado
 * (múltiplo de 5 €) mostrará los billetes de cada tipo que serán necesarios para alcanzar dicha
 * cantidad (utilizando billetes de 500, 200, 100, 50, 20, 10 y 5). Hay que indicar el mínimo de
 * billetes posible. Por ejemplo, si el usuario introduce 145 el programa indicará que será
 * necesario 1 billete de 100 €, 2 billetes de 20 € y 1 billete de 5 € (no será válido por ejemplo
 * 29 billetes de 5, que aunque sume 145 € no es el mínimo número de billetes posible).
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer14 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad, b500, b200, b100, b50, b20, b10, b5;

        System.out.println("Introduce una cantidad de dinero"
                + " (IMPORTANTE: Múltiplo de 5)");
        cantidad = sc.nextInt();

        if (cantidad % 5 != 0) { // if 1
            System.out.println("Cantidad introducida incorrecta"
                    + ". FIN DEL PROGRAMA.");
        } else {

                b500 = cantidad / 500;
                cantidad %= 500;
                if (b500 != 0) {
                    System.out.println("Billetes de 500€: " + b500);
                }

                b200 = cantidad / 200;
                cantidad %= 200;
                if (b200 != 0) {
                    System.out.println("Billetes de 200€: " + b200);
                }

                b100 = cantidad / 100;
                cantidad %= 100;
                if (b100 != 0) {
                    System.out.println("Billetes de 100€: " + b100);
                }

                b50 = cantidad / 50;
                cantidad %= 50;
                if (b50 != 0) {
                    System.out.println("Billetes de 50€: " + b50);
                }

                b20 = cantidad / 20;
                cantidad %= 20;
                if (b20 != 0) {
                    System.out.println("Billetes de 20€: " + b20);
                }

                b10 = cantidad / 10;
                cantidad %= 10;
                if (b10 != 0) {
                    System.out.println("Billetes de 10€: " + b10);
                }

                b5 = cantidad / 5;
                cantidad %= 5;
                if (b5 != 0) {
                    System.out.println("Billetes de 5€: " + b5);
                }


        } // if 1

    } // main

} // class
