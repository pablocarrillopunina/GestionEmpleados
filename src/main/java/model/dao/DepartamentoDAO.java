package model.dao;

import model.Departamento;
import model.Empresa;

import java.sql.*;
import java.util.ArrayList;

/**
 * La clase DepartamentoDAO proporciona métodos para acceder a los datos de los departamentos en la base de datos.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre la tabla de departamentos.
 */
public class DepartamentoDAO {

    private EmpresaDAO empresaDAO = new EmpresaDAO();

    /**
     * Inserta un nuevo departamento en la base de datos.
     *
     * @param d El departamento a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    public boolean insertarDepartamento(Departamento d) {
        String sql = "INSERT INTO departamento (id, nombre, localizacion, empresa_cif) VALUES (?, ?, ?, ?)";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getId());
            ps.setString(2, d.getNombre());
            ps.setString(3, d.getLocalizacion());

            if (d.getEmpresa() != null)
                ps.setString(4, d.getEmpresa().getCif());
            else
                ps.setNull(4, Types.VARCHAR);

            boolean ok = ps.executeUpdate() > 0;
            ps.close();
            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error insertando departamento: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene un departamento de la base de datos por su ID.
     *
     * @param id El ID del departamento a buscar.
     * @return El departamento encontrado, o null si no se encontró.
     */
    public Departamento getDepartamento(String id) {
        String sql = "SELECT * FROM departamento WHERE id=?";
        Departamento dep = null;

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Empresa empresa = empresaDAO.getEmpresa(rs.getString("empresa_cif"));

                dep = new Departamento(
                        rs.getString("id"),
                        rs.getString("nombre"),
                        rs.getString("localizacion"),
                        empresa
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo departamento: " + e.getMessage());
        }

        return dep;
    }

    /**
     * Obtiene todos los departamentos de la base de datos.
     *
     * @return Una lista de todos los departamentos.
     */
    public ArrayList<Departamento> getAllDepartamentos() {
        ArrayList<Departamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM departamento";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Empresa empresa = empresaDAO.getEmpresa(rs.getString("empresa_cif"));

                Departamento dep = new Departamento(
                        rs.getString("id"),
                        rs.getString("nombre"),
                        rs.getString("localizacion"),
                        empresa
                );

                lista.add(dep);
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error listando departamentos: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Actualiza un departamento en la base de datos.
     *
     * @param d El departamento con los datos actualizados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarDepartamento(Departamento d) {
        String sql = "UPDATE departamento SET nombre=?, localizacion=?, empresa_cif=? WHERE id=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, d.getNombre());
            ps.setString(2, d.getLocalizacion());

            if (d.getEmpresa() != null)
                ps.setString(3, d.getEmpresa().getCif());
            else
                ps.setNull(3, Types.VARCHAR);

            ps.setString(4, d.getId());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();
            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error actualizando departamento: " + e.getMessage());
            return false;
        }
    }

    /**
     * Elimina un departamento de la base de datos por su ID.
     *
     * @param id El ID del departamento a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    public boolean eliminarDepartamento(String id) {
        String sql = "DELETE FROM departamento WHERE id=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, id);

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error eliminando departamento: " + e.getMessage());
            return false;
        }
    }
}
