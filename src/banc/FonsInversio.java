package banc;

import java.time.LocalDate;

/**
 * Classe que representa un fons d'inversió bancari.
 * <p>
 * Un fons d'inversió és un producte financer associat a un {@link CompteCorrent}.
 * Permet als clients invertir diners en un fons amb una rendibilitat esperada
 * i un termini de venciment definit.
 * </p>
 * <p>
 * Relació: {@code FonsInversio} és una <b>agregació</b> de {@link CompteCorrent}.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see CompteCorrent
 */
public class FonsInversio {

    /** Nom identificatiu del fons d'inversió. */
    private String nom;

    /** Import en euros invertit en el fons. */
    private double import_;

    /** Rendibilitat esperada del fons, expressada en percentatge anual. */
    private double rendibilitat;

    /** Data d'obertura o subscripció del fons. */
    private LocalDate dataObertura;

    /** Data de venciment del fons d'inversió. */
    private LocalDate dataVenciment;

    /**
     * Constructor de la classe FonsInversio.
     *
     * @param nom           El nom del fons d'inversió.
     * @param import_       L'import en euros invertit al fons.
     * @param rendibilitat  La rendibilitat esperada en percentatge anual.
     * @param dataObertura  La data d'obertura del fons.
     * @param dataVenciment La data de venciment del fons.
     */
    public FonsInversio(String nom, double import_, double rendibilitat,
                        LocalDate dataObertura, LocalDate dataVenciment) {
        this.nom = nom;
        this.import_ = import_;
        this.rendibilitat = rendibilitat;
        this.dataObertura = dataObertura;
        this.dataVenciment = dataVenciment;
    }

    /**
     * Obté el nom del fons d'inversió.
     *
     * @return El nom del fons.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Estableix el nom del fons d'inversió.
     *
     * @param nom El nou nom del fons.
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Obté l'import invertit al fons.
     *
     * @return L'import en euros.
     */
    public double getImport() {
        return import_;
    }

    /**
     * Estableix l'import invertit al fons.
     *
     * @param import_ El nou import en euros.
     */
    public void setImport(double import_) {
        this.import_ = import_;
    }

    /**
     * Obté la rendibilitat esperada del fons.
     *
     * @return La rendibilitat en percentatge anual.
     */
    public double getRendibilitat() {
        return rendibilitat;
    }

    /**
     * Estableix la rendibilitat esperada del fons.
     *
     * @param rendibilitat La nova rendibilitat en percentatge anual.
     */
    public void setRendibilitat(double rendibilitat) {
        this.rendibilitat = rendibilitat;
    }

    /**
     * Obté la data d'obertura del fons.
     *
     * @return La data d'obertura.
     */
    public LocalDate getDataObertura() {
        return dataObertura;
    }

    /**
     * Estableix la data d'obertura del fons.
     *
     * @param dataObertura La nova data d'obertura.
     */
    public void setDataObertura(LocalDate dataObertura) {
        this.dataObertura = dataObertura;
    }

    /**
     * Obté la data de venciment del fons.
     *
     * @return La data de venciment.
     */
    public LocalDate getDataVenciment() {
        return dataVenciment;
    }

    /**
     * Estableix la data de venciment del fons.
     *
     * @param dataVenciment La nova data de venciment.
     */
    public void setDataVenciment(LocalDate dataVenciment) {
        this.dataVenciment = dataVenciment;
    }

    /**
     * Calcula el benefici esperat al venciment del fons.
     *
     * @return El benefici esperat en euros, calculat com (import * rendibilitat / 100).
     */
    public double calcularBeneficiEsperat() {
        return this.import_ * (this.rendibilitat / 100);
    }

    /**
     * Retorna una representació en text del fons d'inversió.
     *
     * @return Un String amb la informació del fons.
     */
    @Override
    public String toString() {
        return "FonsInversio{nom='" + nom + "', import=" + import_
                + ", rendibilitat=" + rendibilitat + "%, venciment=" + dataVenciment + "}";
    }
}
