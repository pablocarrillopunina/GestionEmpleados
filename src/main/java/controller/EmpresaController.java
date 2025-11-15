package controller;

import model.Empresa;
import model.dao.EmpresaDAO;
import java.util.ArrayList;

public class EmpresaController {

    private EmpresaDAO empresaDAO = new EmpresaDAO();

    public boolean crearEmpresa(String cif, String nombre) {
        Empresa empresa = new Empresa(cif, nombre);
        return empresaDAO.insertarEmpresa(empresa);
    }

    public Empresa obtenerEmpresa(String cif) {
        return empresaDAO.getEmpresa(cif);
    }

    public ArrayList<Empresa> listarEmpresas() {
        return empresaDAO.getAllEmpresas();
    }

    public boolean actualizarEmpresa(String cif, String nombre) {
        Empresa empresa = new Empresa(cif, nombre);
        return empresaDAO.actualizarEmpresa(empresa);
    }

    public boolean eliminarEmpresa(String cif) {
        return empresaDAO.eliminarEmpresa(cif);
    }
}
