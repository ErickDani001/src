import java.util.List;
import java.util.Locale;
import java.util.Scanner;

/**
 * Punto de entrada y controlador principal de la aplicación Tienda de Electrónicos.
 *
 * <p>Contiene el método {@link #main(String[])} y todos los métodos que controlan
 * el flujo de navegación: menú principal, submenús, formularios de alta, listados,
 * búsquedas, estadísticas y la pantalla de demostración de conceptos.</p>
 *
 * <p>Todos los miembros son {@code static} porque Java requiere que {@code main}
 * lo sea, y el inventario y el lector de entrada se comparten entre todos
 * los métodos sin necesidad de pasarlos como parámetros.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 * @see Inventario
 * @see Dispositivo
 * @see Consola
 */
public class TiendaElectronica {

    /**
     * Inventario compartido por toda la aplicación durante su ejecución.
     */
    private static final Inventario inventario = new Inventario();

    /**
     * Lector de entrada estándar. Se cierra explícitamente al terminar en {@link #main}.
     */
    private static final Scanner    sc         = new Scanner(System.in);

    /**
     * Punto de entrada de la aplicación.
     *
     * <p>Ejecuta el bucle principal que muestra el menú, lee la opción elegida
     * y delega en el método correspondiente. El bucle termina cuando el usuario
     * elige la opción 6 (Salir).</p>
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            Consola.limpiar();
            mostrarMenuPrincipal();
            switch (leerInt()) {
                case 1: menuAgregar();         break;
                case 2: menuInventario();      break;
                case 3: menuBuscar();          break;
                case 4: mostrarEstadisticas(); break;
                case 5: menuDemoOOP();         break;
                case 6: salir = true;          break;
                default:
                    Consola.error("Opción no válida.");
                    Consola.pausar(sc);
            }
        }
        Consola.limpiar();
        System.out.println(Consola.VERDE + "\n  ¡Hasta luego!\n" + Consola.RESET);
        sc.close();
    }

    /**
     * Imprime el menú principal con las 6 opciones disponibles y el estado
     * actual del inventario en la barra de información superior.
     */
    private static void mostrarMenuPrincipal() {
        Consola.titulo("TIENDA DE ELECTRÓNICOS");
        Consola.info("Inventario: " + inventario);
        Consola.separador();
        Consola.opcion(1, "Agregar dispositivo");
        Consola.opcion(2, "Ver inventario");
        Consola.opcion(3, "Buscar dispositivos");
        Consola.opcion(4, "Estadísticas");
        Consola.opcion(5, "Demo conceptos OOP");
        Consola.opcion(6, "Salir");
        Consola.separador();
        Consola.seleccionar();
    }

    /**
     * Submenú para elegir el tipo de dispositivo a registrar.
     * Repite la pantalla hasta que el usuario elige la opción 0 (Volver).
     */
    private static void menuAgregar() {
        boolean volver = false;
        while (!volver) {
            Consola.limpiar();
            Consola.titulo("AGREGAR DISPOSITIVO");
            Consola.opcion(1, "Teléfono");
            Consola.opcion(2, "Tablet");
            Consola.opcion(3, "Laptop");
            Consola.opcionVolver();
            Consola.separador();
            Consola.seleccionar();
            switch (leerInt()) {
                case 1: agregarTelefono(); break;
                case 2: agregarTablet();   break;
                case 3: agregarLaptop();   break;
                case 0: volver = true;     break;
                default: Consola.error("Opción no válida."); Consola.pausar(sc);
            }
        }
    }

    /**
     * Submenú para explorar el inventario: lista completa, filtro por marca
     * u ordenado por precio.
     */
    private static void menuInventario() {
        boolean volver = false;
        while (!volver) {
            Consola.limpiar();
            Consola.titulo("VER INVENTARIO");
            Consola.info(inventario.toString());
            Consola.separador();
            Consola.opcion(1, "Listar todos");
            Consola.opcion(2, "Filtrar por marca");
            Consola.opcion(3, "Ordenado por precio ↑");
            Consola.opcionVolver();
            Consola.separador();
            Consola.seleccionar();
            switch (leerInt()) {
                case 1: listarTodos();    break;
                case 2: listarPorMarca(); break;
                case 3: listarOrdenado(); break;
                case 0: volver = true;    break;
                default: Consola.error("Opción no válida."); Consola.pausar(sc);
            }
        }
    }

