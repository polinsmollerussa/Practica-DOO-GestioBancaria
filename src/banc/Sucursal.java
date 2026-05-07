package banc;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa una sucursal bancària.
 * <p>
 * Cada sucursal té un identificador únic i una adreça. Una sucursal pot tenir
 * associats múltiples {@link Empleat}.
 * </p>
 * <p>
 * Relació: {@code Sucursal} <b>agrupa</b> múltiples {@link Empleat} (associació 1..* amb Empleat).
 * </p>
 *
 * @author Estudiant
 * @version 1.0
 * @see Empleat
 */
public class Sucursal {

    /** Identificador únic de la sucursal. */
    private int identificador;

    /** Adreça física de la sucursal. */
    private String adreca;

    /** Llista d'empleats que treballen a la sucursal. */
    private List<Empleat> empleats;

    /**
     * Constructor de la classe Sucursal.
     *
     * @param identificador L'identificador únic de la sucursal.
     * @param adreca        L'adreça física de la sucursal.
     */
    public Sucursal(int identificador, String adreca) {
        this.identificador = identificador;
        this.adreca = adreca;
        this.empleats = new ArrayList<>();
    }

    /**
     * Obté l'identificador de la sucursal.
     *
     * @return L'identificador de la sucursal.
     */
    public int getIdentificador() {
        return identificador;
    }

    /**
     * Estableix l'identificador de la sucursal.
     *
     * @param identificador El nou identificador de la sucursal.
     */
    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }

    /**
     * Obté l'adreça de la sucursal.
     *
     * @return L'adreça de la sucursal.
     */
    public String getAdreca() {
        return adreca;
    }

    /**
     * Estableix l'adreça de la sucursal.
     *
     * @param adreca La nova adreça de la sucursal.
     */
    public void setAdreca(String adreca) {
        this.adreca = adreca;
    }

    /**
     * Obté la llista d'empleats de la sucursal.
     *
     * @return La llista d'{@link Empleat} de la sucursal.
     */
    public List<Empleat> getEmpleat() {
        return empleats;
    }

    /**
     * Afegeix un empleat a la sucursal.
     *
     * @param empleat L'{@link Empleat} a afegir.
     */
    public void afegirEmpleat(Empleat empleat) {
        this.empleats.add(empleat);
    }

    /**
     * Retorna una representació en text de la sucursal.
     *
     * @return Un String amb la informació de la sucursal.
     */
    @Override
    public String toString() {
        return "Sucursal{id=" + identificador + ", adreca='" + adreca + "'}";
    }
}
