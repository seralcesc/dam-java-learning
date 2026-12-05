
package apuntes;

import java.util.Scanner;

/*
 * ================================================================================
 *                        CHULETA RÁPIDA: TIPOS DE MENÚ
 * ================================================================================
 * | TIPO   | LECTURA (Scanner)                 | CASE      | SALIDA (while)      |
 * |--------|-----------------------------------|-----------|---------------------|
 * | int    | sc.nextInt()                      | case 1:   | opcion != 3         |
 * | String | sc.nextLine().trim().toLowerCase()| case "a": | !opcion.equals("c") |
 * | char   | sc.next().toLowerCase().charAt(0) | case 'a': | opcion != 'c'       |
 * ================================================================================
 * SCANNER:
 * 1. Cuándo usar .trim():
 *    - Con sc.nextLine() -> SÍ, porque lee los espacios que el usuario teclee.
 *    - Con sc.next()     -> NO hace falta, porque ya ignora los espacios solo.
 *
 * 2. Cuándo limpiar el búfer (poner un sc.nextLine(); vacío):
 *    - Si lees un número (nextInt/nextDouble) o palabra (next) y LUEGO quieres
 *      leer una frase con nextLine(), pon un sc.nextLine(); en medio para
 *      limpiar el 'Enter' que quedó atascado.
 *    - Si TODO lo lees con nextLine(), NUNCA tienes que limpiar nada.
 */

/**
 * Programa que muestra un menú de opciones para realizar operaciones. El menú
 * se repetirá hasta que se introduzca la opción 5.
 */
public class EjemploMenuOpciones {

    public static void main(String[] args) {
        int opcion, n1, n2, suma, resta, multiplicacion, division;
        Scanner sc = new Scanner(System.in);

        do {

            System.out.println("¿Qué quieres hacer? ");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Introduce opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: // Sumar
                    System.out.println("--Suma de dos enteros--");
                    System.out.print("Introduce un numero: ");
                    n1 = sc.nextInt();
                    System.out.print("Introduce otro numero: ");
                    n2 = sc.nextInt();

                    suma = n1 + n2;

                    System.out.println("La suma es: " + suma);
                    break;

                case 2: // Restar
                    System.out.println("--Resta de dos enteros--");
                    System.out.print("Introduce un numero: ");
                    n1 = sc.nextInt();
                    System.out.print("Introduce otro numero: ");
                    n2 = sc.nextInt();

                    resta = n1 - n2;

                    System.out.println("La resta es: " + resta);
                    break;

                case 3: // Multiplicar
                    System.out.println("--Multiplicación de dos enteros--");
                    System.out.print("Introduce un numero: ");
                    n1 = sc.nextInt();
                    System.out.print("Introduce otro numero: ");
                    n2 = sc.nextInt();

                    multiplicacion = n1 * n2;

                    System.out.println("La multiplicación es: " + multiplicacion);
                    break;

                case 4: // Dividir
                    System.out.println("--División de dos enteros--");
                    System.out.print("Introduce un numero: ");
                    n1 = sc.nextInt();
                    System.out.print("Introduce otro numero: ");
                    n2 = sc.nextInt();

                    if (n2 != 0) {
                        division = n1 / n2;
                        System.out.println("La división es: " + division);
                    } else {
                        System.out.println("Error: División entre 0.");
                    }
                    break;

                case 5: // Salir
                    System.out.println("Adios!");
                    break;
                default: // En otro caso
                    System.out.println("Error: opción incorrecta.");
            }

        } while (opcion != 5);

        ////        / --- PLANTILLA MENÚ CON STRING ---
        //Scanner sc = new Scanner(System.in);
        //String opcion;
        //
        //do {
        //    System.out.println("\n::: MENÚ (STRING) :::");
        //    System.out.println("a. Opción A\nb. Opción B\nc. Salir");
        //    System.out.print("Elige una opción: ");
        //
        //    // Lee texto, quita espacios y pasa a minúscula
        //    opcion = sc.next().trim().toLowerCase();
        //
        //    switch (opcion) {
        //        case "a": // Comillas dobles
        //            System.out.println("Ejecutando A...");
        //            break;
        //        case "b":
        //            System.out.println("Ejecutando B...");
        //            break;
        //        case "c":
        //            System.out.println("Saliendo...");
        //            break;
        //        default:
        //            System.out.println("Opción incorrecta.");
        //            break;
        //    }
        //} while (!opcion.equals("c")); // Importante: usar !variable.equals("...")


        //// --- PLANTILLA MENÚ CON CHAR ---
        //Scanner sc = new Scanner(System.in);
        //char opcion;
        //
        //do {
        //    System.out.println("\n::: MENÚ (CHAR) :::");
        //    System.out.println("a. Opción A\nb. Opción B\nc. Salir");
        //    System.out.print("Elige una opción: ");
        //
        //    // Lee texto, pasa a minúscula y coge solo la primera letra (posición 0)
        //    opcion = sc.next().toLowerCase().charAt(0);
        //
        //    switch (opcion) {
        //        case 'a': // Comillas simples
        //            System.out.println("Ejecutando A...");
        //            break;
        //        case 'b':
        //            System.out.println("Ejecutando B...");
        //            break;
        //        case 'c':
        //            System.out.println("Saliendo...");
        //            break;
        //        default:
        //            System.out.println("Opción incorrecta.");
        //            break;
        //    }
        //} while (opcion != 'c'); // Aquí sí funciona != igual que con int
    }

}
