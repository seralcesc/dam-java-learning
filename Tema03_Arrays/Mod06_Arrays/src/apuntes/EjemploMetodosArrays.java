package apuntes;

import java.util.Arrays;

/**
 * ==================================================================================
 *  PROGRAMACION / JAVA - UNIDAD 6: ARRAYS
 *  APUNTES: METODOS DE LA CLASE java.util.Arrays
 * ==================================================================================
 *  METODO                          PARA QUE SIRVE                   MODIFICA ARRAY
 *   Arrays.fill(a, x)         ->    Rellena el array con x                 SI
 *   Arrays.equals(a, b)       ->    Compara el contenido de 2 arrays       NO
 *   Arrays.sort(a)            ->    Ordenar elementos de menor a mayor.    SI
 *   Arrays.binarySearch(a, x) ->    Buscar en un array ordenado.           NO
 *   Arrays.toString(a)        ->    Muestra array 1D como texto            NO
 *   Arrays.deepToString(a)    ->    Muestra arrays multidim.               NO
 *
 * IMPORTACION NECESARIA:
 *   import java.util.Arrays;
 *
 * Arrays es una clase de java.util. Sus metodos son estaticos:
 * se llaman con Arrays.metodo(...) y no requieren "new Arrays()".
 *
 * IMPORTANTE:
 * 1. Los indices de un array comienzan en 0.
 * 2. En los rangos (desde, hasta), 'hasta' NO se incluye.
 * 3. Antes de binarySearch(), ordenar con sort() si es necesario.
 * 4. equals() compara contenido; == compara referencias.
 * 5. fill() y sort() modifican el array existente.
 * 6. toString() convierte el contenido de un array 1D en un String.
 * 7. deepToString() permite visualizar arrays multidimensionales.
 * 8. toString() y deepToString() NO modifican los valores originales.
 *
 * ==================================================================================
 */

public class EjemploMetodosArrays {

