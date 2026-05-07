package banc;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa un client del banc.
 * <p>
 * Un client pot tenir associats múltiples {@link Compte} (corrents o a termini).
 * Hereta els atributs d'identificació personal de la classe {@link Persona}.
 * </p>
 * <p>
 * Relació: {@code Client} <b>té</b> una llista de {@link Compte} (associació 1..* amb Compte).
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Persona
 * @see Compte
 */
public class Client extends Persona {

    /**
     * Llista de comptes bancaris associats al client.
     * Un client pot tenir un o més comptes.
     */
    private List<Compte> comptes;

    /**
     * Constructor de la classe Client.
     *
     * @param dni     El DNI del client.
     * @param nom     El nom complet del client.
     * @param adreca  L'adreça postal del client.
     * @param telefon El número de telèfon del client.
     */
    public Client(String dni, String nom, String adreca, String telefon) {
        super(dni, nom, adreca, telefon);
        this.comptes = new ArrayList<>();
    }

    /**
     * Obté la llista de comptes associats al client.
     *
     * @return La llista de {@link Compte} del client.
     */
    public List<Compte> getComptes() {
        return comptes;
    }

    /**
     * Afegeix un compte bancari al client.
     *
     * @param compte El {@link Compte} a afegir.
     */
    public void afegirCompte(Compte compte) {
        this.comptes.add(compte);
    }

    /**
     * Elimina un compte bancari del client.
     *
     * @param compte El {@link Compte} a eliminar.
     * @return {@code true} si el compte s'ha eliminat correctament, {@code false} en cas contrari.
     */
    public boolean eliminarCompte(Compte compte) {
        return this.comptes.remove(compte);
    }

    /**
     * Retorna una representació en text del client.
     *
     * @return Un String amb la informació del client.
     */
    @Override
    public String toString() {
        return "Client{dni='" + dni + "', nom='" + nom + "', numComptes=" + comptes.size() + "}";
    }
}
