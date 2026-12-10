package simulacro;

import java.util.Arrays;
import java.util.Scanner;

/**
 * EJERCICIO 16 - REGISTRO DE VUELTAS DE UN CIRCUITO
 *
 * Un piloto completa 8 vueltas. Introducir para cada vuelta segundos enteros
 * y milisegundos (0 a 999). Guardar cada tiempo en un array de long expresado
 * en milisegundos, calcular el total, identificar la vuelta mas rapida y
 * mostrar cuanto mas tarda la vuelta mas lenta respecto a la mas rapida.
 *
 * Sin metodos propios ni clases para gestionar tiempos.
 */
public class Ejer16 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int VUELTAS = 8;
        final long MS_POR_SEGUNDO = 1000;
        final long MS_POR_MINUTO = 60000;

        long[] tiempos = new long[VUELTAS];
        long total = 0;
        long mejor, peor, diferencia;
        long minutos, segundos, milisegundos;
        int segundosEntrada, milisegundosEntrada;
        int posicionMejor = 0;
        int posicionPeor = 0;

        // 1. Solicitar y guardar las 8 vueltas en milisegundos.
        for (int i = 0; i < tiempos.length; i++) {
            System.out.printf("%n--- Vuelta %d ---%n", i + 1);

            do {
                System.out.print("Segundos completos (0 o mas): ");
                segundosEntrada = sc.nextInt();

                if (segundosEntrada < 0) {
                    System.out.println("Los segundos no pueden ser negativos.");
                }
            } while (segundosEntrada < 0);

            do {
                System.out.print("Milisegundos restantes (0 a 999): ");
                milisegundosEntrada = sc.nextInt();

                if (milisegundosEntrada < 0 || milisegundosEntrada > 999
                        || (segundosEntrada == 0 && milisegundosEntrada == 0)) {
                    System.out.println("Introduce de 0 a 999 ms y un tiempo total mayor que cero.");
                }
            } while (milisegundosEntrada < 0 || milisegundosEntrada > 999
                    || (segundosEntrada == 0 && milisegundosEntrada == 0));

            tiempos[i] = segundosEntrada * MS_POR_SEGUNDO + milisegundosEntrada;
            total += tiempos[i];
        }

        // 2. Encontrar la vuelta mas rapida y la mas lenta con sus posiciones.
        mejor = tiempos[0];
        peor = tiempos[0];

        for (int i = 1; i < tiempos.length; i++) {
            if (tiempos[i] < mejor) {
                mejor = tiempos[i];
                posicionMejor = i;
            }
            if (tiempos[i] > peor) {
                peor = tiempos[i];
                posicionPeor = i;
            }
        }

        diferencia = peor - mejor;

        // 3. Mostrar los tiempos registrados.
        System.out.println("\n=== TIEMPOS DE LAS VUELTAS (ms) ===");
        System.out.println(Arrays.toString(tiempos));

        // 4. Convertir y mostrar el tiempo total en MM:SS.mmm.
        minutos = total / MS_POR_MINUTO;
        segundos = (total % MS_POR_MINUTO) / MS_POR_SEGUNDO;
        milisegundos = total % MS_POR_SEGUNDO;
        System.out.printf("Tiempo total: %02d:%02d.%03d%n", minutos, segundos, milisegundos);

        // 5. Identificar mejor y peor vuelta (posiciones desde 1).
        System.out.printf("Vuelta mas rapida: %d (%d ms)%n", posicionMejor + 1, mejor);
        System.out.printf("Vuelta mas lenta:  %d (%d ms)%n", posicionPeor + 1, peor);

        // 6. Diferencia entre la vuelta mas lenta y la mas rapida.
        minutos = diferencia / MS_POR_MINUTO;
        segundos = (diferencia % MS_POR_MINUTO) / MS_POR_SEGUNDO;
        milisegundos = diferencia % MS_POR_SEGUNDO;
        System.out.printf("Diferencia entre ambas: %02d:%02d.%03d%n",
                minutos, segundos, milisegundos);

        sc.close();
    }
}
