package controller;

import model.Empleado;
import model.Departamento;
import model.dao.EmpleadoDAO;

import java.util.ArrayList;

public class EmpleadoController {

    private EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    // Crear empleado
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

    // Obtener empleado
    public Empleado obtenerEmpleado(String dni) {
        return empleadoDAO.getEmpleado(dni);
    }

    // Listar empleados
    public ArrayList<Empleado> listarEmpleados() {
        return empleadoDAO.getAllEmpleados();
    }

    // Actualizar empleado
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

    // Eliminar empleado
    public boolean eliminarEmpleado(String dni) {
        return empleadoDAO.eliminarEmpleado(dni);
    }
}