    /**
     * Submenú de búsqueda: por rango de precio o por marca.
     */
    private static void menuBuscar() {
        boolean volver = false;
        while (!volver) {
            Consola.limpiar();
            Consola.titulo("BUSCAR DISPOSITIVOS");
            Consola.opcion(1, "Por rango de precio");
            Consola.opcion(2, "Por marca");
            Consola.opcionVolver();
            Consola.separador();
            Consola.seleccionar();
            switch (leerInt()) {
                case 1: buscarPorRango(); break;
                case 2: listarPorMarca(); break;
                case 0: volver = true;    break;
                default: Consola.error("Opción no válida."); Consola.pausar(sc);
            }
        }
    }

    /**
     * Muestra el formulario para registrar un nuevo teléfono.
     * Lee todos los campos requeridos, crea la instancia y la agrega al inventario.
     * Si ya existe un teléfono con la misma marca y modelo, muestra un error.
     */
    private static void agregarTelefono() {
        Consola.limpiar();
        Consola.subtitulo("AGREGAR TELÉFONO");
        String  marca  = leerTexto("Marca");
        String  modelo = leerTexto("Modelo");
        double  precio = leerPrecio("Precio");
        int     año    = leerInt("Año");
        String  so     = leerTexto("Sistema operativo");
        int     alm    = leerInt("Almacenamiento (GB)");
        int     cam    = leerInt("Cámara (MP)");
        boolean g5     = leerBoolean("¿Tiene 5G?");

        Telefono t = new Telefono(marca, modelo, precio, año, so, alm, cam, g5);
        if (inventario.agregar(t))
            Consola.exito("Teléfono agregado  (" + Dispositivo.getTotalInstancias() + " dispositivos en total)");
        else
            Consola.error("Ya existe un dispositivo con esa marca y modelo.");
        Consola.pausar(sc);
    }

    /**
     * Muestra el formulario para registrar una nueva tablet.
     * Lee todos los campos requeridos, crea la instancia y la agrega al inventario.
     * Si ya existe una tablet con la misma marca y modelo, muestra un error.
     */
    private static void agregarTablet() {
        Consola.limpiar();
        Consola.subtitulo("AGREGAR TABLET");
        String  marca   = leerTexto("Marca");
        String  modelo  = leerTexto("Modelo");
        double  precio  = leerPrecio("Precio");
        int     año     = leerInt("Año");
        double  pant    = leerDouble("Tamaño de pantalla (pulgadas)");
        boolean lapiz   = leerBoolean("¿Tiene lápiz digital?");
        boolean teclado = leerBoolean("¿Tiene teclado?");
        boolean prof    = leerBoolean("¿Uso profesional?");

        Tablet t = new Tablet(marca, modelo, precio, año, pant, lapiz, teclado, prof);
        if (inventario.agregar(t))
            Consola.exito("Tablet agregada  (" + Dispositivo.getTotalInstancias() + " dispositivos en total)");
        else
            Consola.error("Ya existe un dispositivo con esa marca y modelo.");
        Consola.pausar(sc);
    }

