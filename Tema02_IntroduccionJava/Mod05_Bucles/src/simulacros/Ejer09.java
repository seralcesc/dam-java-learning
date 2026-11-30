package simulacros;

import java.util.Scanner;




/**
 * ================================================
 *               PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO:     [5]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [09]
 * FECHA:      28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * El programa mostrará un menú con cuatro opciones:
 * 1. Triángulo creciente, alineado a la izquierda.
 * 2. Triángulo creciente, alineado a la derecha.
 * 3. Triángulo decreciente, alineado a la izquierda.
 * 4. Triángulo decreciente, alineado a la derecha.
 *
 * Después preguntará si el triángulo debe ser relleno o hueco y dibujará la figura correspondiente.
 *
 * El programa permitirá repetir operaciones hasta seleccionar salir.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer09 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion, base, tipo, altura;
        altura = 4;
        base = altura;

        do {
            System.out.println("¿Qué triángulo quieres dibujar?\n"
                + "* 1. Triángulo creciente, alineado a la izquierda.\n" +
                " * 2. Triángulo creciente, alineado a la derecha.\n" +
                " * 3. Triángulo decreciente, alineado a la izquierda.\n" +
                " * 4. Triángulo decreciente, alineado a la derecha.\n"
                + " * 0. Salir.");
            System.out.println("Opcion: ");
            opcion = sc.nextInt();
            if (opcion == 0) {
                System.out.println("Fin del programa.");
            } else if (opcion < 0 || opcion > 4) {
                System.out.println("Opción incorrecta");
            } else {
                System.out.println("¿Relleno o hueco? (1. Relleno | 2. Hueco)");
                tipo = sc.nextInt();
                if (tipo == 1) {
                    switch (opcion) {
                    case 1:
                        for (int i = 1; i <= altura; i++) {
                            for (int j = 1; j <= i; j++) {
                                System.out.print("X ");
                            }
                            System.out.println();
                        }
                        break;
                    case 2:
                        for (int i = 1; i <= altura; i++) {
                            for (int j = 1; j <= altura - i; j++) {
                                System.out.print("  ");
                            }
                            for (int j = 1; j <= i; j++) {
                                System.out.print("X ");
                            }
                            System.out.println();
                        }
                        break;
                    case 3:
                        for (int i = altura; i >= 1; i--) {
                            for (int j = 1; j <= i; j++) {
                                System.out.print("X ");
                            }
                            System.out.println();
                        }
                        break;
                    case 4:
                        for (int i = altura; i >= 1; i--) {
                            for (int j = 1; j <= altura - i; j++) {
                                System.out.print("  ");
                            }
                            for (int j = 1; j <= i; j++) {
                                System.out.print("X ");
                            }
                            System.out.println();
                        }
                        break;
                    }
                } else {
                    switch (opcion) {
                    case 1:
                        for (int i = 1; i <= altura; i++) {
                            for (int j = 1; j <= i; j++) {
                                if (j == 1 || j == i || i == altura) {
                                    System.out.print("X ");
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    case 2:
                        for (int i = 1; i <= altura; i++) {
                            for (int j = 1; j <= altura - i; j++) {
                                System.out.print("  ");
                            }
                            for (int j = 1; j <= i; j++) {
                                if (j == 1 || j == i || i == altura) {
                                    System.out.print("X ");
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    case 3:
                        for (int i = altura; i >= 1; i--) {
                            for (int j = 1; j <= i; j++) {
                                if (j == 1 || j == i || i == altura) {
                                    System.out.print("X ");
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    case 4:
                        for (int i = altura; i >= 1; i--) {
                            for (int j = 1; j <= altura - i; j++) {
                                System.out.print("  ");
                            }
                            for (int j = 1; j <= i; j++) {
                                if (j == 1 || j == i || i == altura) {
                                    System.out.print("X ");
                                } else {
                                    System.out.print("  ");
                                }
                            }
                            System.out.println();
                        }
                        break;
                    }
                }

            }
        } while (opcion != 0);


    } // main

} // class