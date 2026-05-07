package banc;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa una cartera de valors borsaris.
 * <p>
 * Una cartera de valors és un producte financer associat a un {@link CompteCorrent}
 * que agrupa un conjunt de {@link Valor}. La cartera no pot existir sense el compte.
 * </p>
 * <p>
 * Relació: {@code CarteraValors} té una <b>composició</b> de {@link Valor}.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see CompteCorrent
 * @see Valor
 */
public class CarteraValors {

    /** Nom identificatiu de la cartera de valors. */
    private String nom;

    /** Llista de valors que componen la cartera. */
    private List<Valor> valors;

    /**
     * Constructor de la classe CarteraValors.
     *
     * @param nom El nom de la cartera de valors.
     */
    public CarteraValors(String nom) {
        this.nom = nom;
        this.valors = new ArrayList<>();
    }

    /**
     * Obté el nom de la cartera.
     *
     * @return El nom de la cartera.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom de la cartera.
     *
     * @param nom El nou nom de la cartera.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté la llista de valors de la cartera.
     *
     * @return La llista de {@link Valor}.
     */
    public List<Valor> getValors() {
        return valors;
    }

    /**
     * Afegeix un valor a la cartera.
     *
     * @param valor El {@link Valor} a afegir.
     */
    public void afegirValor(Valor valor) {
        this.valors.add(valor);
    }

    /**
     * Elimina un valor de la cartera.
     *
     * @param valor El {@link Valor} a eliminar.
     * @return {@code true} si s'ha eliminat correctament.
     */
    public boolean eliminarValor(Valor valor) {
        return this.valors.remove(valor);
    }

    /**
     * Calcula el valor total de mercat de la cartera.
     *
     * @return El valor total en euros (suma de títols x preu cotització).
     */
    public double calcularValorTotal() {
        double total = 0;
        for (Valor v : valors) {
            total += v.getNombreTitols() * v.getPreuCotitzacio();
        }
        return total;
    }

    /**
     * Retorna una representació en text de la cartera.
     *
     * @return Un String amb la informació de la cartera.
     */
    @Override
    public String toString() {
        return "CarteraValors{nom='" + nom + "', numValors=" + valors.size() + "}";
    }
}
