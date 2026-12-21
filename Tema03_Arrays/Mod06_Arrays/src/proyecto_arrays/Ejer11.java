package proyecto_arrays;

import java.util.Scanner;

/**
 * ================================================
 * PROGRAMACIÓN / JAVA
 * ================================================
 *
 * MÓDULO: [6]
 * RELACIÓN: [PROYECTO ARRAYS]
 * EJERCICIO: [11]
 * FECHA: 21/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Una entidad bancaria quiere desarrollar un simulador en Java para mostrar a sus
 * clientes cómo evolucionaría un capital o crédito inicial a lo largo de varios años
 * según distintos perfiles de inversión, enviándoles además el informe por correo
 * electrónico. El programa deberá trabajar con las siguientes estructuras de datos:
 * ● Un array String[] perfiles = {"Poco riesgo", "Riesgo medio", "Riesgo alto"};
 * ● Un array double[] intereses = {2.5, 5.0, 8.5}; (porcentaje de interés compuesto
 * anual asociado a cada perfil).
 * ● Una matriz double[][] evolucion de tamaño 3 filas (una por perfil) por N columnas
 * (los años de duración), donde cada celda [i][j] almacene el capital acumulado al
 * finalizar el año j + 1 para el perfil i aplicando interés compuesto:
 * 𝐶𝑎𝑝𝑖𝑡𝑎𝑙 𝑎ñ𝑜1 = 𝐶𝑎𝑝𝑖𝑡𝑎𝑙 𝑖𝑛𝑖𝑐𝑖𝑎𝑙 · (1 + 𝑖𝑛𝑡𝑒𝑟é𝑠 / 100 )
 * 𝐶𝑎𝑝𝑖𝑡𝑎𝑙 𝑎ñ𝑜𝑘 = 𝐶𝑎𝑝𝑖𝑡𝑎𝑙 𝑎ñ𝑜𝑘−1 · (1 + 𝑖𝑛𝑡𝑒𝑟é𝑠 / 100 )
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */
public class Ejer11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] perfiles = {"Poco riesgo", "Riesgo medio", "Riesgo alto"};
        double[] intereses = {2.5, 5.0, 8.5};

        String email, simbolos, dominio;
        double capital, capitalFinal, beneficioNeto;
        int n, posArroba;
        boolean valido;
        char letra;

        email = "";
        simbolos = "@._-";
        dominio = "";
        valido = false;
        posArroba = -1;
        letra = ' ';
        capital = 0;
        capitalFinal = 0;
        beneficioNeto = 0;
        n = 0;

        System.out.println("1. SOLICITUD:");
        do {
            valido = true;

            System.out.println("Introduzca su correo electrónico:");
            email = sc.nextLine();

            // 1. Comprueba que el correo no está vacío.
            if (email.isBlank()) {
                valido = false;
            }

            // 2. Comprueba que haya arroba y su posición.
            posArroba = email.indexOf('@');

            if (posArroba <= 0 ||
                email.endsWith("@") ||
                email.indexOf("@", posArroba + 1) != -1) {

                valido = false;
            }

            // 3. Comprueba el punto en el dominio.
            if (valido) {
                 dominio = email.substring(posArroba + 1);

                if (!dominio.contains(".") ||
                    dominio.startsWith(".") ||
                    dominio.endsWith(".")) {

                    valido = false;
                }
            }

            // 4. Comprueba los caracteres permitidos.
            if (valido) {
                for (int i = 0; i < email.length(); i++) {

                    letra = email.charAt(i);

                    if (!Character.isLetter(letra) &&
                        !Character.isDigit(letra) &&
                        simbolos.indexOf(letra) == -1) {

                        valido = false;
                        break;
                    }
                }
            }

            // 5. Mensaje de error si es inválido.
            if (!valido) {
                System.out.println(
                        "Email introducido incorrecto. Vuelva a intentarlo.");
            }

        } while (!valido);

        System.out.println("Correo electrónico válido: " + email);
        System.out.println();

         System.out.println("2. DATOS FINANCIEROS:");

        do {
            System.out.print("Capital inicial (€): ");
            capital = sc.nextDouble();

            if (capital <= 0) {
                System.out.println("El capital debe ser mayor de 0.");
            }

        } while ((capital <= 0));

        do {
            System.out.print("¿Duración? (Años): ");
            n = sc.nextInt();

            if (n < 1 || n > 20) {
                System.out.println(
                        "La duración debe ser mayor de 0 y menor o igual a 20.");
            }

        } while (n < 1 || n > 20);

        double[][] evolucionCapital = new double[perfiles.length][n];

        // 3. CÁLCULO DE LA EVOLUCIÓN DEL CAPITAL

        for (int i = 0; i < evolucionCapital.length; i++) {
            for (int j = 0; j < evolucionCapital[i].length; j++) {

                if (j == 0) {
                    evolucionCapital[i][j] =
                            capital * (1 + intereses[i] / 100);
                } else {
                    evolucionCapital[i][j] =
                            evolucionCapital[i][j - 1] *
                            (1 + intereses[i] / 100);
                }
            }
        }

        // 4. SALIDA DE RESULTADOS

        System.out.println();
        System.out.println("3. INFORME FINANCIERO:");

        System.out.printf(
                "La información se enviará al correo %s.%n", email);
        System.out.println("A continuación, se muestra también por consola.");

        System.out.println();
        System.out.printf("Capital inicial: %.2f €%n", capital);
        System.out.printf("Duración: %d años%n", n);
        System.out.println();

        // Cabecera de la tabla.
        System.out.printf("%-15s %10s", "Perfil", "Interés");

        for (int j = 0; j < n; j++) {
            System.out.printf("%15s", "Año " + (j + 1));
        }

        System.out.println();

        // Mostrar la evolución de cada perfil.
        for (int i = 0; i < evolucionCapital.length; i++) {

            System.out.printf("%-15s %9.2f%%",
                    perfiles[i], intereses[i]);

            for (int j = 0; j < evolucionCapital[i].length; j++) {
                System.out.printf("%13.2f €", evolucionCapital[i][j]);
            }

            System.out.println();
        }

        // 5. RESUMEN FINAL

        System.out.println();
        System.out.println("4. RESUMEN FINAL:");

        for (int i = 0; i < evolucionCapital.length; i++) {

            capitalFinal = evolucionCapital[i][n - 1];
            beneficioNeto = capitalFinal - capital;

            System.out.println(perfiles[i] + ":");
            System.out.printf("Capital final: %.2f €%n", capitalFinal);
            System.out.printf("Beneficio neto: %.2f €%n", beneficioNeto);
            System.out.println();
        }

    } // main

} // class