    /**
     * Muestra el formulario para registrar una nueva laptop.
     * Lee todos los campos requeridos, crea la instancia y la agrega al inventario.
     * Si ya existe una laptop con la misma marca y modelo, muestra un error.
     */
    private static void agregarLaptop() {
        Consola.limpiar();
        Consola.subtitulo("AGREGAR LAPTOP");
        String marca   = leerTexto("Marca");
        String modelo  = leerTexto("Modelo");
        double precio  = leerPrecio("Precio");
        int    año     = leerInt("Año");
        int    ram     = leerInt("RAM (GB)");
        String proc    = leerTexto("Procesador");
        String tarjeta = leerTexto("Tarjeta gráfica");
        double pulg    = leerDouble("Pulgadas");

        Laptop l = new Laptop(marca, modelo, precio, año, ram, proc, tarjeta, pulg);
        if (inventario.agregar(l))
            Consola.exito("Laptop agregada  (" + Dispositivo.getTotalInstancias() + " dispositivos en total)");
        else
            Consola.error("Ya existe un dispositivo con esa marca y modelo.");
        Consola.pausar(sc);
    }

    /**
     * Lista todos los dispositivos del inventario en orden de inserción.
     * Cada dispositivo muestra su información completa incluyendo garantía.
     */
    private static void listarTodos() {
        Consola.limpiar();
        Consola.titulo("LISTA DE DISPOSITIVOS");
        if (inventario.isEmpty()) {
            Consola.error("No hay dispositivos registrados.");
        } else {
            List<Dispositivo> lista = inventario.getTodos();
            for (int i = 0; i < lista.size(); i++) {
                lista.get(i).mostrarInfo();
                if (i < lista.size() - 1) Consola.separador();
            }
        }
        Consola.pausar(sc);
    }

    /**
     * Pide una marca al usuario y lista los dispositivos que coinciden.
     * La comparación es insensible a mayúsculas.
     */
    private static void listarPorMarca() {
        Consola.limpiar();
        Consola.subtitulo("FILTRAR POR MARCA");
        String marca = leerTexto("Marca");
        List<Dispositivo> res = inventario.buscarPorMarca(marca);
        if (res.isEmpty()) {
            Consola.error("No se encontraron dispositivos de la marca \"" + marca + "\".");
        } else {
            for (int i = 0; i < res.size(); i++) {
                res.get(i).mostrarInfo();
                if (i < res.size() - 1) Consola.separador();
            }
        }
        Consola.pausar(sc);
    }

    /**
     * Lista todos los dispositivos ordenados por precio ascendente.
     * Omite la línea de garantía para mostrar el listado de forma más compacta.
     */
    private static void listarOrdenado() {
        Consola.limpiar();
        Consola.titulo("DISPOSITIVOS POR PRECIO ↑");
        Consola.info("Orden natural usando compareTo() — Comparable<Dispositivo>");
        Consola.separador();
        if (inventario.isEmpty()) {
            Consola.error("No hay dispositivos registrados.");
        } else {
            List<Dispositivo> lista = inventario.ordenarPorPrecio();
            for (int i = 0; i < lista.size(); i++) {
                lista.get(i).mostrarInfo(false);
                if (i < lista.size() - 1) Consola.separador();
            }
        }
        Consola.pausar(sc);
    }

    /**
     * Pide al usuario un rango de precios y muestra los dispositivos que
     * se encuentran dentro de ese intervalo. Valida que el mínimo no sea
     * mayor que el máximo antes de realizar la búsqueda.
     */
    private static void buscarPorRango() {
        Consola.limpiar();
        Consola.subtitulo("BUSCAR POR RANGO DE PRECIO");
        double min = leerPrecio("Mínimo");
        double max = leerPrecio("Máximo");
        if (min > max) {
            Consola.error("El mínimo no puede ser mayor que el máximo.");
            Consola.pausar(sc);
            return;
        }
        List<Dispositivo> res = inventario.buscarPorRango(min, max);
        System.out.println();
        if (res.isEmpty()) {
            Consola.error("Ningún dispositivo en ese rango de precio.");
        } else {
            Consola.info("Resultados (" + res.size() + " encontrado(s)):");
            System.out.println();
            for (Dispositivo d : res)
                System.out.printf("  " + Consola.VERDE + "✓ " + Consola.RESET +
                        "%s %s — %s%n", d.getMarca(), d.getModelo(), d.formatPrecio());
        }
        Consola.pausar(sc);
    }

