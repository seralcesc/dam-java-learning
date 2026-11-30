import javax.swing.JOptionPane;

/**
 * ============================================================
 * APUNTES JAVA - ENTRADA Y SALIDA CON JOptionPane
 * ============================================================
 * Nivel: DAM 1.º - iniciación
 *
 * ¿QUÉ ES JOptionPane?
 * ------------------------------------------------------------
 * Es una clase de javax.swing que permite mostrar ventanas
 * emergentes (cuadros de diálogo) para pedir o mostrar datos.
 *
 * Import necesario:
 *     import javax.swing.JOptionPane;
 *
 * DIFERENCIA CON Scanner
 * ------------------------------------------------------------
 * Scanner:
 *     Scanner sc = new Scanner(System.in);
 *     int edad = sc.nextInt();         // Lee directamente int
 *     String nombre = sc.nextLine();   // Lee texto
 *
 * JOptionPane:
 *     String texto = JOptionPane.showInputDialog("Edad:");
 *     int edad = Integer.parseInt(texto);
 *
 * ATENCIÓN: showInputDialog() devuelve String, o null si se
 * pulsa Cancelar o se cierra el diálogo. No convierte números.
 *
 * ¿ES CASTING?
 * ------------------------------------------------------------
 * No exactamente. Pasar de String a int/double es CONVERTIR
 * o PARSEAR, usando Integer.parseInt / Double.parseDouble.
 * El casting es otra operación, por ejemplo:
 *     double decimal = 4.8;
 *     int entero = (int) decimal;       // Casting: entero = 4
 * No funciona escribir (int) "25" para convertir un String.
 *
 * CONVERSIONES HABITUALES
 * ------------------------------------------------------------
 * String a int:     Integer.parseInt(texto)
 * String a long:    Long.parseLong(texto)
 * String a double:  Double.parseDouble(texto)
 * String a float:   Float.parseFloat(texto)
 * String a boolean: Boolean.parseBoolean(texto)
 * String a char:    texto.charAt(0)    (si no esta vacio)
 *
 * EJEMPLOS BÁSICOS (fragmentos de código)
 * ------------------------------------------------------------
 * Leer texto:
 *     String nombre = JOptionPane.showInputDialog("Nombre:");
 *
 * Leer entero:
 *     String entrada = JOptionPane.showInputDialog("Edad:");
 *     int edad = Integer.parseInt(entrada);
 *
 * Leer decimal (escribir 1.75, con punto):
 *     String entrada = JOptionPane.showInputDialog("Altura:");
 *     double altura = Double.parseDouble(entrada);
 *
 * Leer un carácter:
 *     String entrada = JOptionPane.showInputDialog("Símbolo:");
 *     char simbolo = entrada.charAt(0);
 *
 * Mostrar una ventana:
 *     JOptionPane.showMessageDialog(null, "Hola");
 *     JOptionPane.showMessageDialog(null, "Edad: " + edad);
 *
 * PREGUNTA SÍ / NO
 * ------------------------------------------------------------
 * int respuesta = JOptionPane.showConfirmDialog(
 *         null, "¿Continuar?", "Pregunta",
 *         JOptionPane.YES_NO_OPTION);
 *
 * if (respuesta == JOptionPane.YES_OPTION) { ... }
 *
 * Si se cierra el diálogo puede devolverse CLOSED_OPTION.
 *
 * VALIDACIONES QUE CONVIENE RECORDAR
 * ------------------------------------------------------------
 * 1. Cancelar showInputDialog => null.
 * 2. Aceptar sin escribir => cadena vacía "".
 * 3. "abc" en Integer.parseInt => NumberFormatException.
 * 4. Double.parseDouble acepta habitualmente punto decimal:
 *       "4.5" -> 4.5; "4,5" -> error.
 *    Para permitir coma y punto en ejemplos básicos:
 *       entrada = entrada.replace(',', '.');
 *    (Sigue siendo necesario validar que sea un número.)
 * 5. JOptionPane es una ventana, no una consola. El programa
 *    puede mezclarlo con System.out, pero suele ser más claro
 *    mantener la entrada/salida en el mismo medio.
 *
 * EJEMPLO EJECUTABLE
 * ------------------------------------------------------------
 * El ejemplo pide el nombre, la edad y la altura mediante diálogos.
 * Antes de mostrar los resultados, comprueba si se ha cancelado la entrada,
 * si se ha dejado un campo vacío o si un número es inválido.
 *
 * Integer.parseInt y Double.parseDouble convierten el texto en números.
 * Cuando el texto tiene un formato numérico inválido, la conversión lanza
 * NumberFormatException. El bloque catch permite mostrar un mensaje
 * de error en una ventana.
 */
public class Apuntes_JOptionPane {

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog(null, "Introduce tu nombre:");

        if (nombre == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada.");
            return;
        }
        nombre = nombre.trim();
        if (nombre.isBlank()) {
            JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
            return;
        }

        String entradaEdad = JOptionPane.showInputDialog(null, "Introduce tu edad (entero):");
        if (entradaEdad == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada.");
            return;
        }

        String entradaAltura = JOptionPane.showInputDialog(null, "Introduce tu altura en metros (ej. 1.75):");
        if (entradaAltura == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada.");
            return;
        }

        try {
            int edad = Integer.parseInt(entradaEdad.trim());
            double altura = Double.parseDouble(entradaAltura.trim().replace(',', '.'));

            if (edad < 0 || !Double.isFinite(altura) || altura <= 0) {
                JOptionPane.showMessageDialog(null, "Introduce una edad válida y una altura positiva.");
                return;
            }

            JOptionPane.showMessageDialog(null,
                    "Nombre: " + nombre + "\n"
                    + "Edad: " + edad + " años\n"
                    + String.format(java.util.Locale.forLanguageTag("es-ES"), "Altura: %.2f m", altura));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Error: edad y altura deben contener números válidos.",
                    "Dato incorrecto", JOptionPane.ERROR_MESSAGE);
        }
    }
}
