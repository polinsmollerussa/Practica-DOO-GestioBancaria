package banc;

import java.time.LocalDate;

/**
 * Classe que representa un compte a termini bancari.
 * <p>
 * El compte a termini és un tipus de {@link Compte} que, a diferència del
 * {@link CompteCorrent}, té una durada fixada en mesos i no permet associar
 * altres productes bancaris. Ofereix generalment un tipus d'interès més elevat.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Compte
 * @see CompteCorrent
 */
public class CompteTermini extends Compte {

    /**
     * Nombre de mesos que el compte estarà obert fins al seu venciment.
     */
    private int mesosObertura;

    /**
     * Constructor de la classe CompteTermini.
     *
     * @param numeroCompte  El número del compte.
     * @param dataObertura  La data d'obertura del compte.
     * @param saldo         El saldo inicial del compte.
     * @param tipusInteres  El tipus d'interès anual del compte.
     * @param client        El {@link Client} titular del compte.
     * @param mesosObertura El nombre de mesos que el compte romandrà obert.
     */
    public CompteTermini(String numeroCompte, LocalDate dataObertura, double saldo,
                         double tipusInteres, Client client, int mesosObertura) {
        super(numeroCompte, dataObertura, saldo, tipusInteres, client);
        this.mesosObertura = mesosObertura;
    }

    /**
     * Obté el nombre de mesos de durada del compte a termini.
     *
     * @return El nombre de mesos d'obertura del compte.
     */
    public int getMesosObertura() {
        return mesosObertura;
    }

    /**
     * Estableix el nombre de mesos de durada del compte a termini.
     *
     * @param mesosObertura El nou nombre de mesos d'obertura.
     */
    public void setMesosObertura(int mesosObertura) {
        this.mesosObertura = mesosObertura;
    }

    /**
     * Calcula la data de venciment del compte a termini.
     *
     * @return La {@link LocalDate} de venciment del compte.
     */
    public LocalDate calcularDataVenciment() {
        return this.dataObertura.plusMonths(mesosObertura);
    }

    /**
     * Realitza un ingrés al compte a termini.
     * <p>
     * Normalment, en un compte a termini no es permeten ingressos intermedis,
     * però aquest mètode en permet la implementació bàsica.
     * </p>
     *
     * @param quantitat La quantitat en euros a ingressar. Ha de ser positiva.
     */
    @Override
    public void ingressar(double quantitat) {
        if (quantitat > 0) {
            this.saldo += quantitat;
        }
    }

    /**
     * Realitza una retirada de diners del compte a termini.
     * <p>
     * Normalment, en un compte a termini les retirades abans del venciment
     * poden comportar penalitzacions.
     * </p>
     *
     * @param quantitat La quantitat en euros a retirar.
     * @return {@code true} si hi ha saldo suficient i s'ha efectuat la retirada,
     *         {@code false} en cas contrari.
     */
    @Override
    public boolean retirar(double quantitat) {
        if (quantitat > 0 && this.saldo >= quantitat) {
            this.saldo -= quantitat;
            return true;
        }
        return false;
    }

    /**
     * Retorna una representació en text del compte a termini.
     *
     * @return Un String amb la informació del compte a termini.
     */
    @Override
    public String toString() {
        return "CompteTermini{num='" + numeroCompte + "', saldo=" + saldo
                + ", mesos=" + mesosObertura + "}";
    }
}
