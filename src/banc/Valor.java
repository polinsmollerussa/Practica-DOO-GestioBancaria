package banc;

/**
 * Classe que representa un valor borsari dins d'una {@link CarteraValors}.
 * <p>
 * Un valor pot ser una acció, un bo, un ETF, etc. Emmagatzema el nom,
 * el nombre de títols en possessió i el preu de cotització actual.
 * </p>
 * <p>
 * Relació: {@code Valor} és part de la <b>composició</b> de {@link CarteraValors}.
 * No existeix sense la cartera a la qual pertany.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see CarteraValors
 */
public class Valor {

    /** Nom del valor borsari (p. ex., "Telefónica", "BBVA"). */
    private String nom;

    /** Nombre de títols d'aquest valor que es posseeixen. */
    private int nombreTitols;

    /** Preu actual de cotització del valor en euros per títol. */
    private double preuCotitzacio;

    /**
     * Constructor de la classe Valor.
     *
     * @param nom             El nom del valor borsari.
     * @param nombreTitols    El nombre de títols posseïts.
     * @param preuCotitzacio  El preu de cotització actual per títol en euros.
     */
    public Valor(String nom, int nombreTitols, double preuCotitzacio) {
        this.nom = nom;
        this.nombreTitols = nombreTitols;
        this.preuCotitzacio = preuCotitzacio;
    }

    /**
     * Obté el nom del valor borsari.
     *
     * @return El nom del valor.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom del valor borsari.
     *
     * @param nom El nou nom del valor.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté el nombre de títols posseïts d'aquest valor.
     *
     * @return El nombre de títols.
     */
    public int getNombreTitols() {
        return nombreTitols;
    }

    /**
     * Estableix el nombre de títols posseïts d'aquest valor.
     *
     * @param nombreTitols El nou nombre de títols.
     */
    public void setNombreTitols(int nombreTitols) {
        this.nombreTitols = nombreTitols;
    }

    /**
     * Obté el preu de cotització actual del valor.
     *
     * @return El preu per títol en euros.
     */
    public double getPreuCotitzacio() {
        return preuCotitzacio;
    }

    /**
     * Estableix el preu de cotització del valor.
     *
     * @param preuCotitzacio El nou preu per títol en euros.
     */
    public void setPreuCotitzacio(double preuCotitzacio) {
        this.preuCotitzacio = preuCotitzacio;
    }

    /**
     * Calcula el valor de mercat total d'aquest valor (títols × preu).
     *
     * @return El valor total en euros.
     */
    public double calcularValorMercat() {
        return this.nombreTitols * this.preuCotitzacio;
    }

    /**
     * Retorna una representació en text del valor borsari.
     *
     * @return Un String amb la informació del valor.
     */
    @Override
    public String toString() {
        return "Valor{nom='" + nom + "', titols=" + nombreTitols
                + ", preu=" + preuCotitzacio + "€}";
    }
}
