import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN: [EXAMEN] 
 * EJERCICIO: [01]
 *
 * AUTOR: Sergio Alcántara Escudero FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio01 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int altura, opcion;
		double cateto1, cateto2, hipotenusa, resultado;

		System.out.println("::: Cálculos sobre un triángulo :::");
		System.out.println("Introduce los datos que conozcas:");
		System.out.println("Elige una opción (1.Dos catetos | 2. Cateto e hipotenusa");
		opcion = sc.nextInt();

		if (opcion < 1 || opcion > 2) {
			System.out.println("Opción inválida.");
		} else if (opcion == 1) {
			System.out.println("Introduce el valor del cateto 1: ");
			cateto1 = sc.nextDouble();
			System.out.println("Introduce el valor del cateto 2: ");
			cateto2 = sc.nextDouble();
			if (cateto1 < 1 || cateto2 < 1) {
				System.out.println("Datos introducidos incorrectos");
			} else {
				resultado = Math.sqrt(Math.pow(cateto2, 2)+ Math.pow(cateto1, 2));
				System.out.printf("Resultado = %.2f%n", resultado);
			}
		} else {
			System.out.println("Introduce el valor del cateto: ");
			cateto1 = sc.nextDouble();
			System.out.println("Introduce el valor de la hipotenusa: ");
			cateto2 = sc.nextDouble();
			if (cateto1 < 1 || cateto2 < 1 || cateto2 < cateto1) {
				System.out.println("El triángulo no es válido.");
			} else {
				resultado = Math.sqrt(Math.pow(cateto2, 2)+ Math.pow(cateto1, 2));
				System.out.printf("Resultado = %.2f%n", resultado);
			}
		}
		System.out.println("Fin del programa.");

	}

}