    /**
     * Muestra las estadísticas del inventario: valor total, cantidad de
     * dispositivos, precio promedio, el más barato y el más caro.
     */
    private static void mostrarEstadisticas() {
        Consola.limpiar();
        Consola.titulo("ESTADÍSTICAS DEL INVENTARIO");
        if (inventario.isEmpty()) {
            Consola.error("No hay dispositivos registrados.");
        } else {
            Consola.dato("Total en productos",
                    String.format(Locale.US, "$%,.0f", inventario.getTotal()));
            Consola.dato("Cantidad de dispositivos",
                    String.valueOf(inventario.getCantidad()));
            Consola.dato("Precio promedio",
                    String.format(Locale.US, "$%,.2f", inventario.getPromedio()));
            Consola.separador();
            Consola.dato("Más barato", inventario.getMasBarato().toString());
            Consola.dato("Más caro",   inventario.getMasCaro().toString());
        }
        Consola.pausar(sc);
    }

    /**
     * Pantalla que demuestra en tiempo real los conceptos de programación orientada
     * a objetos con ejemplos vivos: instanciación, referencias, métodos, constructores,
     * destructores, sobrecarga y comparación de objetos.
     */
    private static void menuDemoOOP() {
        Consola.limpiar();
        Consola.titulo("DEMOSTRACIÓN DE CONCEPTOS OOP");

        Consola.subtitulo("Instanciación de clases");
        Telefono demo = new Telefono("Demo", "X1", 999, 2024, "Android", 128, 48, true);
        Laptop   lap  = new Laptop("Demo", "L1", 799, 2024, 16, "Intel i5");
        Consola.info("Telefono creado: " + demo.getModelo());
        Consola.info("Laptop  creada:  " + lap.getModelo()  + " (constructor sobrecargado → GPU: " + lap.getTarjetaGrafica() + ")");
        Consola.info("Total instancias: " + Dispositivo.getTotalInstancias());

        Consola.subtitulo("Referencia al objeto actual (this)");
        Consola.info("demo.equals(demo)  → " + demo.equals(demo)  + "  (this == obj → true)");
        Telefono otroIgual = new Telefono("Demo","X1",0.01,2000,"iOS",32);
        Consola.info("demo.equals(otroIgual) → " + demo.equals(otroIgual) + "  (misma marca+modelo)");

        Consola.subtitulo("Métodos — mensajes y parámetros");
        demo.encender();
        demo.tomarFoto();
        lap.jugar("Minecraft", 2);

        Consola.subtitulo("Constructores y destructores");
        Consola.info("Instancias antes de liberar: " + Dispositivo.getTotalInstancias());
        lap.liberar();
        Consola.info("Instancias después de liberar: " + Dispositivo.getTotalInstancias());

        Consola.subtitulo("Sobrecarga de métodos");
        Consola.info("mostrarInfo()       → con garantía:");
        demo.mostrarInfo();
        Consola.info("mostrarInfo(false)  → sin garantía:");
        demo.mostrarInfo(false);
        Consola.info("tomarFoto()         → " + ""); demo.tomarFoto();
        Consola.info("tomarFoto(5)        → " + ""); demo.tomarFoto(5);

        Consola.subtitulo("Sobrecarga de operadores");
        Tablet tab = new Tablet("Demo","T1",500,2024,10.9);
        Consola.info("toString()  (op. +) → \"" + demo + "\"");
        Consola.info("compareTo() (op. <) → demo.compareTo(tab) = " + demo.compareTo(tab)
                + "  (999 vs 500 → positivo)");
        Consola.info("equals()    (op. ==)→ demo.equals(tab) = " + demo.equals(tab)
                + "  (distinta marca/modelo)");
        Consola.info("hashCode()          → " + demo.hashCode());

        Consola.pausar(sc);
    }

