package model.dao;

import model.Empresa;
import java.sql.*;
import java.util.ArrayList;

/**
 * La clase EmpresaDAO proporciona métodos para acceder a los datos de las empresas en la base de datos.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre la tabla de empresas.
 */
public class EmpresaDAO {

    /**
     * Inserta una nueva empresa en la base de datos.
     *
     * @param e La empresa a insertar.
     * @return true si la inserción fue exitosa, false en caso contrario.
     */
    public boolean insertarEmpresa(Empresa e) {
        String sql = "INSERT INTO empresa (cif, nombre) VALUES (?, ?)";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getCif());
            ps.setString(2, e.getNombre());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException ex) {
            System.err.println("❌ Error insertando empresa: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Obtiene una empresa de la base de datos por su CIF.
     *
     * @param cif El CIF de la empresa a buscar.
     * @return La empresa encontrada, o null si no se encontró.
     */
    public Empresa getEmpresa(String cif) {
        String sql = "SELECT * FROM empresa WHERE cif=?";
        Empresa emp = null;

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, cif);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Empresa(
                        rs.getString("cif"),
                        rs.getString("nombre")
                );
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error obteniendo empresa: " + e.getMessage());
        }

        return emp;
    }

    /**
     * Obtiene todas las empresas de la base de datos.
     *
     * @return Una lista de todas las empresas.
     */
    public ArrayList<Empresa> getAllEmpresas() {
        ArrayList<Empresa> lista = new ArrayList<>();
        String sql = "SELECT * FROM empresa";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(new Empresa(
                        rs.getString("cif"),
                        rs.getString("nombre")
                ));
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.err.println("❌ Error listando empresas: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Actualiza una empresa en la base de datos.
     *
     * @param e La empresa con los datos actualizados.
     * @return true si la actualización fue exitosa, false en caso contrario.
     */
    public boolean actualizarEmpresa(Empresa e) {
        String sql = "UPDATE empresa SET nombre=? WHERE cif=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, e.getNombre());
            ps.setString(2, e.getCif());

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException ex) {
            System.err.println("❌ Error actualizando empresa: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Elimina una empresa de la base de datos por su CIF.
     *
     * @param cif El CIF de la empresa a eliminar.
     * @return true si la eliminación fue exitosa, false en caso contrario.
     */
    public boolean eliminarEmpresa(String cif) {
        String sql = "DELETE FROM empresa WHERE cif=?";

        try {
            Connection con = ConexionBD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, cif);

            boolean ok = ps.executeUpdate() > 0;
            ps.close();

            return ok;

        } catch (SQLException e) {
            System.err.println("❌ Error eliminando empresa: " + e.getMessage());
            return false;
        }
    }
}
