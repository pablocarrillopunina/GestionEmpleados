package model.dao;

import model.Departamento;
import model.Empleado;
import model.Persona;

import java.sql.*;
import java.util.ArrayList;

/**
 * La clase EmpleadoDAO proporciona métodos para acceder a los datos de los empleados en la base de datos.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre la tabla de empleados.
 */
public class EmpleadoDAO {

    private PersonaDAO personaDAO = new PersonaDAO();
    private DepartamentoDAO departamentoDAO = new DepartamentoDAO();

    /**
     * Inserta un nuevo empleado en la base de datos.
     * Primero inserta la persona y luego el empleado.
     *
     * @param emp El empleado a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    public boolean insertarEmpleado(Empleado emp) {

        // Primero insertar Persona
        personaDAO.insertarPersona(emp);

        String sql = "INSERT INTO empleado (dni, cargo, sueldo, departamento_id) VALUES (?, ?, ?, ?)";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getDni());
            ps.setString(2, emp.getCargo());
            ps.setDouble(3, emp.getSueldo());

            if (emp.getDepartamento() != null)
                ps.setString(4, emp.getDepartamento().getId());
            else
                ps.setNull(4, Types.VARCHAR);

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error insertando empleado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un empleado de la base de datos por su DNI.
     *
     * @param dni El DNI del empleado a buscar.
     * @return El empleado encontrado, o null si no se encontró.
     */
    public Empleado getEmpleado(String dni) {

        String sql = "SELECT * FROM empleado WHERE dni = ?";
        Empleado emp = null;

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // Cargar Persona completa
                Persona p = personaDAO.getPersona(dni);

                // Cargar Departamento COMPLETO (no uno vacío)
                Departamento dep = departamentoDAO.getDepartamento(rs.getString("departamento_id"));

                emp = new Empleado(
                        p.getDni(),
                        p.getNombre(),
                        p.getEdad(),
                        p.getEstado(),
                        rs.getDouble("sueldo"),
                        rs.getString("cargo"),
                        dep
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo empleado: " + e.getMessage());
        }

        return emp;
    }

    /**
     * Obtiene todos los empleados de la base de datos.
     *
     * @return Una lista de todos los empleados.
     */
    public ArrayList<Empleado> getAllEmpleados() {

        ArrayList<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Persona p = personaDAO.getPersona(rs.getString("dni"));

                Departamento dep = departamentoDAO.getDepartamento(
                        rs.getString("departamento_id")
                );

                Empleado emp = new Empleado(
                        p.getDni(),
                        p.getNombre(),
                        p.getEdad(),
                        p.getEstado(),
                        rs.getDouble("sueldo"),
                        rs.getString("cargo"),
                        dep
                );

                lista.add(emp);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error listando empleados: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Actualiza un empleado en la base de datos.
     * Primero actualiza la persona y luego el empleado.
     *
     * @param emp El empleado con los datos actualizados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarEmpleado(Empleado emp) {

        // Actualizar Persona primero
        personaDAO.actualizarPersona(emp);

        String sql = "UPDATE empleado SET cargo=?, sueldo=?, departamento_id=? WHERE dni=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getCargo());
            ps.setDouble(2, emp.getSueldo());

            if (emp.getDepartamento() != null)
                ps.setString(3, emp.getDepartamento().getId());
            else
                ps.setNull(3, Types.VARCHAR);

            ps.setString(4, emp.getDni());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error actualizando empleado: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un empleado de la base de datos por su DNI.
     * Primero elimina el empleado y luego la persona.
     *
     * @param dni El DNI del empleado a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    public boolean eliminarEmpleado(String dni) {

        String sql = "DELETE FROM empleado WHERE dni=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            if (ok)
                personaDAO.eliminarPersona(dni);

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error eliminando empleado: " + e.getMessage());
            return false;
        }
    }
}
