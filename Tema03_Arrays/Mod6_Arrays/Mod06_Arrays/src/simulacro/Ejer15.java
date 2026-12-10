package simulacro;
import java.util.Scanner;
/** Ejer15: Descomponer milisegundos en horas, minutos, segundos y milisegundos. */
public class Ejer15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long total;
        do {
            System.out.print("Milisegundos (>= 0): ");
            total = sc.nextLong();
            if (total < 0) System.out.println("El tiempo no puede ser negativo.");
        } while (total < 0);

        long horas = total / 3_600_000;
        long minutos = (total % 3_600_000) / 60_000;
        long segundos = (total % 60_000) / 1_000;
        long milisegundos = total % 1_000;

        System.out.printf("Tiempo: %02d:%02d:%02d.%03d%n",
                horas, minutos, segundos, milisegundos);
    }
}
