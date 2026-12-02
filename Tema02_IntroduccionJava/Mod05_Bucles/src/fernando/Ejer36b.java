package fernando;

import java.util.Scanner;

public class Ejer36b {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion, opcion2, respuesta, cantidad1, cantidad2, cantidad3, cantidad4, cantidad5;
        double masa, importe, extras, extra1, extra2, extra3, extra4, extra5;
        final double INDIVIDUAL = 7.50;
        final double MEDIANA = 11.00;
        final double FAMILIAR = 15.00;
        final double EXTRA_QUESO = 1.50;
        final double BACON = 2.00;
        final double CHAMPINONES = 1.20;
        final double YORK = 1.50;
        final double CEBOLLA_CARAMEL = 1.00;

        cantidad1 = 0;
        cantidad2 = 0;
        cantidad3 = 0;
        cantidad4 = 0;
        cantidad5 = 0;
        extra1 = 0;
        extra2 = 0;
        extra3 = 0;
        extra4 = 0;
        extra5 = 0;

        masa = 0;
        extras = 0;

        System.out.println("=== BIENVENIDO A PIZZERIA RISTORANTE \"ER LUIGI\" ===");
        System.out.println(">>> Haga su pedido:");
        do {
            System.out.println(
                    ">>> Escoja el tamaño de la pizza "
                    + "(1.Individual | 2. Mediana | 3. Familiar | 0. Salir): ");
            System.out.print(">>> Tamaño: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    masa = INDIVIDUAL;
                    break;
                case 2:
                    masa = MEDIANA;
                    break;
                case 3:
                    masa = FAMILIAR;
                    break;
                case 0:
                    System.out.println(">>> ¡Hasta la próxima!");
                    break;
                default:
                    System.out.println(">>> Opción no válida.");
            }
        } while (opcion < 0 || opcion > 3);

        if (masa > 0) {
            do {
                System.out.println(
                        ">>> El precio incluye tomate y queso, "
                        + "¿desea añadir algún ingrediente más? (1. No / 2. Si)");
                respuesta = sc.nextInt();
                if (respuesta < 1 || respuesta > 2) {
                    System.out.println(">>> Respuesta incorrecta");
                }
            } while (respuesta != 1 && respuesta != 2);

            if (respuesta == 1) {
                importe = masa;
                System.out.println(String.format("Solo ha elegido el tamaño. \n"
                        + "Importe total: %.2f €", importe));
                System.out.println("");
            } else {
                do {
                    System.out.println("¡Bien! ¡¡¡Añadamos los extras!!!");
                    System.out.println("¿Qué ingredientes desea?");
                    System.out.println(
                            "1.Queso | 2. Bacon | 3. Champiñones | 4. Jamón York | 5. Cebolla caramelizada | 0. Salir ");
                    opcion2 = sc.nextInt();
                    switch (opcion2) {
                        case 1:
                            do {
                                System.out.println("¿Cantidad?");
                                cantidad1 = sc.nextInt();
                                if (cantidad1 == 0) {
                                    System.out.println(">>> Sin queso finalmente");
                                }
                            } while (cantidad1 < 0);
                            extra1 = EXTRA_QUESO;
                            break;
                        case 2:
                            do {
                                System.out.println("¿Cantidad?");
                                cantidad2 = sc.nextInt();
                                if (cantidad2 == 0) {
                                    System.out.println(">>> Sin bacon finalmente");
                                }
                            } while (cantidad2 < 0);
                            extra2 = BACON;
                            break;
                        case 3:
                            do {
                                System.out.println("¿Cantidad?");
                                cantidad3 = sc.nextInt();
                                if (cantidad3 == 0) {
                                    System.out.println(">>> Sin champiñones finalmente");
                                }
                            } while (cantidad3 < 0);
                            extra3 = CHAMPINONES;
                            break;
                        case 4:
                            do {
                                System.out.println("¿Cantidad?");
                                cantidad4 = sc.nextInt();
                                if (cantidad4 == 0) {
                                    System.out.println(">>> Sin jamon york finalmente");
                                }
                            } while (cantidad4 < 0);
                            extra4 = YORK;
                            break;
                        case 5:
                            do {
                                System.out.println("¿Cantidad?");
                                cantidad5 = sc.nextInt();
                                if (cantidad5 == 0) {
                                    System.out.println(">>> Sin cebolla caramelizada finalmente");
                                }
                            } while (cantidad5 < 0);
                            extra5 = CEBOLLA_CARAMEL;
                            break;
                        case 0:
                            System.out.println(">>> Calculando su ticket...");
                            break;
                        default:
                            System.out.println(">>> Opción no válida.");
                    }
                } while (opcion2 != 0);

                extra1 *= cantidad1;
                extra2 *= cantidad2;
                extra3 *= cantidad3;
                extra4 *= cantidad4;
                extra5 *= cantidad5;
                extras = extra1 + extra2 + extra3 + extra4 + extra5;
                importe = masa + extras;

                if (extra1 > 0) {
                    System.out.printf("Extra de queso: %.2f €%n", extra1);
                }

                if (extra2 > 0) {
                    System.out.printf("Bacon: %.2f €%n", extra2);
                }

                if (extra3 > 0) {
                    System.out.printf("Champiñones: %.2f €%n", extra3);
                }

                if (extra4 > 0) {
                    System.out.printf("Jamón York: %.2f €%n", extra4);
                }

                if (extra5 > 0) {
                    System.out.printf("Cebolla caramelizada: %.2f €%n", extra5);
                }

                System.out.println(String.format("Importe extras: %.2f €", extras));
                System.out.println(String.format("Importe tamaño: %.2f €", masa));
                System.out.println(String.format("Importe total: %.2f €", importe));
            }
        }

        sc.close();
    } // main

} // class