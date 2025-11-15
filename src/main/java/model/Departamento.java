package model;

import java.util.ArrayList;

/**
 * La clase Departamento representa un departamento dentro de una empresa.
 * Contiene información sobre el departamento, como su identificación, nombre, localización,
 * la empresa a la que pertenece y una lista de empleados que trabajan en él.
 */
public class Departamento {

    // Atributos del UML
    /**
     * Lista de empleados que pertenecen al departamento.
     */
    private ArrayList<Empleado> empleados;
    /**
     * La empresa a la que pertenece el departamento.
     */
    private Empresa empresa;
    /**
     * El identificador único del departamento.
     */
    private String id;
    /**
     * La localización física del departamento.
     */
    private String localizacion;
    /**
     * El nombre del departamento.
     */
    private String nombre;

    /**
     * Constructor por defecto.
     * Inicializa la lista de empleados.
     */
    public Departamento() {
        this.empleados = new ArrayList<>();
    }

    /**
     * Constructor con parámetros para crear un nuevo departamento.
     *
     * @param id El identificador único del departamento.
     * @param nombre El nombre del departamento.
     * @param localizacion La localización del departamento.
     * @param empresa La empresa a la que pertenece el departamento.
     */
    public Departamento(String id, String nombre, String localizacion, Empresa empresa) {
        this.id = id;
        this.nombre = nombre;
        this.localizacion = localizacion;
        this.empresa = empresa;
        this.empleados = new ArrayList<>();
    }

    // Métodos EXACTOS DEL UML

    /**
     * Añade un empleado a la lista de empleados del departamento.
     *
     * @param empleado El empleado a añadir.
     */
    public void altaEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    /**
     * Elimina un empleado de la lista de empleados del departamento.
     *
     * @param empleado El empleado a eliminar.
     */
    public void bajaEmpleado(Empleado empleado) {
        empleados.remove(empleado);
    }

    /**
     * Obtiene la lista de empleados del departamento.
     *
     * @return Una lista de empleados.
     */
    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    /**
     * Obtiene la empresa a la que pertenece el departamento.
     *
     * @return La empresa del departamento.
     */
    public Empresa getEmpresa() {
        return empresa;
    }

    /**
     * Obtiene el identificador del departamento.
     *
     * @return El ID del departamento.
     */
    public String getId() {
        return id;
    }

    /**
     * Obtiene la localización del departamento.
     *
     * @return La localización del departamento.
     */
    public String getLocalizacion() {
        return localizacion;
    }

    /**
     * Obtiene el nombre del departamento.
     *
     * @return El nombre del departamento.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece la empresa a la que pertenece el departamento.
     *
     * @param empresa La nueva empresa del departamento.
     */
    public void setEmpresa(Empresa empresa) {
        this.empresa = empresa;
    }

    /**
     * Establece el identificador del departamento.
     *
     * @param id El nuevo ID del departamento.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Establece la localización del departamento.
     *
     * @param localizacion La nueva localización del departamento.
     */
    public void setLocalizacion(String localizacion) {
        this.localizacion = localizacion;
    }

    /**
     * Establece el nombre del departamento.
     *
     * @param nombre El nuevo nombre del departamento.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve una representación en cadena del departamento.
     *
     * @return Una cadena que representa al departamento.
     */
    @Override
    public String toString() {
        return "Departamento{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", localizacion='" + localizacion + '\'' +
                ", empresa=" + (empresa != null ? empresa.getNombre() : "null") +
                ", empleados=" + empleados.size() +
                '}';
    }
}
