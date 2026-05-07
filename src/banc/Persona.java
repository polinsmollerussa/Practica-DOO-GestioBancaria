package banc;

/**
 * Classe abstracta que representa una persona del sistema bancari.
 * <p>
 * Actua com a classe base per a {@link Client} i {@link Empleat},
 * compartint els atributs comuns d'identificació personal.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Client
 * @see Empleat
 */
public abstract class Persona {

    /** Document Nacional d'Identitat de la persona. */
    protected String dni;

    /** Nom complet de la persona. */
    protected String nom;

    /** Adreça postal de la persona. */
    protected String adreca;

    /** Número de telèfon de contacte de la persona. */
    protected String telefon;

    /**
     * Constructor de la classe Persona.
     *
     * @param dni    El DNI de la persona.
     * @param nom    El nom complet de la persona.
     * @param adreca L'adreça postal de la persona.
     * @param telefon El número de telèfon de la persona.
     */
    public Persona(String dni, String nom, String adreca, String telefon) {
        this.dni = dni;
        this.nom = nom;
        this.adreca = adreca;
        this.telefon = telefon;
    }

    /**
     * Obté el DNI de la persona.
     *
     * @return El DNI de la persona.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Estableix el DNI de la persona.
     *
     * @param dni El nou DNI de la persona.
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Obté el nom complet de la persona.
     *
     * @return El nom de la persona.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom complet de la persona.
     *
     * @param nom El nou nom de la persona.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté l'adreça postal de la persona.
     *
     * @return L'adreça de la persona.
     */
    public String getAdreca() {
        return adreca;
    }

    /**
     * Estableix l'adreça postal de la persona.
     *
     * @param adreca La nova adreça de la persona.
     */
    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }

    /**
     * Obté el telèfon de contacte de la persona.
     *
     * @return El telèfon de la persona.
     */
    public String getTelefon() {
        return telefon;
    }

    /**
     * Estableix el telèfon de contacte de la persona.
     *
     * @param telefon El nou telèfon de la persona.
     */
    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    /**
     * Retorna una representació en text de la persona.
     *
     * @return Un String amb la informació bàsica de la persona.
     */
    @Override
    public String toString() {
        return "Persona{dni='" + dni + "', nom='" + nom + "', adreca='" + adreca + "', telefon='" + telefon + "'}";
    }
}
