package apuntes;

import java.util.Arrays;

/**
 * ==================================================================================
 *  PROGRAMACION / JAVA - UNIDAD 6: ARRAYS
 *  APUNTES: AMPLIACION DE METODOS PARA ARRAYS
 * ==================================================================================
 *  METODO                         PARA QUE SIRVE                  MODIFICA ORIGINAL
 *   array.clone()            ->   Copia con igual longitud                NO
 *   Arrays.copyOf(a, n)      ->   Copia con longitud elegida              NO
 *   Arrays.copyOfRange(a,d,h)->   Copia posiciones desde d hasta h        NO
 *   Arrays.deepEquals(a, b)  ->   Compara contenido de matrices           NO
 *   Arrays.setAll(a, f)      ->   Rellena segun el indice (lambda)        SI
 *   Arrays.stream(a)         ->   Procesa elementos mediante Streams      NO (*)
 *
 * IMPORTACION NECESARIA:
 *   import java.util.Arrays;
 *
 * clone() es un metodo del propio array: original.clone().
 * Los demas se llaman desde la clase Arrays: Arrays.metodo(...).
 * (*) Crear un Stream no modifica por si solo el array original.
 *
 * IMPORTANTE:
 * 1. Los indices de un array comienzan en 0.
 * 2. En un rango (desde, hasta), 'hasta' NO se incluye.
 * 3. Con '=' no se copian elementos: dos variables comparten el mismo array.
 * 4. clone() y copyOf() crean copias independientes en arrays de tipos primitivos.
 * 5. clone() de una matriz hace una copia SUPERFICIAL: comparte los arrays interiores.
 * 6. deepEquals() compara recursivamente el contenido de matrices.
 * 7. copyOf() permite ampliar o reducir la longitud del nuevo array.
 * 8. setAll() y stream() son ampliaciones para mas adelante.
 *
 * ==================================================================================
 */

public class EjemploMetodosArrays_2 {

    public static void main(String[] args) {

        // ========================================================
        // 1. array.clone() - COPIA COMPLETA
        // ========================================================
        // SINTAXIS: tipo[] copia = original.clone();
        // NO pertenece a la clase Arrays: se llama desde el array.
        // Crea OTRO array de la misma longitud.
        // No modifica el original.

        int[] original = {10, 20, 30};
        int[] copia = original.clone();
        copia[0] = 99;

        System.out.println("1) clone original: " + Arrays.toString(original));
        // [10, 20, 30]
        System.out.println("   clone copia:    " + Arrays.toString(copia));
        // [99, 20, 30]

        // CUIDADO: esto NO hace una copia independiente:
        int[] mismaReferencia = original;
        mismaReferencia[1] = 77;
        System.out.println("   Asignacion (=): " + Arrays.toString(original));
        // [10, 77, 30] porque ambas variables apuntan al mismo array.

        // ========================================================
        // 2. Arrays.copyOf() - COPIA CON LONGITUD ELEGIDA
        // ========================================================
        // SINTAXIS: Arrays.copyOf(original, nuevaLongitud)
        // Devuelve otro array. NO modifica el original.
        // - Mayor longitud: completa con valores predeterminados.
        // - Menor longitud: se queda con los primeros elementos.
        // En int, el valor predeterminado es 0.

        int[] datos = {4, 8, 12};
        int[] ampliado = Arrays.copyOf(datos, 5);
        int[] reducido = Arrays.copyOf(datos, 2);

        System.out.println("\n2) copyOf original: " + Arrays.toString(datos));
        // [4, 8, 12]
        System.out.println("   copyOf a 5:      " + Arrays.toString(ampliado));
        // [4, 8, 12, 0, 0]
        System.out.println("   copyOf a 2:      " + Arrays.toString(reducido));
        // [4, 8]

        // ========================================================
        // 3. Arrays.copyOfRange() - COPIAR UN INTERVALO
        // ========================================================
        // SINTAXIS: Arrays.copyOfRange(array, desde, hasta)
        // 'desde' SE INCLUYE y 'hasta' NO SE INCLUYE.
        // Devuelve otro array. NO modifica el original.

        int[] serie = {10, 20, 30, 40, 50};
        int[] parte = Arrays.copyOfRange(serie, 1, 4);

        System.out.println("\n3) copyOfRange original: " + Arrays.toString(serie));
        // [10, 20, 30, 40, 50]
        System.out.println("   indices [1,4):      " + Arrays.toString(parte));
        // [20, 30, 40] (indices 1, 2 y 3).

        // ========================================================
        // 4. Arrays.deepEquals() - COMPARAR MATRICES
        // ========================================================
        // SINTAXIS: Arrays.deepEquals(matriz1, matriz2)
        // Compara recursivamente el CONTENIDO de los arrays anidados.
        // Devuelve true/false. NO modifica las matrices.

        int[][] matrizA = {{1, 2}, {3, 4}};
        int[][] matrizB = {{1, 2}, {3, 4}};

        System.out.println("\n4) equals matrices: " + Arrays.equals(matrizA, matrizB));
        // false: compara las referencias de las filas.
        System.out.println("   deepEquals:      " + Arrays.deepEquals(matrizA, matrizB));
        // true: compara los valores interiores.
        System.out.println("   deepToString:    " + Arrays.deepToString(matrizA));
        // [[1, 2], [3, 4]]

        // IMPORTANTE SOBRE clone() EN MATRICES:
        // clone() copia solo el array exterior: las filas se comparten.
        int[][] copiaSuperficial = matrizA.clone();
        copiaSuperficial[0][0] = 99;
        System.out.println("   Original tras cambiar una fila compartida: "
                + Arrays.deepToString(matrizA));
        // [[99, 2], [3, 4]]

        // ========================================================
        // 5. Arrays.setAll() - AVANZADO (NO PRIORITARIO)
        // ========================================================
        // SINTAXIS: Arrays.setAll(array, i -> expresion)
        // Calcula el valor de cada posicion a partir del indice i.
        // MODIFICA el array. Utiliza una expresion lambda.
        // Equivalente a un for que asigna array[i] = i + 1.

        int[] consecutivos = new int[5];
        Arrays.setAll(consecutivos, i -> i + 1);
        System.out.println("\n5) setAll: " + Arrays.toString(consecutivos));
        // [1, 2, 3, 4, 5]

        // ========================================================
        // 6. Arrays.stream() - AVANZADO (NO PRIORITARIO)
        // ========================================================
        // SINTAXIS: Arrays.stream(array)
        // Crea un flujo de datos para aplicar operaciones.
        // Por si solo NO modifica el array original.
        // .sum() suma los elementos de un array numerico.
        // .average() calcula un promedio; orElse(0) cubre el vacio.

        int[] cantidades = {2, 4, 6, 8};
        int suma = Arrays.stream(cantidades).sum();
        double media = Arrays.stream(cantidades).average().orElse(0);
        System.out.println("\n6) stream suma:  " + suma);  // 20
        System.out.println("   stream media: " + media); // 5.0

    }
}
