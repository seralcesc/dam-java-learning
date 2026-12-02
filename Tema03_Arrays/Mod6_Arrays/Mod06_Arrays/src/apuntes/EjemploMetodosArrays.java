import java.util.Arrays;

/**
 * ============================================================
 *  PROGRAMACION / JAVA - UNIDAD 6: ARRAYS
 *  APUNTES: METODOS DE LA CLASE java.util.Arrays
 * ============================================================
 *
 * Basado en el material de clase "arrays.pdf", paginas 24-26.
 * Metodos que aparecen en esos apuntes:
 *   1. Arrays.fill()         -> Rellenar elementos.
 *   2. Arrays.equals()       -> Comparar el contenido de dos arrays.
 *   3. Arrays.sort()         -> Ordenar elementos de menor a mayor.
 *   4. Arrays.binarySearch() -> Buscar en un array ordenado.
 *
 * IMPORTACION NECESARIA:
 *   import java.util.Arrays;
 *
 * Arrays es una clase de java.util. Sus metodos son estaticos:
 * se llaman con Arrays.metodo(...) y no requieren "new Arrays()".
 *
 * Este archivo es EJECUTABLE: Shift + F6 en NetBeans.
 * Cada seccion incluye sintaxis, explicacion y una prueba.
 *
 * ============================================================
 */
public class EjemploMetodosArrays {

    public static void main(String[] args) {

        // ========================================================
        // 1. Arrays.fill(array, valor)
        // ========================================================
        // Escribe el mismo valor en TODAS las posiciones.
        // MODIFICA el array original. No devuelve otro array.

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

        // ========================================================
        // TABLA RESUMEN PARA EL EXAMEN
        // ========================================================
        // METODO                  PARA QUE SIRVE       MODIFICA ARRAY
        // Arrays.fill(a, x)       Rellena con x          SI
        // Arrays.equals(a, b)     Compara contenidos     NO
        // Arrays.sort(a)          Ordena ascendente      SI
        // Arrays.binarySearch(a,x) Busca x ordenado       NO
        //
        // MUY IMPORTANTE:
        //  1. Los indices de un array comienzan en 0.
        //  2. En los rangos (desde, hasta), 'hasta' NO se incluye.
        //  3. Antes de binarySearch(), ordenar con sort() si es necesario.
        //  4. equals() compara contenido; == compara referencias.
        //  5. fill() y sort() modifican el array existente.
        //
        // NOTA: Arrays.toString(array), usado para mostrar ejemplos,
        // permite imprimir el array como [1, 2, 3]. Es una utilidad
        // adicional; NO es uno de los cuatro metodos de las paginas
        // 24-26 del material de examen proporcionado.
    }
}
