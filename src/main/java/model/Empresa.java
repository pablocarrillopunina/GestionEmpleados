package model;

/**
 * La clase Empresa representa una entidad empresarial.
 * Contiene información básica sobre la empresa, como su CIF y nombre.
 */
public class Empresa {

    // atributos
    /**
     * El CIF (Código de Identificación Fiscal) de la empresa.
     */
    private String cif;
    /**
     * El nombre de la empresa.
     */
    private String nombre;

    /**
     * Constructor para crear una nueva empresa.
     *
     * @param cif El CIF de la empresa.
     * @param nombre El nombre de la empresa.
     */
    public Empresa(String cif, String nombre){
        this.cif = cif;
        this.nombre = nombre;
    }

    // Métodos

    /**
     * Obtiene el CIF de la empresa.
     *
     * @return El CIF de la empresa.
     */
    public String getCif() {
        return cif;
    }

    /**
     * Establece el CIF de la empresa.
     *
     * @param cif El nuevo CIF de la empresa.
     */
    public void setCif(String cif) {
        this.cif = cif;
    }

    /**
     * Obtiene el nombre de la empresa.
     *
     * @return El nombre de la empresa.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la empresa.
     *
     * @param nombre El nuevo nombre de la empresa.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //toString

    /**
     * Devuelve una representación en cadena de la empresa.
     *
     * @return Una cadena que representa a la empresa.
     */
    @Override
    public String toString() {
        return "Empresa{" +
                "cif='" + cif + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
