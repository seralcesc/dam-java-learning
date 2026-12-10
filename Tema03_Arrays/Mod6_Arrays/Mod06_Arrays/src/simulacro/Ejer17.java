package simulacro;
import java.util.Scanner;
/** Ejer17: Sumar milisegundos a un cronometro y normalizar su formato. */
public class Ejer17 {
    private static String formato(long ms) {
        return String.format("%02d:%02d:%02d.%03d", ms / 3_600_000,
                (ms / 60_000) % 60, (ms / 1_000) % 60, ms % 1_000);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long horas, minutos, segundos, milisegundos, incremento;
        do {
            System.out.print("Horas (>=0): ");
            horas = sc.nextLong();
        } while (horas < 0);
        do {
            System.out.print("Minutos (0-59): ");
            minutos = sc.nextLong();
        } while (minutos < 0 || minutos > 59);
        do {
            System.out.print("Segundos (0-59): ");
            segundos = sc.nextLong();
        } while (segundos < 0 || segundos > 59);
        do {
            System.out.print("Milisegundos (0-999): ");
            milisegundos = sc.nextLong();
        } while (milisegundos < 0 || milisegundos > 999);
        do {
            System.out.print("Milisegundos a sumar (>=0): ");
            incremento = sc.nextLong();
        } while (incremento < 0);

        long inicial = horas * 3_600_000 + minutos * 60_000
                + segundos * 1_000 + milisegundos;
        long finalMs = inicial + incremento;
        System.out.println("Inicial: " + formato(inicial));
        System.out.println("Final:   " + formato(finalMs));
    }
}
