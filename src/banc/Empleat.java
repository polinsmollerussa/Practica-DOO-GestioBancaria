package banc;

/**
 * Classe que representa un empleat del banc.
 * <p>
 * Un empleat treballa en una {@link Sucursal} concreta. Hereta els atributs
 * d'identificació personal de la classe {@link Persona}.
 * </p>
 * <p>
 * Relació: {@code Empleat} <b>treballa a</b> una {@link Sucursal} (associació N..1 amb Sucursal).
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Persona
 * @see Sucursal
 */
public class Empleat extends Persona {

    /**
     * La sucursal bancària on treballa l'empleat.
     */
    private Sucursal sucursal;

    /**
     * Constructor de la classe Empleat.
     *
     * @param dni      El DNI de l'empleat.
     * @param nom      El nom complet de l'empleat.
     * @param adreca   L'adreça postal de l'empleat.
     * @param telefon  El número de telèfon de l'empleat.
     * @param sucursal La {@link Sucursal} on treballa l'empleat.
     */
    public Empleat(String dni, String nom, String adreca, String telefon, Sucursal sucursal) {
        super(dni, nom, adreca, telefon);
        this.sucursal = sucursal;
    }

    /**
     * Obté la sucursal on treballa l'empleat.
     *
     * @return La {@link Sucursal} de l'empleat.
     */
    public Sucursal getSucursal() {
        return sucursal;
    }

    /**
     * Estableix la sucursal on treballa l'empleat.
     *
     * @param sucursal La nova {@link Sucursal} de l'empleat.
     */
    public void setSucursal(Sucursal sucursal) {
        this.sucursal = sucursal;
    }

    /**
     * Retorna una representació en text de l'empleat.
     *
     * @return Un String amb la informació de l'empleat i la seva sucursal.
     */
    @Override
    public String toString() {
        return "Empleat{dni='" + dni + "', nom='" + nom + "', sucursal=" + sucursal + "}";
    }
}
