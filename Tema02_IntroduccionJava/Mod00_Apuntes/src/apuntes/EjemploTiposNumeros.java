package apuntes;

/*
 * ============================================================
 * TIPOS DE NÚMEROS: DEL ENUNCIADO AL CÓDIGO
 * ============================================================
 *
 * NATURALES (N): enteros no negativos. Ejemplos: 0, 8, 32, 577.
 *   En estos apuntes se incluye el 0. Si se piden enteros
 *   positivos, el 0 no se admite. Se usa n >= 0 o n > 0,
 *   respectivamente, después de leer un entero.
 *
 * ENTEROS (Z): valores sin parte fraccionaria. Incluyen negativos,
 *   el 0 y positivos. Ejemplos: -5, 0, 3, 247.
 *
 * RACIONALES (Q): se pueden escribir como a/b, con a y b enteros
 *   y b distinto de 0. Sus decimales son finitos o periódicos.
 *   Ejemplos: 0,5 = 1/2; 0,33 = 33/100; -0,75 = -3/4.
 *   Tanto 0,33 como 0,333... son racionales, pero solo el segundo
 *   equivale a 1/3 (el 3 se repite indefinidamente).
 *   Los enteros también son racionales: 3 = 3/1.
 *
 * IRRACIONALES: no se pueden escribir como a/b con a y b enteros.
 *   Su expresión decimal es infinita y no periódica.
 *   Ejemplos: pi, raíz de 2 y e. El decimal 3,14 sí es racional;
 *   es una aproximación de pi, no pi.
 *
 * REALES (R): reúnen a los racionales y a los irracionales.
 *   Incluyen a todos los enteros, no solo a números con decimales.
 *   Ejemplos: 3, 3,14, 5,1, -0,75 y pi son todos reales.
 *
 * En resumen: naturales ⊂ enteros ⊂ racionales ⊂ reales.
 * Los irracionales son los reales que no son racionales.
 *
 * EN JAVA
 * -------
 * - Para un entero se suele usar int; si no cabe, puede usarse long
 *   dentro de su rango. Ninguno impide por sí solo los negativos.
 * - Para cálculos con decimales se suele usar double (o float con
 *   menos precisión). Un double no almacena todos los reales
 *   exactamente: Math.PI, Math.sqrt(2) y Math.E son aproximaciones.
 * - En el código se escribe 5.1, con punto decimal.
 * - Si el enunciado pide un entero, Scanner.nextInt() lee un entero;
 *   Scanner.nextDouble() lee un valor de tipo double. El separador
 *   que admite Scanner depende de su configuración regional.
 * - Guardar una división en double no evita la división entera:
 *   al menos un operando debe ser decimal antes de dividir.
 *
 * EXTRA: PARES E IMPARES (solo para enteros)
 * - Par: el resto al dividir entre 2 es 0, también para el 0.
 * - Impar: el resto no es 0. Se usa n % 2 != 0, no n % 2 == 1,
 *   porque el resto de un entero negativo también puede ser negativo.
 */
public class EjemploTiposNumeros {

    public static void main(String[] args) {
        int entero = -5;
        int cero = 0;
        double real = 5.1;
        double racional = -3.0 / 4;
        double tercio = 1.0 / 3;
        double divisionEntera = 3 / 2;
        double divisionDecimal = 3.0 / 2;

        System.out.println("--- NATURALES Y ENTEROS ---");
        System.out.println("-5 es natural: " + (entero >= 0));  // false
        System.out.println("0 es natural: " + (cero >= 0));    // true
        System.out.println("0 es positivo: " + (cero > 0));    // false

        System.out.println();
        System.out.println("--- REALES, RACIONALES E IRRACIONALES ---");
        System.out.println("Ejemplo real: " + real);            // 5.1
        System.out.println("-3/4 = " + racional);                // -0.75
        System.out.println("1/3 aproximado = " + tercio);        // 0.3333333333333333
        System.out.println("Pi aproximado = " + Math.PI);
        System.out.println("Raíz de 2 aproximada = " + Math.sqrt(2));
        System.out.println("e aproximado = " + Math.E);

        System.out.println();
        System.out.println("--- DIVISIÓN Y RESTO ---");
        System.out.println("3 / 2 guardado como double = " + divisionEntera);  // 1.0
        System.out.println("3.0 / 2 = " + divisionDecimal);                   // 1.5
        System.out.println("0 es par: " + (cero % 2 == 0));                   // true
        System.out.println("-5 es impar: " + (entero % 2 != 0));              // true
    }
}
