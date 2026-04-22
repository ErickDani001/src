/**
 * Representa una laptop (computadora portátil) en el inventario de la tienda.
 *
 * <p>Añade a {@link Dispositivo} los atributos propios de una laptop:
 * RAM, procesador, tarjeta gráfica y tamaño de pantalla.</p>
 *
 * <p>La garantía depende de la tarjeta gráfica: las laptops con GPU
 * NVIDIA o AMD (edición gamer) reciben 3 años; las de gráficos
 * integrados, 2 años.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 * @see Dispositivo
 */
public class Laptop extends Dispositivo {

    /** Cantidad de memoria RAM en gigabytes (p. ej. 8, 16, 32). */
    private int    ramGB;

    /** Procesador instalado (p. ej. "Intel i7", "Apple M3"). */
    private String procesador;

    /**
     * Tarjeta gráfica instalada.
     * Los valores {@code "NVIDIA"} o {@code "AMD"} activan la clasificación gamer
     * y extienden la garantía a 3 años. Para laptops sin GPU dedicada se usa
     * el valor {@code "Integrada"}.
     */
    private String tarjetaGrafica;

    /** Tamaño de la pantalla en pulgadas (p. ej. 13.3, 15.6, 17.0). */
    private double pulgadas;

    /**
     * Construye una laptop con todos sus atributos.
     *
     * @param marca          marca comercial (p. ej. "Dell", "Apple")
     * @param modelo         nombre del modelo (p. ej. "XPS 15", "MacBook Pro")
     * @param precio         precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento año de lanzamiento; debe ser mayor que 1900
     * @param ramGB          memoria RAM en GB
     * @param procesador     descripción del procesador
     * @param tarjetaGrafica tarjeta gráfica; {@code "NVIDIA"} o {@code "AMD"} activan modo gamer
     * @param pulgadas       tamaño de pantalla en pulgadas
     */
    public Laptop(String marca, String modelo, double precio, int añoLanzamiento,
                  int ramGB, String procesador, String tarjetaGrafica, double pulgadas) {
        super(marca, modelo, precio, añoLanzamiento);
        this.ramGB          = ramGB;
        this.procesador     = procesador;
        this.tarjetaGrafica = tarjetaGrafica;
        this.pulgadas       = pulgadas;
    }

    /**
     * Construye una laptop básica sin especificar tarjeta gráfica ni tamaño de pantalla.
     * La tarjeta gráfica queda en {@code "Integrada"} y la pantalla en {@code 15.6"} por defecto.
     *
     * @param marca          marca comercial
     * @param modelo         nombre del modelo
     * @param precio         precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento año de lanzamiento; debe ser mayor que 1900
     * @param ramGB          memoria RAM en GB
     * @param procesador     descripción del procesador
     */
    public Laptop(String marca, String modelo, double precio, int añoLanzamiento,
                  int ramGB, String procesador) {
        this(marca, modelo, precio, añoLanzamiento, ramGB, procesador, "Integrada", 15.6);
    }

    /**
     * {@inheritDoc}
     * @return {@code "LAPTOP"}
     */
    @Override
    public String getTipo() { return "LAPTOP"; }

    /**
     * {@inheritDoc}
     * Muestra RAM, procesador, tarjeta gráfica y tamaño de pantalla.
     */
    @Override
    public void mostrarEspecificaciones() {
        System.out.printf("  %s  Especificaciones:%s %dGB RAM | %s | %s | %.1f\"%n",
                GRIS, RESET, ramGB, procesador, tarjetaGrafica, pulgadas);
    }

    /**
     * {@inheritDoc}
     * Las laptops con tarjeta NVIDIA o AMD reciben 3 años de garantía;
     * las que tienen gráficos integrados reciben 2 años.
     *
     * @return 3 si la tarjeta es {@code "NVIDIA"} o {@code "AMD"}; 2 en caso contrario
     */
    @Override
    public int calcularGarantia() {
        return (tarjetaGrafica.equalsIgnoreCase("NVIDIA") ||
                tarjetaGrafica.equalsIgnoreCase("AMD")) ? 3 : 2;
    }

    /**
     * Devuelve la descripción de garantía. Para laptops gamer (3 años) añade
     * la etiqueta {@code "(edición gamer)"}; para las demás usa el formato estándar.
     *
     * @return descripción de garantía, p. ej. {@code "3 años (edición gamer)"} o {@code "2 años"}
     */
    @Override
    public String getGarantiaDescripcion() {
        int g = calcularGarantia();
        return (g == 3) ? g + " años (edición gamer)" : g + " años";
    }

    /**
     * Simula iniciar un juego en la laptop.
     *
     * @param juego nombre del videojuego
     * @see #jugar(String, int)
     */
    public void jugar(String juego) {
        System.out.println("  Jugando a " + juego);
    }

    /**
     * Simula jugar durante un número determinado de horas.
     *
     * @param juego nombre del videojuego
     * @param horas duración de la sesión en horas
     * @see #jugar(String)
     */
    public void jugar(String juego, int horas) {
        System.out.println("  Jugando a " + juego + " por " + horas + " hora(s)");
    }

    /**
     * Extiende la representación de {@link Dispositivo#toString()} añadiendo
     * la RAM y el procesador.
     *
     * @return cadena con formato {@code "TIPO: Marca Modelo - $Precio | XGB RAM | Procesador"}
     */
    @Override
    public String toString() {
        return super.toString() + " | " + ramGB + "GB RAM | " + procesador;
    }

    /** @return memoria RAM en gigabytes */
    public int    getRamGB()                       { return ramGB; }

    /** @return descripción del procesador */
    public String getProcesador()                  { return procesador; }

    /** @return nombre de la tarjeta gráfica */
    public String getTarjetaGrafica()              { return tarjetaGrafica; }

    /** @return tamaño de pantalla en pulgadas */
    public double getPulgadas()                    { return pulgadas; }

    /** @param r nueva cantidad de RAM en GB */
    public void setRamGB(int r)                    { this.ramGB = r; }

    /** @param p nueva descripción del procesador */
    public void setProcesador(String p)            { this.procesador = p; }

    /** @param t nueva tarjeta gráfica */
    public void setTarjetaGrafica(String t)        { this.tarjetaGrafica = t; }

    /** @param p nuevo tamaño de pantalla en pulgadas */
    public void setPulgadas(double p)              { this.pulgadas = p; }
}
