package controller;

import model.Departamento;
import model.Empresa;
import model.dao.DepartamentoDAO;
import model.dao.EmpresaDAO;

import java.util.ArrayList;

public class DepartamentoController {

    private DepartamentoDAO departamentoDAO = new DepartamentoDAO();
    private EmpresaDAO empresaDAO = new EmpresaDAO();

    public boolean crearDepartamento(String id, String nombre, String localizacion, String empresaCif) {

        Empresa empresa = null;

        if (empresaCif != null && !empresaCif.isEmpty()) {
            empresa = empresaDAO.getEmpresa(empresaCif);
        }

        Departamento dep = new Departamento(id, nombre, localizacion, empresa);

        return departamentoDAO.insertarDepartamento(dep);
    }

    public Departamento obtenerDepartamento(String id) {
        return departamentoDAO.getDepartamento(id);
    }

    public ArrayList<Departamento> listarDepartamentos() {
        return departamentoDAO.getAllDepartamentos();
    }

    public boolean actualizarDepartamento(String id, String nombre, String localizacion, String empresaCif) {

        Empresa empresa = null;

        if (empresaCif != null && !empresaCif.isEmpty()) {
            empresa = empresaDAO.getEmpresa(empresaCif);
        }

        Departamento dep = new Departamento(id, nombre, localizacion, empresa);

        return departamentoDAO.actualizarDepartamento(dep);
    }

    public boolean eliminarDepartamento(String id) {
        return departamentoDAO.eliminarDepartamento(id);
    }
}
