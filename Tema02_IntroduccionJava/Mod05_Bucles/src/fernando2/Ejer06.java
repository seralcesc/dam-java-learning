package fernando2;

// <editor-fold defaultstate="collapsed" desc="RECORDATORIOS ECLIPSE / JAVA">
/*
 * ========== RECORDATORIOS ECLIPSE / JAVA ==========
 *
 * EDICIÓN EN ECLIPSE:
 * -------------------
 * Shift + Home / End   : Seleccionar línea completa
 * Alt + Flecha Arriba/Abajo : Desplazar línea seleccionada
 * Ctrl + D             : Eliminar línea actual
 * Ctrl + Shift + C     : Comentar o descomentar líneas (o Ctrl + /)
 * Ctrl + Shift + F     : Formatear código (sangría y espacios)
 *
 * AYUDAS:
 * -------
 * Ctrl + Shift + O     : Organizar e importar clases automáticamente
 * Ctrl + Espacio       : Autocompletado (escribir 'scanner' + Tab/Enter)
 * Alt + Shift + S      : Menú contextual para generar código (Getters, Setters...)
 * F11                  : Ejecutar aplicación en modo Debug / Ctrl + F11 : Ejecutar normal
 *
 * STRING.FORMAT:
 * --------------
 * println()        | System.out.println("Texto" + variable);       |   Mostrar texto y valores
 * printf()         | System.out.printf("Texto %.2f%n", variable);  |   Mostrar texto con formato
 * String.format()  | String.format("Texto %.2f", variable);        |   Crear un String formateado
 *
 * %d       entero
 * %f       decimal (6 decimales por defecto)
 * %.1f     decimal (con 1 decimal)
 * %.2f     decimal (con 2 decimales)
 * %03d     Mínimo 3 posiciones, rellenando con ceros    (005)
 * %s       cadena de texto
 * %c       char
 * %n       salto de línea (printf no lo hace por defecto)
 * \t       tabulación
 * \n       salto de línea (print o println)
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
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * MÓDULO: [X]
 * RELACIÓN: [X]
 * EJERCICIO: [XX]
 *
 * ENUNCIADO:
 * [Escribir aquí el enunciado del ejercicio]
 *
 * AUTOR: Sergio Alcántara Escudero
 * FECHA: 26 nov 2026
 * =========================================
 */
public class Ejer06 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		int altura = 5;
		
		for (int i = 1; i <= altura; i++) {
			for (int j = 1; j <= altura - i; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("x ");
			}
			System.out.println();
		}
		// altura-1 para que se junten los triangulos
		for (int i = altura-1; i >= 1; i--) {
			for (int j = 1; j <= altura-i; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= 2 * i -1; j++) {
				System.out.print("x ");
			}
			System.out.println();

		}
		System.out.println();
		int ancho = 5;
		// segun el ancho
		for (int i = ancho; i >= 1; i--) {
			for (int j = 1; j <= ancho - i; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("x ");
			}
			System.out.println();
		}
		// ancho-1 en el for para que se junten las piramides
		for (int i = 1; i <= ancho; i++) {
			for (int j = 1; j <= ancho - i; j++) {
				System.out.print("  ");
			}
			for (int j = 1; j <= 2 * i - 1; j++) {
				System.out.print("x ");
			}
			System.out.println();
		}




	}

}
