package controller;

import model.Empleado;
import model.Departamento;
import model.dao.EmpleadoDAO;

import java.util.ArrayList;

/**
 * La clase `EmpleadoController` actúa como intermediario entre la vista y el modelo (DAO)
 * para la gestión de empleados.
 */
public class EmpleadoController {

    private EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    /**
     * Crea un nuevo empleado.
     *
     * @param dni El DNI del empleado.
     * @param nombre El nombre del empleado.
     * @param edad La edad del empleado.
     * @param estado El estado civil del empleado.
     * @param sueldo El sueldo del empleado.
     * @param cargo El cargo del empleado.
     * @param departamentoId El ID del departamento al que pertenece el empleado.
     * @return `true` si el empleado se creó correctamente, `false` en caso contrario.
     */
    public boolean crearEmpleado(String dni, String nombre, int edad, String estado,
                                 double sueldo, String cargo, String departamentoId) {

        Departamento dep = null;

        if (departamentoId != null && !departamentoId.isEmpty()) {
            dep = new Departamento();
            dep.setId(departamentoId);
        }

        Empleado emp = new Empleado(
                dni,
                nombre,
                edad,
                estado,
                sueldo,
                cargo,
                dep
        );

        return empleadoDAO.insertarEmpleado(emp);
    }

    /**
     * Obtiene un empleado por su DNI.
     *
     * @param dni El DNI del empleado a obtener.
     * @return El empleado encontrado, o `null` si no existe.
     */
    public Empleado obtenerEmpleado(String dni) {
        return empleadoDAO.getEmpleado(dni);
    }

    /**
     * Obtiene una lista de todos los empleados.
     *
     * @return Una lista con todos los empleados.
     */
    public ArrayList<Empleado> listarEmpleados() {
        return empleadoDAO.getAllEmpleados();
    }

    /**
     * Actualiza un empleado existente.
     *
     * @param dni El DNI del empleado a actualizar.
     * @param nombre El nuevo nombre del empleado.
     * @param edad La nueva edad del empleado.
     * @param estado El nuevo estado civil del empleado.
     * @param sueldo El nuevo sueldo del empleado.
     * @param cargo El nuevo cargo del empleado.
     * @param departamentoId El nuevo ID del departamento al que pertenece el empleado.
     * @return `true` si el empleado se actualizó correctamente, `false` en caso contrario.
     */
    public boolean actualizarEmpleado(String dni, String nombre, int edad, String estado,
                                      double sueldo, String cargo, String departamentoId) {

        Departamento dep = null;

        if (departamentoId != null && !departamentoId.isEmpty()) {
            dep = new Departamento();
            dep.setId(departamentoId);
        }

        Empleado emp = new Empleado(
                dni,
                nombre,
                edad,
                estado,
                sueldo,
                cargo,
                dep
        );

        return empleadoDAO.actualizarEmpleado(emp);
    }

    /**
     * Elimina un empleado por su DNI.
     *
     * @param dni El DNI del empleado a eliminar.
     * @return `true` si el empleado se eliminó correctamente, `false` en caso contrario.
     */
    public boolean eliminarEmpleado(String dni) {
        return empleadoDAO.eliminarEmpleado(dni);
    }
}
