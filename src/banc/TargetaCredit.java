package banc;

import java.time.LocalDate;

/**
 * Classe que representa una targeta de crèdit bancària.
 * <p>
 * Les targetes de crèdit estan associades a un {@link CompteCorrent}.
 * Emmagatzema el tipus de targeta, el seu número, el titular i la data de caducitat.
 * </p>
 * <p>
 * Relació: {@code TargetaCredit} és una <b>agregació</b> de {@link CompteCorrent}
 * (la targeta pot existir de manera independent, però normalment s'associa a un compte).
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see CompteCorrent
 */
public class TargetaCredit {

    /** Tipus de la targeta (p. ex., Visa, MasterCard, American Express). */
    private String tipus;

    /** Número identificatiu de la targeta de crèdit. */
    private String numero;

    /** Nom del titular de la targeta de crèdit. */
    private String titular;

    /** Data de caducitat de la targeta de crèdit. */
    private LocalDate dataCaducitat;

    /**
     * Constructor de la classe TargetaCredit.
     *
     * @param tipus         El tipus de targeta (Visa, MasterCard, etc.).
     * @param numero        El número de la targeta.
     * @param titular       El nom del titular de la targeta.
     * @param dataCaducitat La data de caducitat de la targeta.
     */
    public TargetaCredit(String tipus, String numero, String titular, LocalDate dataCaducitat) {
        this.tipus = tipus;
        this.numero = numero;
        this.titular = titular;
        this.dataCaducitat = dataCaducitat;
    }

    /**
     * Obté el tipus de la targeta de crèdit.
     *
     * @return El tipus de targeta (Visa, MasterCard, etc.).
     */
    public String getTipus() {
        return tipus;
    }

    /**
     * Estableix el tipus de la targeta de crèdit.
     *
     * @param tipus El nou tipus de targeta.
     */
    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    /**
     * Obté el número de la targeta de crèdit.
     *
     * @return El número de la targeta.
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Estableix el número de la targeta de crèdit.
     *
     * @param numero El nou número de la targeta.
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }

    /**
     * Obté el nom del titular de la targeta.
     *
     * @return El nom del titular.
     */
    public String getTitular() {
        return titular;
    }

    /**
     * Estableix el nom del titular de la targeta.
     *
     * @param titular El nou nom del titular.
     */
    public void setTitular(String titular) {
        this.titular = titular;
    }

    /**
     * Obté la data de caducitat de la targeta.
     *
     * @return La data de caducitat.
     */
    public LocalDate getDataCaducitat() {
        return dataCaducitat;
    }

    /**
     * Estableix la data de caducitat de la targeta.
     *
     * @param dataCaducitat La nova data de caducitat.
     */
    public void setDataCaducitat(LocalDate dataCaducitat) {
        this.dataCaducitat = dataCaducitat;
    }

    /**
     * Comprova si la targeta de crèdit és vigent (no ha caducat).
     *
     * @return {@code true} si la targeta és vigent, {@code false} si ha caducat.
     */
    public boolean esVigent() {
        return LocalDate.now().isBefore(dataCaducitat);
    }

    /**
     * Retorna una representació en text de la targeta de crèdit.
     *
     * @return Un String amb la informació de la targeta.
     */
    @Override
    public String toString() {
        return "TargetaCredit{tipus='" + tipus + "', numero='" + numero
                + "', titular='" + titular + "', caducitat=" + dataCaducitat + "}";
    }
}