    public static void main(String[] args) {

        // ========================================================
        // 1. Arrays.fill(array, valor)
        // ========================================================
        // Escribe el mismo valor en TODAS las posiciones.
        // MODIFICA el array original. No devuelve otro array.
        // ========================================================

        int[] valores = new int[6];
        Arrays.fill(valores, 9);
        System.out.println("1) fill completo: " + Arrays.toString(valores));
        // Resultado: [9, 9, 9, 9, 9, 9]

        // Arrays.fill(array, desde, hasta, valor)
        // 'desde' se INCLUYE y 'hasta' se EXCLUYE.
        Arrays.fill(valores, 2, 5, -1);
        System.out.println("   fill parcial: " + Arrays.toString(valores));
        // Resultado: [9, 9, -1, -1, -1, 9]
        // Se modifican los indices 2, 3 y 4; el indice 5 NO.

        // ========================================================
        // 2. Arrays.equals(array1, array2)
        // ========================================================
        // Devuelve true si ambos arrays tienen la misma longitud
        // y los mismos valores EN EL MISMO ORDEN; si no, false.
        // NO modifica ninguno de los arrays.
        // ========================================================

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        int[] c = {1, 3, 2};

        System.out.println("\n2) equals(a, b): " + Arrays.equals(a, b));
        // true: mismo contenido y mismo orden.
        System.out.println("   equals(a, c): " + Arrays.equals(a, c));
        // false: los valores estan en distinto orden.

        // ATENCION: a == b compara referencias, NO los elementos.
        System.out.println("   a == b: " + (a == b)); // false
        // Para comparar contenido de arrays 1D: Arrays.equals(...).

        // ========================================================
        // 3. Arrays.sort(array)
        // ========================================================
        // Ordena de menor a mayor (orden ascendente).
        // MODIFICA el array original; no crea una copia.
        // ========================================================

        int[] desordenados = {4, 5, 2, 3, 7, 8};
        Arrays.sort(desordenados);
        System.out.println("\n3) sort completo: " + Arrays.toString(desordenados));
        // Resultado: [2, 3, 4, 5, 7, 8]

        // Arrays.sort(array, desde, hasta)
        // Ordena SOLO el tramo [desde, hasta).
        // 'desde' incluido y 'hasta' excluido.
        int[] parcial = {9, 5, 8, 2, 7, 1};
        Arrays.sort(parcial, 1, 5);
        System.out.println("   sort parcial: " + Arrays.toString(parcial));
        // Resultado: [9, 2, 5, 7, 8, 1]
        // El indice 0 y el indice 5 quedan sin ordenar.

        // ========================================================
        // 4. Arrays.binarySearch(array, valor)
        // ========================================================
        // Busca un valor mediante BUSQUEDA BINARIA.
        // REQUISITO: el array debe estar ORDENADO de menor a mayor.
        // Si lo encuentra, devuelve su indice (empezando en 0).
        // Si no lo encuentra, devuelve un numero NEGATIVO.
        // NO modifica el array.
        // ========================================================

        int[] numeros = {8, 3, 12, 1, 5};
        Arrays.sort(numeros); // Paso imprescindible si no esta ordenado.
        // Ahora: [1, 3, 5, 8, 12]

        int posicion = Arrays.binarySearch(numeros, 8);
        System.out.println("\n4) Array ordenado: " + Arrays.toString(numeros));
        System.out.println("   Indice del 8: " + posicion); // 3

        posicion = Arrays.binarySearch(numeros, 7);
        if (posicion >= 0) {
            System.out.println("   El 7 aparece en el indice " + posicion);
        } else {
            System.out.println("   El 7 no aparece en el array.");
        }

        // NO confundir:
        //   Resultado >= 0  -> elemento encontrado.
        //   Resultado < 0   -> elemento NO encontrado.
        //   El resultado negativo NO tiene por que ser -1.
        //   Si hay repetidos, no se garantiza cual de sus indices devuelve.

        // ============================================================
        // 5. Arrays.toString() - MOSTRAR UN ARRAY
        // ============================================================
        //
        // Convierte el contenido de un array unidimensional en un String,
        // permitiendo mostrar todos sus elementos sin utilizar bucles.
        //
        // SINTAXIS:
        // Arrays.toString(nombreArray);
        //
        // IMPORTANTE:
        // - Devuelve un String, no modifica el array original.
        // - Muestra los elementos entre corchetes y separados por comas.
        // - Funciona con arrays de int, double, char, String, etc.
        // - Es necesario importar java.util.Arrays.
        // ============================================================

        // ------------------------------------------------------------
        // EJEMPLO 1: MOSTRAR UN ARRAY DE ENTEROS
        // ------------------------------------------------------------
        int[] numeross = {10, 20, 30, 40, 50};
        System.out.println(Arrays.toString(numeross));
        // Resultado: [10, 20, 30, 40, 50]


        // ------------------------------------------------------------
        // EJEMPLO 2: MOSTRAR UN ARRAY DE DECIMALES
        // ------------------------------------------------------------
        double[] precios = {12.5, 8.75, 20.0};
        System.out.println(Arrays.toString(precios));
        // Resultado: [12.5, 8.75, 20.0]


        // ------------------------------------------------------------
        // EJEMPLO 3: MOSTRAR UN ARRAY DE STRINGS
        // ------------------------------------------------------------
        String[] nombres = {"Ana", "Luis", "Pedro"};
        System.out.println(Arrays.toString(nombres));
        // Resultado: [Ana, Luis, Pedro]


        // ------------------------------------------------------------
        // EJEMPLO 4: MOSTRAR UN ARRAY DESPUÉS DE MODIFICARLO
        // ------------------------------------------------------------
        int[] valoress = {5, 2, 9, 1, 7};
        System.out.println("Original: " + Arrays.toString(valores));
        Arrays.sort(valoress);
        System.out.println("Ordenado: " + Arrays.toString(valores));
        // Resultado:
        // Original: [5, 2, 9, 1, 7]
        // Ordenado: [1, 2, 5, 7, 9]


        // ------------------------------------------------------------
        // EJEMPLO 5: DIFERENCIA ENTRE IMPRIMIR EL ARRAY Y SU CONTENIDO
        // ------------------------------------------------------------
        int[] datos = {1, 2, 3};
        System.out.println(datos);
        // Muestra una representación de la referencia del array,
        // NO sus elementos.
        System.out.println(Arrays.toString(datos));
        // Resultado: [1, 2, 3]

        // ------------------------------------------------------------
        // RECORDATORIO
        // ------------------------------------------------------------
        // Arrays.toString(array)  -> Arrays unidimensionales.
        //
        // Arrays.deepToString(array) -> Arrays multidimensionales.
        // Ejemplo con una matriz:
        // int[][] matriz = {{1, 2}, {3, 4}};
        // System.out.println(Arrays.deepToString(matriz));
        // Resultado: [[1, 2], [3, 4]]
        // ------------------------------------------------------------
    }
}
