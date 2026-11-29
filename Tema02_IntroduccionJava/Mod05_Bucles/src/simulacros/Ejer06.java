package simulacros;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [5]
 * RELACIÓN: [SIMULACRO]
 * EJERCICIO: [05]
 * FECHA: 28/11/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Crea un programa con el siguiente menú:
 * === CALCULADORA DE DESCUENTOS ===
 *
 * 1. Aplicar descuento
 * 2. Averiguar porcentaje descontado
 * 3. Recuperar precio original
 * 4. Aplicar dos descuentos consecutivos
 * 0. Salir
 *
 * Cada opción deberá solicitar los datos necesarios y
 * mostrar el resultado con dos decimales.
 *
 * Debes validar los precios y porcentajes para evitar
 * operaciones imposibles.
 *
 * Después de realizar cada cálculo, el programa volverá
 * a mostrar el menú.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer06 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion;
        double precio, descuento, porcentaje, precioFinal, aux;

        do {
            System.out.println("=== CALCULADORA DE DESCUENTOS ===\n"
                    + " \n"
                    + " 1. Aplicar descuento\n"
                    + " 2. Averiguar porcentaje descontado\n"
                    + " 3. Recuperar precio original\n"
                    + " 4. Aplicar dos descuentos consecutivos\n"
                    + " 0. Salir\n");
            System.out.print(">>> Elige una opción: ");
            opcion = sc.nextInt();
            System.out.println();

            switch (opcion) {
                case 1:
                    System.out.print(">>> Indica el precio del producto (€): ");
                    precio = sc.nextDouble();
                    System.out.print(">>> Descuento a aplicar (%): ");
                    porcentaje = sc.nextDouble();
                    if (precio <= 0 || porcentaje < 0 || porcentaje > 100) {
                        System.out.println(">>> Datos introducidos incorrectos.");
                        System.out.println();
                    } else {
                        precioFinal = precio - (precio * porcentaje / 100);
                        System.out.printf("[SISTEMA] Precio final del producto: %.2f €.%n", precioFinal);
                        System.out.println();
                    }
                    break;
                case 2:
                    System.out.print(">>> Indica el precio del producto (€): ");
                    precio = sc.nextDouble();
                    System.out.print(">>> Indica el precio final del producto (€): ");
                    precioFinal = sc.nextDouble();
                    if (precio <= 0 || precioFinal <= 0) {
                        System.out.println(">>> Datos introducidos incorrectos.");
                        System.out.println();
                    } else {
                        porcentaje = 100 - ((precioFinal * 100) / precio);
                        System.out.printf("[SISTEMA] Porcentaje descontado: %.2f %%.%n", porcentaje);
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.print(">>> Indica el porcentaje aplicado (%): ");
                    porcentaje = sc.nextDouble();
                    System.out.print(">>> Indica el precio final del producto (€): ");
                    precioFinal = sc.nextDouble();
                    if (porcentaje < 0 || porcentaje > 100 || precioFinal <= 0) {
                        System.out.println(">>>Datos introducidos incorrectos.");
                        System.out.println();
                    } else {
                        precio = (100 * precioFinal) / (100 - porcentaje);
                        System.out.printf("[SISTEMA] Precio inicial del producto: %.2f €.%n", precio);
                        System.out.println();
                    }
                    break;
                case 4:
                    System.out.print(">>> Indica el precio del producto (€): ");
                    precio = sc.nextDouble();
                    System.out.print(">>> Descuento 1 (%): ");
                    descuento = sc.nextDouble();
                    System.out.print(">>> Descuento 2 (%): ");
                    porcentaje = sc.nextDouble();
                    if (precio <= 0 || porcentaje < 0 || porcentaje > 100 || descuento < 0 || descuento > 100) {
                        System.out.println(">>> Datos introducidos incorrectos.");
                        System.out.println();
                    } else {
                        aux = precio - (precio * descuento / 100);
                        precioFinal =  aux - (aux * porcentaje / 100);
                        System.out.printf("[SISTEMA] Precio final del producto: %.2f €.%n", precioFinal);
                        System.out.println();
                    }
                    break;
                case 0:
                    System.out.println(">>> Hasta la próxima.");
                    break;
                default:
                    System.out.println(">>> Opción incorrecta.");;
            }

        } while (opcion != 0);
    } // main

} // class
