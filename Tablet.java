/**
 * Representa una tableta electrónica en el inventario de la tienda.
 *
 * <p>Añade a {@link Dispositivo} los atributos propios de una tablet:
 * tamaño de pantalla, lápiz digital, teclado físico y clasificación
 * de uso profesional.</p>
 *
 * <p>La garantía depende del uso: las tablets profesionales reciben
 * 2 años; las de consumo, 1 año.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 * @see Dispositivo
 */
public class Tablet extends Dispositivo {

    /** Tamaño de la pantalla en pulgadas (p. ej. 10.9, 12.9). */
    private double  tamañoPantalla;

    /** Indica si la tablet viene con lápiz digital incluido. */
    private boolean tieneLapiz;

    /** Indica si la tablet es compatible con un teclado físico. */
    private boolean tieneTeclado;

    /**
     * Indica si la tablet está orientada a uso profesional.
     * Las tablets profesionales reciben un año adicional de garantía.
     */
    private boolean usoProfesional;

    /**
     * Construye una tablet con todos sus atributos.
     *
     * @param marca           marca comercial (p. ej. "Apple")
     * @param modelo          nombre del modelo (p. ej. "iPad Pro")
     * @param precio          precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento  año de lanzamiento; debe ser mayor que 1900
     * @param tamañoPantalla  tamaño de la pantalla en pulgadas
     * @param tieneLapiz      {@code true} si incluye lápiz digital
     * @param tieneTeclado    {@code true} si es compatible con teclado físico
     * @param usoProfesional  {@code true} si está orientada a uso profesional
     */
    public Tablet(String marca, String modelo, double precio, int añoLanzamiento,
                  double tamañoPantalla, boolean tieneLapiz, boolean tieneTeclado,
                  boolean usoProfesional) {
        super(marca, modelo, precio, añoLanzamiento);
        this.tamañoPantalla = tamañoPantalla;
        this.tieneLapiz     = tieneLapiz;
        this.tieneTeclado   = tieneTeclado;
        this.usoProfesional = usoProfesional;
    }

    /**
     * Construye una tablet básica especificando solo el tamaño de pantalla.
     * Lápiz, teclado y uso profesional quedan en {@code false} por defecto.
     *
     * @param marca          marca comercial
     * @param modelo         nombre del modelo
     * @param precio         precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento año de lanzamiento; debe ser mayor que 1900
     * @param tamañoPantalla tamaño de la pantalla en pulgadas
     */
    public Tablet(String marca, String modelo, double precio, int añoLanzamiento,
                  double tamañoPantalla) {
        this(marca, modelo, precio, añoLanzamiento, tamañoPantalla, false, false, false);
    }

    /**
     * {@inheritDoc}
     * @return {@code "TABLET"}
     */
    @Override
    public String getTipo() { return "TABLET"; }

    /**
     * {@inheritDoc}
     * Muestra tamaño de pantalla, si tiene lápiz y si tiene teclado.
     */
    @Override
    public void mostrarEspecificaciones() {
        System.out.printf("  %s  Especificaciones:%s %.1f\" | Lápiz: %s | Teclado: %s%n",
                GRIS, RESET,
                tamañoPantalla,
                tieneLapiz   ? "Sí" : "No",
                tieneTeclado ? "Sí" : "No");
    }

    /**
     * {@inheritDoc}
     * Las tablets de uso profesional tienen 2 años de garantía;
     * las de uso doméstico, 1 año.
     *
     * @return 2 si {@code usoProfesional} es {@code true}; 1 en caso contrario
     */
    @Override
    public int calcularGarantia() {
        return usoProfesional ? 2 : 1;
    }

    /**
     * Simula la acción de dibujar con el lápiz digital.
     * Si la tablet no tiene lápiz, muestra un mensaje de advertencia.
     *
     * @see #dibujar(String)
     */
    public void dibujar() {
        if (tieneLapiz) System.out.println("  Dibujando con lápiz digital");
        else            System.out.println("  Esta tablet no tiene lápiz digital");
    }

    /**
     * Simula dibujar con un color específico usando el lápiz digital.
     * Si la tablet no tiene lápiz, muestra un mensaje de advertencia.
     *
     * @param color nombre del color a utilizar (p. ej. "rojo", "azul")
     * @see #dibujar()
     */
    public void dibujar(String color) {
        if (tieneLapiz) System.out.println("  Dibujando en color " + color + " con lápiz digital");
        else            System.out.println("  Esta tablet no tiene lápiz digital");
    }

    /**
     * Extiende la representación de {@link Dispositivo#toString()} añadiendo
     * el tamaño de pantalla en pulgadas.
     *
     * @return cadena con formato {@code "TIPO: Marca Modelo - $Precio | X.X\""}
     */
    @Override
    public String toString() {
        return super.toString() + " | " + tamañoPantalla + "\"";
    }

    /** @return tamaño de la pantalla en pulgadas */
    public double  getTamañoPantalla()             { return tamañoPantalla; }

    /** @return {@code true} si la tablet incluye lápiz digital */
    public boolean isTieneLapiz()                  { return tieneLapiz; }

    /** @return {@code true} si la tablet es compatible con teclado físico */
    public boolean isTieneTeclado()                { return tieneTeclado; }

    /** @return {@code true} si la tablet está orientada a uso profesional */
    public boolean isUsoProfesional()              { return usoProfesional; }

    /** @param t nuevo tamaño de pantalla en pulgadas */
    public void setTamañoPantalla(double t)        { this.tamañoPantalla = t; }

    /** @param l {@code true} para indicar que incluye lápiz digital */
    public void setTieneLapiz(boolean l)           { this.tieneLapiz = l; }

    /** @param t {@code true} para indicar compatibilidad con teclado físico */
    public void setTieneTeclado(boolean t)         { this.tieneTeclado = t; }

    /** @param p {@code true} para clasificar la tablet como de uso profesional */
    public void setUsoProfesional(boolean p)       { this.usoProfesional = p; }
}
