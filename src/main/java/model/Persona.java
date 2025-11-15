package model;

/**
 * La clase Persona representa a un individuo con sus datos personales básicos.
 * Es una clase base que puede ser extendida por otras clases como Empleado.
 */
public class Persona {

    //Atributos del UML
    /**
     * El DNI (Documento Nacional de Identidad) de la persona.
     */
    private String dni;
    /**
     * La edad de la persona.
     */
    private int edad;
    /**
     * El estado civil de la persona.
     */
    private String estado;
    /**
     * El nombre de la persona.
     */
    private String nombre;

    /**
     * Constructor para crear una nueva persona.
     *
     * @param dni El DNI de la persona.
     * @param nombre El nombre de la persona.
     * @param edad La edad de la persona.
     * @param estado El estado civil de la persona.
     */
    public Persona(String dni, String nombre, int edad, String estado) {
        this.dni = dni;
        this.nombre = nombre;
        this.edad = edad;
        this.estado = estado;
    }



    // Métodos del UML

    /**
     * Incrementa la edad de la persona en un año.
     */
    public void cumpleAnios(){
        this.edad++;
    }

    /**
     * Obtiene el DNI de la persona.
     *
     * @return El DNI de la persona.
     */
    public String getDni() {
        return dni;
    }

    /**
     * Establece el DNI de la persona.
     *
     * @param dni El nuevo DNI de la persona.
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Obtiene la edad de la persona.
     *
     * @return La edad de la persona.
     */
    public int getEdad() {
        return edad;
    }

    /**
     * Establece la edad de la persona.
     *
     * @param edad La nueva edad de la persona.
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Obtiene el estado civil de la persona.
     *
     * @return El estado civil de la persona.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Establece el estado civil de la persona.
     *
     * @param estado El nuevo estado civil de la persona.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return El nombre de la persona.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nombre El nuevo nombre de la persona.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //toString

    /**
     * Devuelve una representación en cadena de la persona.
     *
     * @return Una cadena que representa a la persona.
     */
    @Override
    public String toString() {
        return "Persona{" +
                "dni='" + dni + '\'' +
                ", edad=" + edad +
                ", estado='" + estado + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
