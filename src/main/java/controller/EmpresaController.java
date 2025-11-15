package controller;

import model.Empresa;
import model.dao.EmpresaDAO;
import java.util.ArrayList;

/**
 * La clase `EmpresaController` actúa como intermediario entre la vista y el modelo (DAO)
 * para la gestión de empresas.
 */
public class EmpresaController {

    private EmpresaDAO empresaDAO = new EmpresaDAO();

    /**
     * Crea una nueva empresa.
     *
     * @param cif El CIF de la empresa.
     * @param nombre El nombre de la empresa.
     * @return `true` si la empresa se creó correctamente, `false` en caso contrario.
     */
    public boolean crearEmpresa(String cif, String nombre) {
        Empresa empresa = new Empresa(cif, nombre);
        return empresaDAO.insertarEmpresa(empresa);
    }

    /**
     * Obtiene una empresa por su CIF.
     *
     * @param cif El CIF de la empresa a obtener.
     * @return La empresa encontrada, o `null` si no existe.
     */
    public Empresa obtenerEmpresa(String cif) {
        return empresaDAO.getEmpresa(cif);
    }

    /**
     * Obtiene una lista de todas las empresas.
     *
     * @return Una lista con todas las empresas.
     */
    public ArrayList<Empresa> listarEmpresas() {
        return empresaDAO.getAllEmpresas();
    }

    /**
     * Actualiza una empresa existente.
     *
     * @param cif El CIF de la empresa a actualizar.
     * @param nombre El nuevo nombre de la empresa.
     * @return `true` si la empresa se actualizó correctamente, `false` en caso contrario.
     */
    public boolean actualizarEmpresa(String cif, String nombre) {
        Empresa empresa = new Empresa(cif, nombre);
        return empresaDAO.actualizarEmpresa(empresa);
    }

    /**
     * Elimina una empresa por su CIF.
     *
     * @param cif El CIF de la empresa a eliminar.
     * @return `true` si la empresa se eliminó correctamente, `false` en caso contrario.
     */
    public boolean eliminarEmpresa(String cif) {
        return empresaDAO.eliminarEmpresa(cif);
    }
}
