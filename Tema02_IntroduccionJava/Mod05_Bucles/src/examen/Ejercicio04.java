package examen;

import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN: [EXAMEN]
 * EJERCICIO: [04]
 *
 * AUTOR: Sergio Alcántara Escudero FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio04 {
    public static void main(String[] args) {
        // Constantes
        final double PRECIO_GENERAL = 12.50;
        final double PRECIO_REDUCIDA = 8.00;
        final double PRECIO_VIP = 20.00;
        final int MINIMO_DESCUENTO = 5;
        final int PORCENTAJE_DESCUENTO = 10;

        // Entrada de datos
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        int cantidad = 0;

        // Cantidades acumuladas
        int generales = 0;
        int reducidas = 0;
        int vip = 0;
        int totalEntradas = 0;

        // Importes
        double importeGeneral = 0.0;
        double importeReducida = 0.0;
        double importeVip = 0.0;
        double subtotal = 0.0;
        double descuento = 0.0;
        double precioFinal = 0.0;

        do {
            System.out.println("1. Añadir entradas generales (12,50 €)");
            System.out.println("2. Añadir entradas reducidas (8,00 €)");
            System.out.println("3. Añadir entradas VIP (20,00 €)");
            System.out.println("0. Finalizar compra");
            System.out.print("Elija una opción: ");
            opcion = sc.nextInt();

            if (opcion < 0 || opcion > 3) {
                System.out.println("Error: opción incorrecta.");
                return;
            }

            if (opcion != 0) {
                System.out.print("¿Cuántas entradas de este tipo desea añadir? ");
                cantidad = sc.nextInt();

                if (cantidad <= 0) {
                    System.out.println("Error: la cantidad debe ser mayor que cero.");
                    return;
                }

                switch (opcion) {
                    case 1:
                        generales += cantidad;
                        break;
                    case 2:
                        reducidas += cantidad;
                        break;
                    case 3:
                        vip += cantidad;
                        break;
                }
            }
        } while (opcion != 0);

        totalEntradas = generales + reducidas + vip;

        if (totalEntradas == 0) {
            System.out.println("La compra está vacía.");
            return;
        }

        importeGeneral = generales * PRECIO_GENERAL;
        importeReducida = reducidas * PRECIO_REDUCIDA;
        importeVip = vip * PRECIO_VIP;
        subtotal = importeGeneral + importeReducida + importeVip;

        // Cada categoría acumula su propio descuento al llegar a 5 entradas.
        if (generales >= MINIMO_DESCUENTO) {
            descuento += importeGeneral * PORCENTAJE_DESCUENTO / 100;
        }
        if (reducidas >= MINIMO_DESCUENTO) {
            descuento += importeReducida * PORCENTAJE_DESCUENTO / 100;
        }
        if (vip >= MINIMO_DESCUENTO) {
            descuento += importeVip * PORCENTAJE_DESCUENTO / 100;
        }

        precioFinal = subtotal - descuento;

        System.out.printf("Entradas: %d (generales: %d, reducidas: %d, VIP: %d)%n",
                totalEntradas, generales, reducidas, vip);
        System.out.printf("Subtotal: %.2f €%n", subtotal);
        System.out.printf("Descuento: %.2f €%n", descuento);
        System.out.printf("Precio final: %.2f €%n", precioFinal);
    }
}