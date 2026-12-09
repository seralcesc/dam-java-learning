package simulacro;

import java.util.Arrays;
import java.util.Scanner;



// <editor-fold defaultstate="collapsed" desc="RECORDATORIOS NETBEANS / JAVA">
/*
 * ========== RECORDATORIOS NETBEANS / JAVA ==========
 *
 * EDICIÓN:
 * --------
 * Home + Shift + End   : Seleccionar línea completa
 * Alt + Shift + Flecha : Desplazar línea seleccionada
 * Ctrl + E             : Eliminar línea actual
 * Ctrl + 7             : Comentar o descomentar (Tambiém Ctrl + Shift + C)
 * Alt + Shift + F      : Formatear y aplicar sangría
 * Ctrl + R             : (sobre la variable) Cambia el nombre a todas las variables iguales
 *
 * AYUDAS:
 * -------
 * Ctrl + Shift + I   : Corregir y añadir imports
 * Alt + Shift + I    : Importar clase seleccionada
 * Ctrl + Espacio     : Autocompletado
 * Alt + Insert       : Generar código
 * Shift + F6         : Ejecutar archivo actual
 * scaner + Tab       : Crear Scanner sc con import automático
 *
 * STRING.FORMAT:
 * --------------
 * println()        | System.out.println("Texto" + variable);       |    Mostrar texto y valores
 * printf()         | System.out.printf("Texto %.2f%n", variable);  |    Mostrar texto con formato
 * String.format()	| String.format("Texto %.2f", variable);        |    Crear un String formateado
 *
 * %d       entero
 * %f       decimal (6 decimales por defecto)
 * %.1f     decimal (con 1 decimal)
 * %.2f     decimal (con 2 decimales)
 * %03d     Mínimo 3 posiciones, rellenando con ceros	(005)
 * %s       cadena de texto
 * %c       char
 * %n       salto de linea (printf no lo hace por defecto)
 * \t       tabulación
 * \n       Salto de línea (print o println)
 * \'       Mostrar comilla simple '
 * %%       muestra el símbolo %
 * \"       \"Teclado\" => "Teclado"
 *
 * ARRAYS:
 * -------
 * java.util.Arrays
 *
 * ELIMINAR ESTE BLOQUE ANTES DE ENTREGAR.
 * ====================================================
 */
// </editor-fold>

/**
 * ================================================
 *
 * MÓDULO:     [6]
 * RELACIÓN:   [SIMULACRO]
 * EJERCICIO:  [03]
 * FECHA:      09/12/2026
 *
 * ------------------------------------------------
 * ENUNCIADO
 * ------------------------------------------------
 *
 * Dos equipos tienen 6 jugadores cada uno. Solicita las puntuaciones enteras de los
 * doce participantes, almacenando las de cada equipo en un array independiente.
 * Determina si ambos equipos tienen exactamente las mismas puntuaciones en el mismo
 * orden. Además, muestra la suma total de puntos de cada equipo e indica cuál ha
 * obtenido más puntos, o si han empatado.
 *
 * ------------------------------------------------
 * AUTOR: Sergio Alcántara Escudero
 * ================================================
 */

public class Ejer04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sumaA, sumaB;
        final int JUGADORES = 6;

        int [] equipoA = new int [JUGADORES];
        int [] equipoB = new int [JUGADORES];

        sumaA = 0;
        sumaB = 0;

        System.out.println("Introduce la puntuación de los jugadores del Equipo A:");
        for (int i = 0; i < equipoA.length; i++) {
            do {
                System.out.println("Jugador " + (i+1) + " :");
                equipoA[i] = sc.nextInt();
                if(equipoA[i] < 0){
                    System.out.println("La puntuación no puede ser negativa.");
                }
            } while (equipoA[i] < 0);
            sumaA += equipoA[i];
        }
        System.out.println();

        System.out.println("Introduce la puntuación de los jugadores del Equipo B:");
        for (int i = 0; i < equipoB.length; i++) {
            do {
                System.out.println("Jugador " + (i+1) + " :");
                equipoB[i] = sc.nextInt();
                if(equipoB[i] < 0){
                    System.out.println("La puntuación no puede ser negativa.");
                }
            } while (equipoB[i] < 0);
            sumaB += equipoB[i];
        }
        System.out.println();

        if (Arrays.equals(equipoA, equipoB)) {
            System.out.println("La puntuación de los equipos es la misma.");
        } else {
            System.out.println("La puntuación de los equipos no es la misma.");
        }
        System.out.println();

        if (sumaA > sumaB) {
            System.out.println("Ha ganado el Equipo A: "  + sumaA + ":" + sumaB);
        } else if (sumaB > sumaA) {
            System.out.println("Ha ganado el Equipo B: "  + sumaA + ":" + sumaB);
        } else {
            System.out.println("Han empatado: " + sumaA + ":" + sumaB);
        }

    } // main

} // class