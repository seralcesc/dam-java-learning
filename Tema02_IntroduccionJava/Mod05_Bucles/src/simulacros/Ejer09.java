package simulacros;

import java.util.Scanner;



// <editor-fold defaultstate="collapsed" desc="RECORDATORIOS NETBEANS / JAVA">
/*
 * ========== RECORDATORIOS NETBEANS / JAVA ==========
 *
 * EDICIÓN:
 * --------
 * Home + Shift + End   : Seleccionar línea completa
 * Alt + Shift + Flecha : Desplazar línea seleccionada
 * Ctrl + E             : Eliminar línea actual
 * Ctrl + 7             : Comentar o descomentar (Tambiém Ctrl + Shift + C)
 * Alt + Shift + F      : Formatear y aplicar sangría
 * Ctrl + R             : (sobre la variable) Cambia el nombre a todas las variables iguales
 *
 * AYUDAS:
 * -------
 * Ctrl + Shift + I   : Corregir y añadir imports
 * Alt + Shift + I    : Importar clase seleccionada
 * Ctrl + Espacio     : Autocompletado
 * Alt + Insert       : Generar código
 * Shift + F6         : Ejecutar archivo actual
 * scaner + Tab       : Crear Scanner sc con import automático
 *
 * STRING.FORMAT:
 * --------------
 * println()        | System.out.println("Texto" + variable);       |    Mostrar texto y valores
 * printf()         | System.out.printf("Texto %.2f%n", variable);  |    Mostrar texto con formato
 * String.format()	| String.format("Texto %.2f", variable);        |    Crear un String formateado
 *
 * %d       entero
 * %f       decimal (6 decimales por defecto)
 * %.1f     decimal (con 1 decimal)
 * %.2f     decimal (con 2 decimales)
 * %03d     Mínimo 3 posiciones, rellenando con ceros	(005)
 * %s       cadena de texto
 * %c       char
 * %n       salto de linea (printf no lo hace por defecto)
 * \t       tabulación
 * \n       Salto de línea (print o println)
 * \'       Mostrar comilla simple '
 * %%       muestra el símbolo %
 * \"       \"Teclado\" => "Teclado"
 *
 * ARRAYS:
 * -------
 * java.util.Arrays
 *
 * ELIMINAR ESTE BLOQUE ANTES DE ENTREGAR.
 * ====================================================
 */
// </editor-fold>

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