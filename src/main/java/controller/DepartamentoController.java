package controller;

import model.Departamento;
import model.Empresa;
import model.dao.DepartamentoDAO;
import model.dao.EmpresaDAO;

import java.util.ArrayList;

/**
 * La clase `DepartamentoController` actúa como intermediario entre la vista y el modelo (DAO)
 * para la gestión de departamentos.
 */
public class DepartamentoController {

    private DepartamentoDAO departamentoDAO = new DepartamentoDAO();
    private EmpresaDAO empresaDAO = new EmpresaDAO();

    /**
     * Crea un nuevo departamento.
     *
     * @param id El ID del departamento.
     * @param nombre El nombre del departamento.
     * @param localizacion La localización del departamento.
     * @param empresaCif El CIF de la empresa a la que pertenece el departamento.
     * @return `true` si el departamento se creó correctamente, `false` en caso contrario.
     */
    public boolean crearDepartamento(String id, String nombre, String localizacion, String empresaCif) {

        Empresa empresa = null;

        if (empresaCif != null && !empresaCif.isEmpty()) {
            empresa = empresaDAO.getEmpresa(empresaCif);
        }

        Departamento dep = new Departamento(id, nombre, localizacion, empresa);

        return departamentoDAO.insertarDepartamento(dep);
    }

    /**
     * Obtiene un departamento por su ID.
     *
     * @param id El ID del departamento a obtener.
     * @return El departamento encontrado, o `null` si no existe.
     */
    public Departamento obtenerDepartamento(String id) {
        return departamentoDAO.getDepartamento(id);
    }

    /**
     * Obtiene una lista de todos los departamentos.
     *
     * @return Una lista con todos los departamentos.
     */
    public ArrayList<Departamento> listarDepartamentos() {
        return departamentoDAO.getAllDepartamentos();
    }

    /**
     * Actualiza un departamento existente.
     *
     * @param id El ID del departamento a actualizar.
     * @param nombre El nuevo nombre del departamento.
     * @param localizacion La nueva localización del departamento.
     * @param empresaCif El nuevo CIF de la empresa a la que pertenece el departamento.
     * @return `true` si el departamento se actualizó correctamente, `false` en caso contrario.
     */
    public boolean actualizarDepartamento(String id, String nombre, String localizacion, String empresaCif) {

        Empresa empresa = null;

        if (empresaCif != null && !empresaCif.isEmpty()) {
            empresa = empresaDAO.getEmpresa(empresaCif);
        }

        Departamento dep = new Departamento(id, nombre, localizacion, empresa);

        return departamentoDAO.actualizarDepartamento(dep);
    }

    /**
     * Elimina un departamento por su ID.
     *
     * @param id El ID del departamento a eliminar.
     * @return `true` si el departamento se eliminó correctamente, `false` en caso contrario.
     */
    public boolean eliminarDepartamento(String id) {
        return departamentoDAO.eliminarDepartamento(id);
    }
}
