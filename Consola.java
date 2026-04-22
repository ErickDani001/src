import java.util.Scanner;

/**
 * Utilidades de interfaz de consola: colores ANSI, limpieza de pantalla y formateo.
 *
 * <p>Todos los métodos son {@code static} para poder usarlos sin instanciar la clase.
 * Centraliza toda la lógica visual de la aplicación para que el resto del código
 * no tenga que manejar códigos de color ni detectar el tipo de terminal directamente.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 */
public class Consola {

    /** Restablece todos los atributos de color y formato. */
    public static final String RESET    = "\033[0m";

    /** Activa el texto en negrita. */
    public static final String NEGRITA  = "\033[1m";

    /** Cian brillante con negrita. Usado en encabezados de tipo de dispositivo. */
    public static final String CIAN     = "\033[1;96m";

    /** Verde brillante. Usado en mensajes de éxito. */
    public static final String VERDE    = "\033[92m";

    /** Rojo brillante. Usado en mensajes de error. */
    public static final String ROJO     = "\033[91m";

    /** Amarillo brillante. Usado en etiquetas y prompts de entrada. */
    public static final String AMARILLO = "\033[93m";

    /** Gris. Usado en texto secundario y especificaciones. */
    public static final String GRIS     = "\033[90m";

    /** Magenta brillante. Disponible para usos adicionales. */
    public static final String MAGENTA  = "\033[95m";

    /** Línea horizontal de 44 guiones para separar secciones en menús. */
    private static final String SEP = "─".repeat(44);

    /**
     * Limpia la pantalla de forma adaptativa según el entorno de ejecución.
     *
     * <p>Si la aplicación corre en una terminal real (detectado con
     * {@code System.console() != null}), ejecuta el comando {@code clear}
     * del sistema operativo. Si {@code clear} falla, usa la secuencia ANSI
     * {@code \033[H\033[2J\033[3J} como respaldo.</p>
     *
     * <p>Si corre en la consola de un IDE sin emulación de terminal
     * ({@code System.console() == null}), imprime 50 líneas en blanco
     * para simular el vaciado de pantalla.</p>
     */
    public static void limpiar() {
        if (System.console() != null) {
            try {
                ProcessBuilder pb = new ProcessBuilder("clear");
                String term = System.getenv("TERM");
                pb.environment().put("TERM",
                        (term != null && !term.isBlank()) ? term : "xterm-256color");
                pb.inheritIO().start().waitFor();
                return;
            } catch (Exception ignored) {
                // clear no disponible: cae a secuencia ANSI
            }
            System.out.print("\033[H\033[2J\033[3J");
            System.out.flush();
        } else {
            System.out.println("\n".repeat(50));
        }
    }

    /**
     * Pausa la ejecución y espera a que el usuario presione Enter para continuar.
     *
     * @param sc instancia de {@link Scanner} activa para leer la entrada
     */
    public static void pausar(Scanner sc) {
        System.out.print(GRIS + "\n  [ Presione Enter para continuar... ]" + RESET + " ");
        sc.nextLine();
    }

    /**
     * Imprime el título de una pantalla dentro de un recuadro de caracteres
     * de caja (╭─╮ / │ / ╰─╯) en color cian. El ancho se ajusta al texto.
     *
     * @param texto texto a mostrar como título
     */
    public static void titulo(String texto) {
        int w = texto.length() + 2;
        System.out.println(CIAN + NEGRITA);
        System.out.println("  ╭" + "─".repeat(w) + "╮");
        System.out.println("  │ " + texto + " │");
        System.out.println("  ╰" + "─".repeat(w) + "╯" + RESET);
    }

    /**
     * Imprime un subtítulo de sección con guiones decorativos a ambos lados.
     *
     * @param texto texto del subtítulo
     */
    public static void subtitulo(String texto) {
        System.out.println(CIAN + "\n  ─── " + texto + " ───" + RESET);
    }

    /**
     * Imprime un mensaje de éxito en verde.
     *
     * @param texto descripción del resultado exitoso
     */
    public static void exito(String texto) {
        System.out.println(VERDE  + "•" + texto + RESET);
    }

    /**
     * Imprime un mensaje de error en rojo, precedido del símbolo ✗.
     *
     * @param texto descripción del error
     */
    public static void error(String texto) {
        System.out.println(ROJO   + "\n  ✗  " + texto + RESET);
    }

    /**
     * Imprime una línea de información secundaria en gris.
     *
     * @param texto texto informativo
     */
    public static void info(String texto) {
        System.out.println(GRIS   + "  " + texto + RESET);
    }

    /**
     * Imprime un par etiqueta–valor con la etiqueta en amarillo y ancho fijo
     * de 28 caracteres para que los valores queden alineados verticalmente.
     *
     * @param etiqueta nombre del campo (p. ej. {@code "Precio promedio"})
     * @param valor    valor a mostrar (p. ej. {@code "$1,299.00"})
     */
    public static void dato(String etiqueta, String valor) {
        System.out.printf("  %s%-28s%s %s%n", AMARILLO, etiqueta + ":", RESET, valor);
    }

    /**
     * Imprime una opción de menú numerada con el número en amarillo.
     *
     * @param num   número de la opción
     * @param texto descripción de la acción
     */
    public static void opcion(int num, String texto) {
        System.out.printf("    %s%d.%s %s%n", AMARILLO, num, RESET, texto);
    }

    /**
     * Imprime la opción "Volver" asignada al número 0, en gris para
     * distinguirla visualmente de las opciones principales.
     */
    public static void opcionVolver() {
        System.out.printf("    %s0.%s Volver%n", GRIS, RESET);
    }

    /**
     * Imprime una línea separadora horizontal de 44 guiones en gris.
     */
    public static void separador() {
        System.out.println(GRIS + "  " + SEP + RESET);
    }

    /**
     * Imprime el prompt de selección en amarillo sin salto de línea,
     * dejando el cursor al final de la misma línea esperando la entrada.
     */
    public static void seleccionar() {
        System.out.print(AMARILLO + "\n  Seleccione: " + RESET);
    }
}
