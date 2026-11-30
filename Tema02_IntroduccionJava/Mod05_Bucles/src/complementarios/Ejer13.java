package complementarios;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [5]
 * RELACIÓN: [COMPLEMENTARIOS]
 * EJERCICIO: [13]
 *
 * ENUNCIADO:
 * Generar 5 números aleatorios entre 0 y 10, que serán almacenados en 5
 * variables llamadas, “nota1”, “nota2” …, utilizar el método Math.random.
 * - Calcular el promedio de las 5 notas.
 * - Mostrar el resultado del promedio en pantalla.
 *
 * AUTOR: Sergio Alcántara Escudero
 * =========================================
 */
public class Ejer13 {

    public static void main(String[] args) {
        int nota1, nota2, nota3, nota4, nota5;
        double media;

        nota1 = (int) (Math.random() * 11);
        nota2 = (int) (Math.random() * 11);
        nota3 = (int) (Math.random() * 11);
        nota4 = (int) (Math.random() * 11);
        nota5 = (int) (Math.random() * 11);

        media = (nota1 + nota2 + nota3 + nota4 + nota5) / 5.0;

        System.out.println("-- NOTAS A EVALUAR --");
        System.out.println(String.format(
                "Nota 1: %d\nNota 2: %d\nNota 3: %d\nNota 4: %d\nNota 5: %d",
                nota1, nota2, nota3, nota4, nota5));
        System.out.printf("NOTA MEDIA: %.2f%n", media);
    } // main

} // class
