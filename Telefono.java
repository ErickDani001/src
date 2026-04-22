/**
 * Representa un teléfono inteligente en el inventario de la tienda.
 *
 * <p>Añade a {@link Dispositivo} los atributos propios de un teléfono:
 * sistema operativo, almacenamiento, megapíxeles de la cámara y soporte 5G.</p>
 *
 * <p>La garantía se calcula según la resolución de la cámara: los teléfonos
 * con 48 MP o más (gama alta) reciben dos años; los demás, uno.</p>
 *
 * @author Tienda Electrónica
 * @version 1.0
 * @see Dispositivo
 */
public class Telefono extends Dispositivo {

    /** Sistema operativo instalado (p. ej. "Android", "iOS"). */
    private String  sistemaOperativo;

    /** Capacidad de almacenamiento interno en gigabytes. */
    private int     almacenamientoGB;

    /** Resolución de la cámara principal en megapíxeles. */
    private int     camaraMP;

    /** Indica si el teléfono es compatible con redes 5G. */
    private boolean tiene5G;

    /**
     * Construye un teléfono con todos sus atributos.
     *
     * @param marca            marca comercial (p. ej. "Samsung")
     * @param modelo           nombre del modelo (p. ej. "Galaxy S23")
     * @param precio           precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento   año de lanzamiento; debe ser mayor que 1900
     * @param sistemaOperativo sistema operativo (p. ej. "Android")
     * @param almacenamientoGB almacenamiento interno en GB
     * @param camaraMP         megapíxeles de la cámara principal
     * @param tiene5G          {@code true} si el teléfono soporta redes 5G
     */
    public Telefono(String marca, String modelo, double precio, int añoLanzamiento,
                    String sistemaOperativo, int almacenamientoGB, int camaraMP, boolean tiene5G) {
        super(marca, modelo, precio, añoLanzamiento);
        this.sistemaOperativo = sistemaOperativo;
        this.almacenamientoGB = almacenamientoGB;
        this.camaraMP         = camaraMP;
        this.tiene5G          = tiene5G;
    }

    /**
     * Construye un teléfono de gama básica sin especificar cámara ni 5G.
     * La cámara queda en 12 MP y el soporte 5G en {@code false} por defecto.
     *
     * @param marca            marca comercial
     * @param modelo           nombre del modelo
     * @param precio           precio en dólares; debe ser mayor que cero
     * @param añoLanzamiento   año de lanzamiento; debe ser mayor que 1900
     * @param sistemaOperativo sistema operativo instalado
     * @param almacenamientoGB almacenamiento interno en GB
     */
    public Telefono(String marca, String modelo, double precio, int añoLanzamiento,
                    String sistemaOperativo, int almacenamientoGB) {
        this(marca, modelo, precio, añoLanzamiento, sistemaOperativo, almacenamientoGB, 12, false);
    }

    /**
     * {@inheritDoc}
     * @return {@code "TELÉFONO"}
     */
    @Override
    public String getTipo() { return "TELÉFONO"; }

    /**
     * {@inheritDoc}
     * Muestra sistema operativo, almacenamiento, megapíxeles y soporte 5G.
     */
    @Override
    public void mostrarEspecificaciones() {
        System.out.printf("  %s  Especificaciones:%s %s | %dGB | %dMP | 5G: %s%n",
                GRIS, RESET,
                sistemaOperativo, almacenamientoGB, camaraMP,
                tiene5G ? "Sí" : "No");
    }

    /**
     * {@inheritDoc}
     * Los teléfonos con cámara de 48 MP o más reciben 2 años de garantía;
     * los demás reciben 1 año.
     *
     * @return 2 si {@code camaraMP >= 48}; 1 en caso contrario
     */
    @Override
    public int calcularGarantia() {
        return camaraMP >= 48 ? 2 : 1;
    }

    /**
     * Simula tomar una sola foto con la cámara del teléfono.
     *
     * @see #tomarFoto(int)
     */
    public void tomarFoto() {
        System.out.println("  Foto tomada con cámara de " + camaraMP + " MP");
    }

    /**
     * Simula tomar varias fotos con la cámara del teléfono.
     *
     * @param numFotos cantidad de fotos a tomar
     * @see #tomarFoto()
     */
    public void tomarFoto(int numFotos) {
        System.out.println("  " + numFotos + " fotos tomadas con cámara de " + camaraMP + " MP");
    }

    /**
     * Extiende la representación de {@link Dispositivo#toString()} añadiendo
     * el sistema operativo y el almacenamiento.
     *
     * @return cadena con formato {@code "TIPO: Marca Modelo - $Precio | SO | XGB"}
     */
    @Override
    public String toString() {
        return super.toString() + " | " + sistemaOperativo + " | " + almacenamientoGB + "GB";
    }

    /** @return sistema operativo instalado */
    public String  getSistemaOperativo()           { return sistemaOperativo; }

    /** @return almacenamiento interno en GB */
    public int     getAlmacenamientoGB()           { return almacenamientoGB; }

    /** @return resolución de la cámara en megapíxeles */
    public int     getCamaraMP()                   { return camaraMP; }

    /** @return {@code true} si el teléfono soporta 5G */
    public boolean isTiene5G()                     { return tiene5G; }

    /** @param so nuevo sistema operativo */
    public void setSistemaOperativo(String so)     { this.sistemaOperativo = so; }

    /** @param gb nuevo almacenamiento en GB */
    public void setAlmacenamientoGB(int gb)        { this.almacenamientoGB = gb; }

    /** @param mp nuevos megapíxeles de la cámara */
    public void setCamaraMP(int mp)                { this.camaraMP = mp; }

    /** @param g5 {@code true} para habilitar 5G */
    public void setTiene5G(boolean g5)             { this.tiene5G = g5; }
}
