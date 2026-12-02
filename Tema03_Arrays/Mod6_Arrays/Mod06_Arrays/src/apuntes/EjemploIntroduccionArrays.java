package apuntes;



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


public class EjemploIntroduccionArrays {

    public static void main(String[] args) {

        // Arrays (Matrices, Arreglos): sinónimos
        // Matrices: Arrays de una dimensión.
        // Arrays suele usarse para 2D.

        // Estructura de datos que contiene una colección de valores del mismo tipo. Esos datos
        // suelen tener alguna relación entre si

        // No permite almacenar datos de distinto tipo u objetos (del mismo tipo)


        // DECLARACIÓN:

        int [] edades = new int[10]; // el número indica la capacidad del array. El primer índice es el 0.

        int [] edades2;
        edades2 = new int[5];

        // ASIGNAR VALORES INDIVIDUALMENTE:

        edades [0] = 15;
        edades [1] = 18;
        edades [2] = 21;
        edades [3] = 35;

        // DECLARACIÓN Y ASIGNACIÓN DE VALORES SIMULTáNEAMENTE:

        int [] numeros = {15, 18, 21, 35, 43};

        // MOSTRAR POR PANTALLA UN VALOR DEL ARRAY:

        System.out.println("Posición 3 del array \"edades\" :" + edades[3]);

        // ACCESO A LOS DATOS DEL ARRAY CON FOR:

        for (int i = 0; i < edades.length; i++) {
            System.out.println("Índice: " + i + " del array");
            System.out.println(edades[i]);

        }

        // MOSTRAR DATOS DE LOS ARRAYS CON FOR-EACH:

        for (int numero : numeros) {
            System.out.println("Número: " + numero);
        }





    } // main

} // class