    /**
     * Lee un número entero sin mostrar etiqueta. Usado para leer opciones de menú,
     * donde el prompt ya fue impreso por {@link Consola#seleccionar()}.
     * Reintenta automáticamente si el valor ingresado no es numérico.
     *
     * @return el entero ingresado por el usuario
     * @see #leerInt(String)
     */
    private static int leerInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) {
                System.out.print(Consola.ROJO + "  Opción inválida, reintente: " + Consola.RESET);
            }
        }
    }

    /**
     * Lee un número entero mostrando una etiqueta antes del cursor.
     * Usado en formularios donde cada campo necesita su nombre visible.
     * Reintenta si el valor ingresado no es numérico.
     *
     * @param etiqueta nombre del campo a mostrar (p. ej. "Año")
     * @return el entero ingresado por el usuario
     * @see #leerInt()
     */
    private static int leerInt(String etiqueta) {
        while (true) {
            System.out.print(Consola.AMARILLO + "  " + etiqueta + ": " + Consola.RESET);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { Consola.error("Ingrese un número entero válido."); }
        }
    }

    /**
     * Lee un número decimal positivo con una etiqueta.
     * Acepta tanto punto como coma como separador decimal.
     * Reintenta si el valor no es numérico o no es positivo.
     *
     * @param etiqueta nombre del campo a mostrar (p. ej. "Tamaño de pantalla (pulgadas)")
     * @return el número decimal positivo ingresado
     */
    private static double leerDouble(String etiqueta) {
        while (true) {
            System.out.print(Consola.AMARILLO + "  " + etiqueta + ": " + Consola.RESET);
            try {
                String e = sc.nextLine().trim();
                if (e.contains(",") && !e.contains(".")) e = e.replace(",", ".");
                double v = Double.parseDouble(e);
                if (v > 0) return v;
                Consola.error("El valor debe ser positivo.");
            } catch (NumberFormatException e) { Consola.error("Ingrese un número válido."); }
        }
    }

    /**
     * Lee un precio positivo aceptando el símbolo {@code $} y comas como
     * separadores de miles (p. ej. {@code $1,299} o {@code 1299}).
     * Reintenta si el valor no es numérico o no es positivo.
     *
     * @param etiqueta nombre del campo a mostrar (p. ej. "Precio")
     * @return el precio positivo ingresado en dólares
     */
    private static double leerPrecio(String etiqueta) {
        while (true) {
            System.out.print(Consola.AMARILLO + "  " + etiqueta + " ($): " + Consola.RESET);
            try {
                double v = Double.parseDouble(
                        sc.nextLine().trim().replace("$","").replace(",",""));
                if (v > 0) return v;
                Consola.error("El precio debe ser positivo.");
            } catch (NumberFormatException e) { Consola.error("Ingrese un precio válido."); }
        }
    }

    /**
     * Lee una cadena de texto no vacía con una etiqueta.
     * Rechaza entradas vacías o que contengan solo espacios.
     *
     * @param etiqueta nombre del campo a mostrar (p. ej. "Marca")
     * @return la cadena ingresada sin espacios extremos
     */
    private static String leerTexto(String etiqueta) {
        while (true) {
            System.out.print(Consola.AMARILLO + "  " + etiqueta + ": " + Consola.RESET);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            Consola.error("El campo no puede estar vacío.");
        }
    }

    /**
     * Lee una respuesta sí/no con una etiqueta.
     * Acepta {@code s}, {@code si}, {@code sí} para verdadero y
     * {@code n}, {@code no} para falso. La comparación es insensible a mayúsculas.
     *
     * @param etiqueta pregunta a mostrar (p. ej. "¿Tiene 5G?")
     * @return {@code true} si el usuario responde sí; {@code false} si responde no
     */
    private static boolean leerBoolean(String etiqueta) {
        while (true) {
            System.out.print(Consola.AMARILLO + "  " + etiqueta + " (s/n): " + Consola.RESET);
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("s") || s.equals("si") || s.equals("sí")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            Consola.error("Ingrese 's' o 'n'.");
        }
    }
}
