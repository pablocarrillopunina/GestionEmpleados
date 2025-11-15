package model.dao;

import model.Persona;
import java.sql.*;

/**
 * La clase PersonaDAO proporciona métodos para acceder a los datos de las personas en la base de datos.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre la tabla de personas.
 */
public class PersonaDAO {

    /**
     * Inserta una nueva persona en la base de datos.
     *
     * @param p La persona a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    public boolean insertarPersona(Persona p) {
        String sql = "INSERT INTO persona (dni, nombre, edad, estado) VALUES (?, ?, ?, ?)";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getDni());
            ps.setString(2, p.getNombre());
            ps.setInt(3, p.getEdad());
            ps.setString(4, p.getEstado());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error insertando persona: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene una persona de la base de datos por su DNI.
     *
     * @param dni El DNI de la persona a buscar.
     * @return La persona encontrada, o null si no se encontró.
     */
    public Persona getPersona(String dni) {
        String sql = "SELECT * FROM persona WHERE dni = ?";
        Persona p = null;

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                p = new Persona(
                        rs.getString("dni"),
                        rs.getString("nombre"),
                        rs.getInt("edad"),
                        rs.getString("estado")
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo persona: " + e.getMessage());
        }

        return p;
    }

    /**
     * Actualiza una persona en la base de datos.
     *
     * @param p La persona con los datos actualizados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarPersona(Persona p) {
        String sql = "UPDATE persona SET nombre=?, edad=?, estado=? WHERE dni=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNombre());
            ps.setInt(2, p.getEdad());
            ps.setString(3, p.getEstado());
            ps.setString(4, p.getDni());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error actualizando persona: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina una persona de la base de datos por su DNI.
     *
     * @param dni El DNI de la persona a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    public boolean eliminarPersona(String dni) {
        String sql = "DELETE FROM persona WHERE dni=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dni);
            boolean ok = ps.executeUpdate() > 0;

            ps.close();
            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error eliminando persona: " + e.getMessage());
            return false;
        }
    }
}
