package simulacro;
import java.util.Arrays;
import java.util.Scanner;
/** Ejer16: Ranking de los tiempos de diez corredores. */
public class Ejer16 {
    private static String formato(long ms) {
        return String.format("%02d:%02d:%02d.%03d", ms / 3_600_000,
                (ms / 60_000) % 60, (ms / 1_000) % 60, ms % 1_000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int CORREDORES = 10;
        long[] tiempos = new long[CORREDORES];
        double suma = 0;

        for (int i = 0; i < tiempos.length; i++) {
            do {
                System.out.printf("Corredor %d, tiempo en ms (>0): ", i + 1);
                tiempos[i] = sc.nextLong();
                if (tiempos[i] <= 0) System.out.println("Tiempo incorrecto.");
            } while (tiempos[i] <= 0);
            suma += tiempos[i];
        }

        long menor = tiempos[0], mayor = tiempos[0];
        for (long tiempo : tiempos) {
            menor = Math.min(menor, tiempo);
            mayor = Math.max(mayor, tiempo);
        }
        double media = suma / tiempos.length;
        long[] clasificacion = tiempos.clone(); // No alterar el array original.
        Arrays.sort(clasificacion);

        System.out.println("\n=== CLASIFICACION ===");
        for (int i = 0; i < clasificacion.length; i++) {
            System.out.printf("Pos. %d - %s%n", i + 1, formato(clasificacion[i]));
        }
        System.out.println("Mas rapido: " + formato(menor));
        System.out.println("Mas lento:  " + formato(mayor));
        System.out.printf("Media: %.2f ms (aprox. %s)%n", media, formato(Math.round(media)));
    }
}
