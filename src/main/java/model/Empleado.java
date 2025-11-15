package model;

/**
 * La clase Empleado representa a una persona que es un empleado en la empresa.
 * Hereda de la clase Persona y añade atributos específicos de un empleado,
 * como el sueldo, el cargo y el departamento al que pertenece.
 */
public class Empleado extends Persona {

    // Atributos del UML
    /**
     * El cargo que ocupa el empleado en la empresa.
     */
    private String cargo;
    /**
     * El departamento al que está asignado el empleado.
     */
    private Departamento departamento;
    /**
     * El sueldo del empleado.
     */
    private double sueldo;

    /**
     * Constructor para crear un nuevo empleado.
     *
     * @param dni El DNI del empleado.
     * @param nombre El nombre del empleado.
     * @param edad La edad del empleado.
     * @param estado El estado civil del empleado.
     * @param sueldo El sueldo del empleado.
     * @param cargo El cargo del empleado.
     * @param departamento El departamento al que pertenece el empleado.
     */
    public Empleado(String dni, String nombre, int edad, String estado,
                    double sueldo, String cargo, Departamento departamento) {

        super(dni, nombre, edad, estado);

        this.sueldo = sueldo;
        this.cargo = cargo;
        this.departamento = departamento;
    }

    // Métodos del UML
    /**
     * Obtiene el cargo del empleado.
     *
     * @return El cargo del empleado.
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * Obtiene el departamento del empleado.
     *
     * @return El departamento del empleado.
     */
    public Departamento getDepartamento() {
        return departamento;
    }

    /**
     * Obtiene el sueldo del empleado.
     *
     * @return El sueldo del empleado.
     */
    public double getSueldo() {
        return sueldo;
    }

    /**
     * Establece el cargo del empleado.
     *
     * @param cargo El nuevo cargo del empleado.
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * Establece el departamento del empleado.
     *
     * @param departamento El nuevo departamento del empleado.
     */
    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    /**
     * Establece el sueldo del empleado.
     *
     * @param sueldo El nuevo sueldo del empleado.
     */
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    /**
     * Devuelve una representación en cadena del empleado.
     *
     * @return Una cadena que representa al empleado.
     */
    @Override
    public String toString() {
        return super.toString() + " -> Empleado{" +
                "cargo='" + cargo + '\'' +
                ", departamento=" + (departamento != null ? departamento.getNombre() : "null") +
                ", sueldo=" + sueldo +
                '}';
    }
}
