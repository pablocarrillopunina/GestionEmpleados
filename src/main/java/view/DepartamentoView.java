package view;

import controller.DepartamentoController;
import controller.EmpresaController;
import model.Departamento;
import model.Empresa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * La clase `DepartamentoView` representa la interfaz gráfica de usuario para la gestión de departamentos.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre los departamentos
 * interactuando con `DepartamentoController` y `EmpresaController`.
 */
public class DepartamentoView extends JFrame {

    private DepartamentoController departamentoController = new DepartamentoController();
    private EmpresaController empresaController = new EmpresaController();

    private JTextField txtId, txtNombre, txtLocalizacion;
    private JComboBox<String> comboEmpresa;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    /**
     * Constructor de la clase `DepartamentoView`.
     * Inicializa la interfaz gráfica, los componentes y los listeners de eventos.
     */
    public DepartamentoView() {

        setTitle("Gestión de Departamentos");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ================================
        // PANEL SUPERIOR - FORMULARIO
        // ================================
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 10, 10));

        txtId = new JTextField();
        txtNombre = new JTextField();
        txtLocalizacion = new JTextField();
        comboEmpresa = new JComboBox<>();

        panelForm.add(new JLabel("ID:")); panelForm.add(txtId);
        panelForm.add(new JLabel("Nombre:")); panelForm.add(txtNombre);
        panelForm.add(new JLabel("Localización:")); panelForm.add(txtLocalizacion);
        panelForm.add(new JLabel("Empresa (CIF):"));
        cargarEmpresas();
        panelForm.add(comboEmpresa);

        add(panelForm, BorderLayout.NORTH);

        // ================================
        // TABLA
        // ================================
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Localización");
        modeloTabla.addColumn("Empresa CIF");

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ================================
        // BOTONES CRUD
        // ================================
        JPanel panelBotones = new JPanel(new GridLayout(1, 5, 10, 10));

        JButton btnCrear = new JButton("Crear");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnListar = new JButton("Listar");

        panelBotones.add(btnCrear);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnListar);

        add(panelBotones, BorderLayout.SOUTH);

        // ================================
        // EVENTOS CRUD
        // ================================

        // CREAR
        btnCrear.addActionListener(e -> {
            if (!validarCampos()) return;

            boolean ok = departamentoController.crearDepartamento(
                    txtId.getText().trim(),
                    txtNombre.getText().trim(),
                    txtLocalizacion.getText().trim(),
                    comboEmpresa.getSelectedItem() != null ? comboEmpresa.getSelectedItem().toString() : null
            );

            if (ok) {
                JOptionPane.showMessageDialog(this, "Departamento creado ✔");
                limpiarCampos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al crear departamento");
            }
        });

        // ACTUALIZAR
        btnActualizar.addActionListener(e -> {
            if (!validarCampos()) return;

            boolean ok = departamentoController.actualizarDepartamento(
                    txtId.getText().trim(),
                    txtNombre.getText().trim(),
                    txtLocalizacion.getText().trim(),
                    comboEmpresa.getSelectedItem() != null ? comboEmpresa.getSelectedItem().toString() : null
            );

            if (ok) {
                JOptionPane.showMessageDialog(this, "Departamento actualizado ✔");
                limpiarCampos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al actualizar");
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Ingresa un ID para eliminar");
                return;
            }

            if (departamentoController.eliminarDepartamento(txtId.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Departamento eliminado ✔");
                limpiarCampos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al eliminar departamento");
            }
        });

        // BUSCAR
        btnBuscar.addActionListener(e -> {
            if (txtId.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Ingresa un ID para buscar");
                return;
            }

            try {
                Departamento dep = departamentoController.obtenerDepartamento(txtId.getText().trim());

                if (dep != null) {
                    txtNombre.setText(dep.getNombre());
                    txtLocalizacion.setText(dep.getLocalizacion());
                    comboEmpresa.setSelectedItem(dep.getEmpresa() != null ? dep.getEmpresa().getCif() : null);
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Departamento no encontrado");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Error al buscar departamento");
            }
        });

        // LISTAR
        btnListar.addActionListener(e -> listar());

        setVisible(true);
    }

    // ================================
    // MÉTODOS AUXILIARES
    // ================================

    /**
     * Valida que los campos de texto obligatorios no estén vacíos.
     *
     * @return `true` si todos los campos obligatorios tienen contenido, `false` en caso contrario.
     */
    private boolean validarCampos() {
        if (txtId.getText().trim().isEmpty() ||
                txtNombre.getText().trim().isEmpty() ||
                txtLocalizacion.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "⚠️ Todos los campos deben estar completos",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Carga las empresas existentes en el `JComboBox` de empresas.
     * Obtiene las empresas del `EmpresaController` y las añade al combo.
     */
    private void cargarEmpresas() {
        comboEmpresa.removeAllItems();
        ArrayList<Empresa> empresas = empresaController.listarEmpresas();

        for (Empresa emp : empresas) {
            comboEmpresa.addItem(emp.getCif());
        }
    }

    /**
     * Lista todos los departamentos en la tabla.
     * Obtiene los departamentos del `DepartamentoController` y actualiza el modelo de la tabla.
     */
    private void listar() {
        modeloTabla.setRowCount(0);

        ArrayList<Departamento> deps = departamentoController.listarDepartamentos();

        for (Departamento d : deps) {
            modeloTabla.addRow(new Object[]{
                    d.getId(),
                    d.getNombre(),
                    d.getLocalizacion(),
                    (d.getEmpresa() != null ? d.getEmpresa().getCif() : "SIN EMPRESA")
            });
        }
    }

    /**
     * Limpia los campos de texto del formulario.
     */
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtLocalizacion.setText("");
    }
}
