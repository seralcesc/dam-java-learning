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
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [SIMULACRO]
 * EJERCICIO: [07]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Una sala ofrece tres tipos de entradas:
 * Tipo de entrada	Precio
 * General 12 €
 * Infantil 7 €
 * Sénior 9 €
 *
 * El cliente podrá comprar varias entradas mediante un menú y consultar el importe total.
 *
 * Se aplicarán las siguientes promociones:
 * - Si compra 5 o más entradas, descuento del 10 %.
 * - Si compra 10 o más entradas, descuento del 15 % en lugar del anterior.
 * - Los descuentos no son acumulables.
 * Al confirmar la compra, se mostrará un ticket con las cantidades, subtotales, descuento y total.
 *
 * El programa finalizará después de confirmar una compra válida.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer07 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int GENERAL = 12;
        final int INFANTIL = 7;
        final int SENIOR = 9;
        final int PORCENTAJE_1 = 10;
        final int PORCENTAJE_2 = 15;
        int opcion, opcion2, cantidad1, cantidad2, cantidad3, cantidadTotal, cantidad;
        double precio1, precio2, precio3, precioFinal, descuento, descuentoAplicado;
        boolean compraRealizada;

        cantidad = 0;
        cantidad1 = 0;
        cantidad2 = 0;
        cantidad3 = 0;
        precio1 = 0;
        precio2 = 0;
        precio3 = 0;
        precioFinal = 0;
        compraRealizada = false;

        System.out.println("=== BIENVENIDO A Arte7: Bahia MAR ===");
        System.out.println();
        do {
            System.out.println("[SISTEMA] MENÚ");
            System.out.println("· 1. Precio entradas.");
            System.out.println("· 2. Comprar entradas.");
            System.out.println("· 3. Finalizar compra.");
            System.out.println("· 0. Salir.");
            System.out.println();
            System.out.print(">>> Elija una opción: ");
            System.out.println();
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("[SISTEMA] Precio:\n"
                            + " Tipo de entrada	   Precio\n"
                            + " * General          12 €\n"
                            + " * Infantil         7 €\n"
                            + " * Sénior           9 €\n");
                    System.out.println();
                    System.out.println("[SISTEMA] Descuentos aplicables:\n"
                            + " * 5 ó más entradas:  10%\n"
                            + " * 10 ó más entradas: 15%\n");
                    break;
                case 2:
                    System.out.println("[SISTEMA] Sistema de compra de entradas: ");
                    do {
                        System.out.println(">>> Qué entrada quiere?\n"
                                + "· 1. General\n"
                                + "· 2. Intanfil\n"
                                + "· 3. Senior\n"
                                + "· 0. Salir\n");
                        System.out.print(">>> Elija una opción: ");
                        opcion2 = sc.nextInt();
                        switch (opcion2) {
                            case 1:
                                System.out.println(">>> ¿Cantidad? (mayor de 0)");
                                cantidad = sc.nextInt();
                                cantidad1 += cantidad;
                                if (cantidad1 <= 0) {
                                    cantidad1 = 0;
                                }
                                precio1 = GENERAL;
                                break;
                            case 2:
                                System.out.println(">>> ¿Cantidad? (mayor de 0)");
                                cantidad = sc.nextInt();
                                cantidad2 += cantidad;
                                if (cantidad2 <= 0) {
                                    cantidad2 = 0;
                                }
                                precio2 = INFANTIL;
                                break;
                            case 3:
                                System.out.println(">>> ¿Cantidad? (mayor de 0)");
                                cantidad = sc.nextInt();
                                cantidad3 += cantidad;
                                if (cantidad3 <= 0) {
                                    cantidad3 = 0;
                                }
                                precio3 = SENIOR;
                                break;
                            case 0:
                                System.out.println("[SISTEMA] Vuelta al menú principal.");
                                break;
                            default:
                                System.out.println("[SISTEMA] Opción Incorrecta.");
                        }
                    } while (opcion2 != 0);
                    break;
                case 3:
                    if (cantidad1 == 0 && cantidad2 == 0 && cantidad3 == 0) {
                        System.out.println("No ha seleccionado ninguna entrada.");
                    } else {
                        System.out.println("[SISTEMA] Calculando...");
                        cantidadTotal = cantidad1 + cantidad2 + cantidad3;
                        precioFinal = (precio1 * cantidad1) + (precio2 * cantidad2) + (precio3 * cantidad3);
                        System.out.println("Entradas compradas:");
                        if (cantidad1 > 0) {
                            System.out.printf(
                                    "General: %d entradas x %d € = %.2f €%n",
                                    cantidad1, GENERAL, (double) cantidad1 * GENERAL);
                        }
                        if (cantidad2 > 0) {
                            System.out.printf(
                                    "Infantil: %d entradas x %d € = %.2f €%n",
                                    cantidad2, INFANTIL, (double) cantidad2 * INFANTIL);
                        }
                        if (cantidad3 > 0) {
                            System.out.printf(
                                    "Senior: %d entradas x %d € = %.2f €%n",
                                    cantidad3, SENIOR, (double) cantidad3 * SENIOR);
                        }
                        System.out.println(String.format("Total entradas compradas: %d",
                                cantidadTotal));
                        if (cantidadTotal < 5) {
                            System.out.println(String.format("Precio total entradas: %.2f €",
                                    precioFinal));
                        } else if (cantidadTotal < 10) {
                            descuento = PORCENTAJE_1;
                            descuentoAplicado = precioFinal * descuento / 100;
                            precioFinal -= descuentoAplicado;
                            System.out.println(
                                    "Descuento aplicado: " + precioFinal * descuento / 100 + " €");
                            System.out.println(String.format("Descuento aplicado: %.2f €",
                                    descuentoAplicado));
                            System.out.println(String.format("Precio total entradas: %.2f €",
                                    precioFinal));
                            System.out.println(String.format("Precio total entradas: %.2f €",
                                    precioFinal));
                        } else {
                            descuento = PORCENTAJE_2;
                            descuentoAplicado = precioFinal * descuento / 100;
                            precioFinal -= descuentoAplicado;
                            System.out.println(String.format("Descuento aplicado: %.2f €",
                                    descuentoAplicado));
                            System.out.println(String.format("Precio total entradas: %.2f €",
                                    precioFinal));
                        }
                        compraRealizada = true;
                    }
                    break;
                case 0:
                    System.out.println("Hasta la próxima");
                    break;
                default:
                    System.out.println("[SISTEMA] Opción Incorrecta.");
            }

        } while (opcion != 0 && compraRealizada == false);

    } // main

} // class
