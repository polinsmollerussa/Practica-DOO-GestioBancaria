package banc;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa un compte corrent bancari.
 * <p>
 * El compte corrent és un tipus de {@link Compte} que pot tenir associades:
 * targetes de crèdit ({@link TargetaCredit}), fons d'inversió ({@link FonsInversio})
 * i carteres de valors ({@link CarteraValors}).
 * Només els comptes corrents poden tenir la resta de productes associats.
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Compte
 * @see TargetaCredit
 * @see FonsInversio
 * @see CarteraValors
 */
public class CompteCorrent extends Compte {

    /**
     * Llista de targetes de crèdit associades al compte corrent.
     * Relació: Agregació (les targetes poden existir independentment).
     */
    private List<TargetaCredit> targetes;

    /**
     * Llista de fons d'inversió associats al compte corrent.
     * Relació: Agregació.
     */
    private List<FonsInversio> fonsInversio;

    /**
     * Llista de carteres de valors associades al compte corrent.
     * Relació: Composició (la cartera no existeix sense el compte).
     */
    private List<CarteraValors> carteres;

    /**
     * Constructor de la classe CompteCorrent.
     *
     * @param numeroCompte  El número del compte.
     * @param dataObertura  La data d'obertura del compte.
     * @param saldo         El saldo inicial del compte.
     * @param tipusInteres  El tipus d'interès anual del compte.
     * @param client        El {@link Client} titular del compte.
     */
    public CompteCorrent(String numeroCompte, LocalDate dataObertura, double saldo,
                         double tipusInteres, Client client) {
        super(numeroCompte, dataObertura, saldo, tipusInteres, client);
        this.targetes = new ArrayList<>();
        this.fonsInversio = new ArrayList<>();
        this.carteres = new ArrayList<>();
    }

    /**
     * Obté la llista de targetes de crèdit associades al compte.
     *
     * @return Llista de {@link TargetaCredit}.
     */
    public List<TargetaCredit> getTargetes() {
        return targetes;
    }

    /**
     * Afegeix una targeta de crèdit al compte corrent.
     *
     * @param targeta La {@link TargetaCredit} a afegir.
     */
    public void afegirTargeta(TargetaCredit targeta) {
        this.targetes.add(targeta);
    }

    /**
     * Elimina una targeta de crèdit del compte corrent.
     *
     * @param targeta La {@link TargetaCredit} a eliminar.
     * @return {@code true} si s'ha eliminat correctament.
     */
    public boolean eliminarTargeta(TargetaCredit targeta) {
        return this.targetes.remove(targeta);
    }

    /**
     * Obté la llista de fons d'inversió associats al compte.
     *
     * @return Llista de {@link FonsInversio}.
     */
    public List<FonsInversio> getFonsInversio() {
        return fonsInversio;
    }

    /**
     * Afegeix un fons d'inversió al compte corrent.
     *
     * @param fons El {@link FonsInversio} a afegir.
     */
    public void afegirFonsInversio(FonsInversio fons) {
        this.fonsInversio.add(fons);
    }

    /**
     * Obté la llista de carteres de valors associades al compte.
     *
     * @return Llista de {@link CarteraValors}.
     */
    public List<CarteraValors> getCarteres() {
        return carteres;
    }

    /**
     * Afegeix una cartera de valors al compte corrent.
     *
     * @param cartera La {@link CarteraValors} a afegir.
     */
    public void afegirCartera(CarteraValors cartera) {
        this.carteres.add(cartera);
    }

    /**
     * Realitza un ingrés al compte corrent.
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
     * Realitza una retirada de diners del compte corrent.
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
     * Retorna una representació en text del compte corrent.
     *
     * @return Un String amb la informació del compte corrent.
     */
    @Override
    public String toString() {
        return "CompteCorrent{num='" + numeroCompte + "', saldo=" + saldo
                + ", targetes=" + targetes.size() + "}";
    }
}
