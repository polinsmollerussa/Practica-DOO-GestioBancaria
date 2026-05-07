package banc;

import java.time.LocalDate;

/**
 * Classe abstracta que representa un compte bancari.
 * <p>
 * Un compte és un producte bancari associat a un {@link Client}. Conté la informació
 * bàsica de qualsevol tipus de compte. Les subclasses {@link CompteCorrent} i
 * {@link CompteTermini} especifiquen el comportament concret de cada tipus.
 * </p>
 * <p>
 * Relació: {@code Compte} és una <b>composició</b> de {@link Client} (no existeix sense el Client).
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see CompteCorrent
 * @see CompteTermini
 * @see Client
 */
public abstract class Compte {

    /** Número identificatiu únic del compte bancari. */
    protected String numeroCompte;

    /** Data en que es va obrir el compte. */
    protected LocalDate dataObertura;

    /** Saldo actual del compte en euros. */
    protected double saldo;

    /** Tipus d'interès anual aplicat al compte, expressat en percentatge. */
    protected double tipusInteres;

    /** Client titular propietari del compte. */
    protected Client client;

    /**
     * Constructor de la classe Compte.
     *
     * @param numeroCompte  El número identificatiu del compte.
     * @param dataObertura  La data d'obertura del compte.
     * @param saldo         El saldo inicial del compte.
     * @param tipusInteres  El tipus d'interès anual del compte.
     * @param client        El {@link Client} titular del compte.
     */
    public Compte(String numeroCompte, LocalDate dataObertura, double saldo, double tipusInteres, Client client) {
        this.numeroCompte = numeroCompte;
        this.dataObertura = dataObertura;
        this.saldo = saldo;
        this.tipusInteres = tipusInteres;
        this.client = client;
    }

    /**
     * Obté el número del compte.
     *
     * @return El número del compte.
     */
    public String getNumeroCompte() {
        return numeroCompte;
    }

    /**
     * Estableix el número del compte.
     *
     * @param numeroCompte El nou número del compte.
     */
    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    /**
     * Obté la data d'obertura del compte.
     *
     * @return La data d'obertura.
     */
    public LocalDate getDataObertura() {
        return dataObertura;
    }

    /**
     * Estableix la data d'obertura del compte.
     *
     * @param dataObertura La nova data d'obertura.
     */
    public void setDataObertura(LocalDate dataObertura) {
        this.dataObertura = dataObertura;
    }

    /**
     * Obté el saldo actual del compte.
     *
     * @return El saldo en euros.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Estableix el saldo del compte.
     *
     * @param saldo El nou saldo en euros.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obté el tipus d'interès del compte.
     *
     * @return El tipus d'interès anual en percentatge.
     */
    public double getTipusInteres() {
        return tipusInteres;
    }

    /**
     * Estableix el tipus d'interès del compte.
     *
     * @param tipusInteres El nou tipus d'interès anual.
     */
    public void setTipusInteres(double tipusInteres) {
        this.tipusInteres = tipusInteres;
    }

    /**
     * Obté el client titular del compte.
     *
     * @return El {@link Client} titular.
     */
    public Client getClient() {
        return client;
    }

    /**
     * Realitza un ingrés al compte.
     *
     * @param quantitat La quantitat en euros a ingressar. Ha de ser positiva.
     */
    public abstract void ingressar(double quantitat);

    /**
     * Realitza una retirada de diners del compte.
     *
     * @param quantitat La quantitat en euros a retirar. Ha de ser positiva i no superar el saldo.
     * @return {@code true} si la retirada s'ha efectuat correctament, {@code false} si no hi ha saldo suficient.
     */
    public abstract boolean retirar(double quantitat);

    /**
     * Retorna una representació en text del compte.
     *
     * @return Un String amb la informació bàsica del compte.
     */
    @Override
    public String toString() {
        return "Compte{num='" + numeroCompte + "', saldo=" + saldo + ", client=" + client.getNom() + "}";
    }
}
