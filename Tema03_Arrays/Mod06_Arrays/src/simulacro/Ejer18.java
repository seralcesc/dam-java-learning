package simulacro;
import java.util.Arrays;
import java.util.Scanner;
/** Ejer18: Analizar ocho vueltas de un circuito. */
public class Ejer18 {
    private static String formato(long ms) {
        return String.format("%02d:%02d:%02d.%03d", ms / 3_600_000,
                (ms / 60_000) % 60, (ms / 1_000) % 60, ms % 1_000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int VUELTAS = 8;
        long[] tiempos = new long[VUELTAS];
        long total = 0;

        for (int i = 0; i < tiempos.length; i++) {
            do {
                System.out.printf("Vuelta %d, tiempo en ms (>0): ", i + 1);
                tiempos[i] = sc.nextLong();
                if (tiempos[i] <= 0) System.out.println("Tiempo incorrecto.");
            } while (tiempos[i] <= 0);
            total += tiempos[i];
        }

        long rapido = tiempos[0], lento = tiempos[0];
        int indiceRapido = 0, indiceLento = 0;
        for (int i = 1; i < tiempos.length; i++) {
            if (tiempos[i] < rapido) {
                rapido = tiempos[i];
                indiceRapido = i;
            }
            if (tiempos[i] > lento) {
                lento = tiempos[i];
                indiceLento = i;
            }
        }

        System.out.println("\nTiempos originales (ms): " + Arrays.toString(tiempos));
        System.out.println("Tiempo total: " + formato(total));
        System.out.printf("Vuelta mas rapida: %d (%s)%n", indiceRapido + 1, formato(rapido));
        System.out.printf("Vuelta mas lenta:  %d (%s)%n", indiceLento + 1, formato(lento));
        System.out.println("Diferencia: " + formato(lento - rapido));
    }
}
