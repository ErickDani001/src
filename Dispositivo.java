import java.util.Locale;
import java.util.Objects;

/**
 * Clase base abstracta para todos los dispositivos electrónicos de la tienda.
 *
 * <p>Define los atributos comunes (marca, modelo, precio, año de lanzamiento),
 * los métodos concretos compartidos y los métodos abstractos que cada subclase
 * debe implementar de forma particular.</p>
 *
 * <p>Implementa {@link Comparable} para que las colecciones puedan ordenar
 * dispositivos por precio de manera natural, sin necesidad de un comparador externo.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {

    /**
     * Contador global de instancias activas.
     * Se incrementa cada vez que se crea un dispositivo y se decrementa
     * cuando se llama a {@link #liberar()}.
     */
    private static int totalInstancias = 0;

    /** Marca comercial del dispositivo (p. ej. "Samsung", "Apple"). */
    private String marca;

    /** Nombre o referencia del modelo (p. ej. "Galaxy S23", "MacBook Pro"). */
    private String modelo;

    /** Precio de venta al público en dólares. Debe ser mayor que cero. */
    private double precio;

    /** Año de lanzamiento oficial del dispositivo. Debe ser mayor que 1900. */
    private int    añoLanzamiento;

    // Constantes ANSI con visibilidad de paquete para que las subclases las usen
    static final String CIAN     = "\033[1;96m";
    static final String AMARILLO = "\033[93m";
    static final String GRIS     = "\033[90m";
    static final String RESET    = "\033[0m";

    /**
     * Construye un dispositivo con sus atributos esenciales.
     * Las subclases deben invocar este constructor mediante {@code super(...)}.
     *
     * @param marca          marca comercial; no debe ser {@code null} ni vacía
     * @param modelo         nombre del modelo; no debe ser {@code null} ni vacío
     * @param precio         precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento año de lanzamiento; debe ser mayor que 1900
     */
    public Dispositivo(String marca, String modelo, double precio, int añoLanzamiento) {
        this.marca          = marca;
        this.modelo         = modelo;
        this.precio         = precio;
        this.añoLanzamiento = añoLanzamiento;
        totalInstancias++;
    }

    /**
     * Imprime en consola las especificaciones técnicas propias de cada tipo
     * de dispositivo (RAM, procesador, tamaño de pantalla, etc.).
     */
    public abstract void mostrarEspecificaciones();

    /**
     * Calcula y devuelve la cantidad de años de garantía del dispositivo
     * según sus características técnicas. Cada subclase define su propio criterio.
     *
     * @return número de años de garantía
     */
    public abstract int calcularGarantia();

    /**
     * Devuelve el tipo de dispositivo en mayúsculas
     * (p. ej. {@code "TELÉFONO"}, {@code "LAPTOP"}, {@code "TABLET"}).
     *
     * @return tipo del dispositivo
     */
    public abstract String getTipo();

    /**
     * Simula el encendido del dispositivo imprimiendo un mensaje en consola.
     */
    public void encender() {
        System.out.println("  Dispositivo encendido: " + modelo);
    }

    /**
     * Simula el apagado del dispositivo imprimiendo un mensaje en consola.
     */
    public void apagar() {
        System.out.println("  Dispositivo apagado: " + modelo);
    }

    /**
     * Muestra en consola la información completa del dispositivo, incluyendo la garantía.
     *
     * @see #mostrarInfo(boolean)
     */
    public void mostrarInfo() {
        mostrarInfo(true);
    }

    /**
     * Muestra en consola la información del dispositivo, con control sobre si
     * se imprime la línea de garantía.
     *
     * @param conGarantia {@code true} para mostrar la línea de garantía;
     *                    {@code false} para omitirla
     */
    public void mostrarInfo(boolean conGarantia) {
        System.out.printf("  %s%-10s%s %s %s %s(%s)%s%n",
                CIAN, getTipo() + ":", RESET,
                marca, modelo, AMARILLO, formatPrecio(), RESET);
        System.out.printf("  %s  Año:             %s%d%n", GRIS, RESET, añoLanzamiento);
        mostrarEspecificaciones();
        if (conGarantia)
            System.out.printf("  %s  Garantía:        %s%s%n", GRIS, RESET, getGarantiaDescripcion());
    }

    /**
     * Devuelve una representación textual del dispositivo con tipo, marca,
     * modelo y precio. Las subclases pueden extenderla con sus atributos propios.
     *
     * @return cadena con formato {@code "TIPO: Marca Modelo - $Precio"}
     */
    @Override
    public String toString() {
        return getTipo() + ": " + marca + " " + modelo + " - " + formatPrecio();
    }

    /**
     * Determina si dos dispositivos son iguales comparando marca y modelo
     * de forma insensible a mayúsculas.
     *
     * @param obj el objeto con el que comparar
     * @return {@code true} si ambos tienen la misma marca y modelo
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Dispositivo)) return false;
        Dispositivo otro = (Dispositivo) obj;
        return this.marca.equalsIgnoreCase(otro.marca)
            && this.modelo.equalsIgnoreCase(otro.modelo);
    }

    /**
     * Devuelve un código hash coherente con {@link #equals(Object)}.
     * Se basa en marca y modelo en minúsculas para que objetos iguales
     * produzcan siempre el mismo hash.
     *
     * @return código hash del dispositivo
     */
    @Override
    public int hashCode() {
        return Objects.hash(marca.toLowerCase(), modelo.toLowerCase());
    }

    /**
     * Compara este dispositivo con otro por precio ascendente.
     *
     * @param otro el dispositivo con el que comparar
     * @return valor negativo si este es más barato, cero si tienen el mismo precio,
     *         positivo si este es más caro
     */
    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.precio, otro.precio);
    }

    /**
     * Destructor invocado automáticamente por el Garbage Collector de Java
     * cuando el objeto ya no tiene referencias activas.
     *
     * @throws Throwable si ocurre algún error durante la finalización
     * @deprecated El GC no garantiza cuándo ni si lo ejecutará; usar {@link #liberar()}
     */
    @Override
    @SuppressWarnings("deprecation")
    protected void finalize() throws Throwable {
        try {
            totalInstancias--;
        } finally {
            super.finalize();
        }
    }

    /**
     * Libera el dispositivo de forma explícita y controlada.
     * Imprime un mensaje de diagnóstico y decrementa el contador global.
     * Es la alternativa recomendada a {@link #finalize()}.
     */
    public void liberar() {
        System.out.println(GRIS + "  [Destructor] '" + modelo + "' liberado de memoria." + RESET);
        totalInstancias--;
    }

    /**
     * Devuelve una descripción legible de la garantía.
     * Las subclases pueden sobreescribir este método para añadir información extra.
     *
     * @return descripción de la garantía, p. ej. {@code "2 años"}
     */
    public String getGarantiaDescripcion() {
        int g = calcularGarantia();
        return g + " año" + (g != 1 ? "s" : "");
    }

    /**
     * Formatea el precio con símbolo de dólar y separador de miles.
     * Usa {@code Locale.US} para garantizar el punto como separador decimal.
     *
     * @return precio formateado, p. ej. {@code "$1,299"}
     */
    public String formatPrecio() {
        return String.format(Locale.US, "$%,.0f", precio);
    }

    /**
     * @return marca comercial del dispositivo
     */
    public String getMarca()          { return marca; }

    /**
     * @return nombre del modelo
     */
    public String getModelo()         { return modelo; }

    /**
     * @return precio en dólares
     */
    public double getPrecio()         { return precio; }

    /**
     * @return año de lanzamiento oficial
     */
    public int    getAñoLanzamiento() { return añoLanzamiento; }

    /**
     * Devuelve la cantidad total de instancias de {@code Dispositivo} creadas y
     * aún no liberadas. Pertenece a la clase, no a ningún objeto en particular.
     *
     * @return número de instancias activas
     */
    public static int getTotalInstancias() { return totalInstancias; }

    /**
     * Establece la marca si el valor no es nulo ni vacío.
     * @param m nueva marca
     */
    public void setMarca(String m)    { if (m != null && !m.isBlank()) this.marca  = m.trim(); }

    /**
     * Establece el modelo si el valor no es nulo ni vacío.
     * @param m nuevo modelo
     */
    public void setModelo(String m)   { if (m != null && !m.isBlank()) this.modelo = m.trim(); }

    /**
     * Establece el precio solo si es mayor que cero.
     * @param p nuevo precio en dólares
     */
    public void setPrecio(double p)   { if (p > 0) this.precio = p; }

    /**
     * Establece el año de lanzamiento solo si es mayor que 1900.
     * @param a nuevo año de lanzamiento
     */
    public void setAño(int a)         { if (a > 1900) this.añoLanzamiento = a; }
}
