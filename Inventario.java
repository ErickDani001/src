import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Gestiona la colección de dispositivos electrónicos de la tienda.
 *
 * <p>Mantiene una lista interna de objetos {@link Dispositivo} y ofrece
 * operaciones de agregado, búsqueda, ordenamiento y estadísticas.</p>
 *
 * <p>Al agregar un dispositivo, usa {@code List.contains()} para detectar
 * duplicados comparando por marca y modelo. Al ordenar, usa el orden natural
 * definido por {@code Comparable} en {@link Dispositivo}, que compara por precio.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 * @see Dispositivo
 */
public class Inventario {

    /**
     * Lista interna de dispositivos registrados.
     * Se declara {@code final} porque la referencia nunca cambia,
     * aunque el contenido de la lista sí puede crecer.
     */
    private final List<Dispositivo> dispositivos;

    /**
     * Crea un inventario vacío, listo para recibir dispositivos.
     */
    public Inventario() {
        this.dispositivos = new ArrayList<>();
    }

    /**
     * Agrega un dispositivo al inventario solo si no existe uno con la misma
     * marca y modelo.
     *
     * @param d dispositivo a agregar; no debe ser {@code null}
     * @return {@code true} si fue agregado; {@code false} si ya existía
     */
    public boolean agregar(Dispositivo d) {
        if (dispositivos.contains(d)) return false;
        dispositivos.add(d);
        return true;
    }

    /**
     * Devuelve la lista completa de dispositivos registrados en orden de inserción.
     *
     * @return lista de todos los dispositivos; nunca {@code null}
     */
    public List<Dispositivo> getTodos()    { return dispositivos; }

    /**
     * Indica si el inventario está vacío.
     * @return {@code true} si no hay ningún dispositivo registrado
     */
    public boolean isEmpty()               { return dispositivos.isEmpty(); }

    /**
     * Devuelve la cantidad total de dispositivos registrados.
     * @return número de dispositivos en el inventario
     */
    public int     getCantidad()           { return dispositivos.size(); }

    /**
     * Calcula la suma de los precios de todos los dispositivos.
     *
     * @return suma total en dólares; {@code 0.0} si el inventario está vacío
     */
    public double getTotal() {
        double total = 0;
        for (Dispositivo d : dispositivos) total += d.getPrecio();
        return total;
    }

    /**
     * Calcula el precio promedio de los dispositivos registrados.
     *
     * @return promedio en dólares; {@code 0.0} si el inventario está vacío
     */
    public double getPromedio() {
        return dispositivos.isEmpty() ? 0 : getTotal() / getCantidad();
    }

    /**
     * Devuelve todos los dispositivos de una marca específica.
     * La comparación es insensible a mayúsculas.
     *
     * @param marca nombre de la marca a buscar
     * @return lista de coincidencias; vacía si no hay resultados
     */
    public List<Dispositivo> buscarPorMarca(String marca) {
        List<Dispositivo> res = new ArrayList<>();
        for (Dispositivo d : dispositivos)
            if (d.getMarca().equalsIgnoreCase(marca)) res.add(d);
        return res;
    }

    /**
     * Devuelve todos los dispositivos cuyo precio está dentro del rango indicado.
     * Ambos extremos son inclusivos.
     *
     * @param min precio mínimo en dólares (inclusive)
     * @param max precio máximo en dólares (inclusive)
     * @return lista de coincidencias; vacía si no hay resultados
     */
    public List<Dispositivo> buscarPorRango(double min, double max) {
        List<Dispositivo> res = new ArrayList<>();
        for (Dispositivo d : dispositivos)
            if (d.getPrecio() >= min && d.getPrecio() <= max) res.add(d);
        return res;
    }

    /**
     * Devuelve una nueva lista con todos los dispositivos ordenados por precio
     * ascendente. Opera sobre una copia para no alterar el orden de inserción original.
     *
     * @return nueva lista ordenada por precio; nunca {@code null}
     */
    public List<Dispositivo> ordenarPorPrecio() {
        List<Dispositivo> copia = new ArrayList<>(dispositivos);
        copia.sort(null);
        return copia;
    }

    /**
     * Devuelve el dispositivo con el precio más alto del inventario.
     *
     * @return el dispositivo más caro; {@code null} si el inventario está vacío
     */
    public Dispositivo getMasCaro() {
        if (dispositivos.isEmpty()) return null;
        return ordenarPorPrecio().get(dispositivos.size() - 1);
    }

    /**
     * Devuelve el dispositivo con el precio más bajo del inventario.
     *
     * @return el dispositivo más barato; {@code null} si el inventario está vacío
     */
    public Dispositivo getMasBarato() {
        if (dispositivos.isEmpty()) return null;
        return ordenarPorPrecio().get(0);
    }

    /**
     * Devuelve un resumen del inventario con cantidad, valor total y precio promedio.
     *
     * @return cadena con formato {@code "N dispositivo(s)  |  Total: $X  |  Promedio: $X.XX"};
     *         o {@code "Inventario vacío"} si no hay dispositivos
     */
    @Override
    public String toString() {
        if (dispositivos.isEmpty()) return "Inventario vacío";
        return String.format(Locale.US,
                "%d dispositivo(s)  |  Total: $%,.0f  |  Promedio: $%,.2f",
                getCantidad(), getTotal(), getPromedio());
    }
}
