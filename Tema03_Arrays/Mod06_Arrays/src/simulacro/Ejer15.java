package simulacro;

import java.util.Arrays;
import java.util.Scanner;

/**
 * EJERCICIO 15 - CRONOMETRAJE DE UNA COMPETICION
 *
 * Registrar los tiempos en milisegundos de 10 corredores (mayores que cero).
 * Mostrar el mas rapido, el mas lento y la media; ordenar los tiempos de
 * menor a mayor y mostrar la clasificacion como MM:SS.mmm.
 *
 * Solo se usan arrays, bucles, condicionales y operaciones basicas.
 */
public class Ejer15 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int PARTICIPANTES = 10;
        final long MS_POR_MINUTO = 60000;
        final long MS_POR_SEGUNDO = 1000;

        long[] tiempos = new long[PARTICIPANTES];
        long suma = 0;
        long minimo, maximo;
        long minutos, segundos, milisegundos;
        double media;

        // 1. Registrar los tiempos, validandolos.
        for (int i = 0; i < tiempos.length; i++) {
            do {
                System.out.printf("Tiempo del corredor %d (en milisegundos): ", i + 1);
                tiempos[i] = sc.nextLong();

                if (tiempos[i] <= 0) {
                    System.out.println("El tiempo debe ser mayor que cero.");
                }
            } while (tiempos[i] <= 0);

            suma += tiempos[i];
        }

        // 2. Encontrar el mas rapido (minimo) y el mas lento (maximo).
        minimo = tiempos[0];
        maximo = tiempos[0];

        for (long tiempo : tiempos) {
            minimo = Math.min(minimo, tiempo);
            maximo = Math.max(maximo, tiempo);
        }

        // 3. Media con division decimal.
        media = (double) suma / tiempos.length;

        System.out.println("\n=== ESTADISTICAS ===");
        System.out.printf("Tiempo mas rapido: %d ms%n", minimo);
        System.out.printf("Tiempo mas lento:  %d ms%n", maximo);
        System.out.printf("Tiempo medio:      %.2f ms%n", media);

        // 4. Ordenar de menor a mayor: gana quien tarda menos.
        Arrays.sort(tiempos);

        System.out.println("\n=== CLASIFICACION ===");
        System.out.println("PUESTO    TIEMPO (MM:SS.mmm)");

        for (int i = 0; i < tiempos.length; i++) {
            minutos = tiempos[i] / MS_POR_MINUTO;
            segundos = (tiempos[i] % MS_POR_MINUTO) / MS_POR_SEGUNDO;
            milisegundos = tiempos[i] % MS_POR_SEGUNDO;

            System.out.printf("%-9d %02d:%02d.%03d%n",
                    i + 1, minutos, segundos, milisegundos);
        }

        sc.close();
    }
}
