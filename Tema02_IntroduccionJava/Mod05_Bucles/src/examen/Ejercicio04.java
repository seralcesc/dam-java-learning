import java.awt.GraphicsConfigTemplate;
import java.util.Scanner;

/**
 * ========== PROGRAMACIÓN / JAVA ==========
 *
 * RELACIÓN: [EXAMEN] 
 * EJERCICIO: [04]
 *
 * AUTOR: Sergio Alcántara Escudero FECHA: 30 nov 2026
 * =========================================
 */
public class Ejercicio04 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int cantidad1, cantidad2, cantidad3, opcion1, cantidadTotal, cantidadTemp;
		double precio1, precio2, precio3, descuento1, descuento2, descuento3, precioDescontado1, precioDescontado2,
				precioDescontado3;
		final double GENERAL = 12.50;
		final double REDUCIDA = 8.00;
		final double VIP = 20.00;
		final int DESCUENTO = 10;

		cantidad1 = 0;
		cantidad2 = 0;
		cantidad3 = 0;
		precio1 = 0;
		precio2 = 0;
		precio3 = 0;
		descuento1 = 0;
		descuento2 = 0;
		descuento3 = 0;

		System.out.println("::: BIENVENIDO A SU APLICACIÓN DE COMPRA DE ENTRADAS :::");
		System.out.println(">>> ¿Tipo de entrada?");
		System.out.println("1. General");
		System.out.println("2. Reducida");
		System.out.println("3. VIP");
		System.out.println("0. Comprar");
		
			System.out.println("Elija una opción: ");
			opcion1 = sc.nextInt();

			if (opcion1 < 1 && opcion1 > 3) {
				System.out.println(">>> Opción incorrecta.");
			} else {
				switch (opcion1) {
				case 1: {
					System.out.println("¿Cantidad?");
					cantidadTemp = sc.nextInt();
					cantidad1 += cantidadTemp;
					precio1 = cantidad1 * GENERAL;
					break;
				}
				case 2: {
					System.out.println("¿Cantidad?");
					cantidadTemp = sc.nextInt();
					cantidad2 += cantidadTemp;
					precio2 = cantidad2 * REDUCIDA;
					break;
				}
				case 3: {
					System.out.println("¿Cantidad?");
					cantidadTemp = sc.nextInt();
					cantidad3 += cantidadTemp;
					precio3 = cantidad3 * VIP;
					break;
				}
				}

				cantidadTotal = cantidad1 + cantidad2 + cantidad3;

				if (cantidadTotal < 1) {
					System.out.println("Error. No ha seleccionado ninguna entrada.");
				} else {
					System.out.println("SUBTOTAL:");

					if (cantidad1 < 5) {
						System.out.printf("General: %d | Precio(ud.): %.2f | Total: %.2f €%n", cantidad1, GENERAL, precio1);
					} else {
						descuento1 = precio1 * DESCUENTO / 100;
						precioDescontado1 = precio1 - descuento1;
						System.out.printf("General: %d | Precio(ud.): %.2f | Descuento: %.2f | Total: %.2f €%n", cantidad1,
								GENERAL, descuento1, precioDescontado1);
					}

					if (cantidad2 < 5) {
						System.out.printf("Reducida: %d | Precio(ud.): %.2f | Total: %.2f €%n", cantidad2, REDUCIDA,
								precio2);

					} else {
						descuento2 = precio2 * DESCUENTO / 100;
						precioDescontado2 = precio2 - descuento2;
						System.out.printf("Reducida: %d | Precio(ud.): %.2f | Descuento: %.2f | Total: %.2f €%n", cantidad1,
								REDUCIDA, descuento2, precioDescontado2);
					}

					if (cantidad3 < 5) {
						System.out.printf("General: %d | Precio(ud.): %.2f | Total: %.2f €%n", cantidad3, VIP, precio3);
					} else {
						descuento3 = precio2 * DESCUENTO / 100;
						precioDescontado3 = precio2 - descuento3;
						System.out.printf("Reducida: %d | Precio(ud.): %.2f | Descuento: %.2f | Total: %.2f €%n", cantidad1,
								VIP, descuento3, precioDescontado3);
					}

					System.out.println("TOTAL:");
					System.out.println("Total entradas compradas: " + cantidadTotal);
					if (cantidadTotal < 5) {
						
						System.out.printf("Total pagado: %.2f €.%n", precio1 + precio2 + precio3);
					} else {
						System.out.printf("Total pagado: %.2f €.%n", (precio1-descuento1) + (precio2-descuento2) + (precio3-descuento3));
					}

				}

			}
		
		System.out.println("Fin del programa.");

	}

}
