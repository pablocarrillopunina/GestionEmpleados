package view;

import controller.EmpresaController;
import model.Empresa;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * La clase `EmpresaView` representa la interfaz gráfica de usuario para la gestión de empresas.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre las empresas
 * interactuando con `EmpresaController`.
 */
public class EmpresaView extends JFrame {

    private EmpresaController empresaController = new EmpresaController();

    private JTextField txtCif, txtNombre;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    /**
     * Constructor de la clase `EmpresaView`.
     * Inicializa la interfaz gráfica, los componentes y los listeners de eventos.
     */
    public EmpresaView() {

        setTitle("Gestión de Empresas");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ============================
        // FORMULARIO
        // ============================
        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));

        txtCif = new JTextField();
        txtNombre = new JTextField();

        panelForm.add(new JLabel("CIF:")); panelForm.add(txtCif);
        panelForm.add(new JLabel("Nombre:")); panelForm.add(txtNombre);

        add(panelForm, BorderLayout.NORTH);

        // ============================
        // TABLA
        // ============================
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("CIF");
        modeloTabla.addColumn("Nombre");

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // ============================
        // BOTONES
        // ============================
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

        // ============================
        // EVENTOS CRUD
        // ============================

        // CREAR
        btnCrear.addActionListener(e -> {
            try {
                if (!validarCampos()) return;

                boolean ok = empresaController.crearEmpresa(
                        txtCif.getText().trim(),
                        txtNombre.getText().trim()
                );

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Empresa creada ✔");
                    limpiarCampos();
                    listar();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al crear empresa");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ Error inesperado al crear la empresa");
            }
        });

        // ACTUALIZAR
        btnActualizar.addActionListener(e -> {
            try {
                if (!validarCampos()) return;

                String cif = txtCif.getText().trim();

                Empresa empresa = empresaController.obtenerEmpresa(cif);
                if (empresa == null) {
                    JOptionPane.showMessageDialog(this, "⚠️ La empresa no existe");
                    return;
                }

                boolean ok = empresaController.actualizarEmpresa(
                        cif,
                        txtNombre.getText().trim()
                );

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Empresa actualizada ✔");
                    limpiarCampos();
                    listar();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al actualizar");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ Error inesperado al actualizar empresa");
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {
            try {
                if (txtCif.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "⚠️ Ingresa un CIF para eliminar");
                    return;
                }

                if (empresaController.eliminarEmpresa(txtCif.getText().trim())) {
                    JOptionPane.showMessageDialog(this, "Empresa eliminada ✔");
                    limpiarCampos();
                    listar();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al eliminar empresa");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ Error inesperado al eliminar empresa");
            }
        });

        // BUSCAR
        btnBuscar.addActionListener(e -> {
            try {
                if (txtCif.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "⚠️ Ingresa un CIF para buscar");
                    return;
                }

                Empresa empresa = empresaController.obtenerEmpresa(txtCif.getText().trim());

                if (empresa != null) {
                    txtNombre.setText(empresa.getNombre());
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Empresa no encontrada");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "⚠️ Error inesperado al buscar empresa");
            }
        });

        // LISTAR
        btnListar.addActionListener(e -> listar());

        setVisible(true);
    }


    // ============================
    // MÉTODOS AUXILIARES
    // ============================

    /**
     * Valida que los campos de texto obligatorios no estén vacíos.
     *
     * @return `true` si todos los campos obligatorios tienen contenido, `false` en caso contrario.
     */
    private boolean validarCampos() {
        if (txtCif.getText().trim().isEmpty() ||
                txtNombre.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "⚠️ Todos los campos deben estar completos",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Lista todas las empresas en la tabla.
     * Obtiene las empresas del `EmpresaController` y actualiza el modelo de la tabla.
     */
    private void listar() {
        modeloTabla.setRowCount(0);

        ArrayList<Empresa> empresas = empresaController.listarEmpresas();

        for (Empresa emp : empresas) {
            modeloTabla.addRow(new Object[]{
                    emp.getCif(),
                    emp.getNombre()
            });
        }
    }

    /**
     * Limpia los campos de texto del formulario.
     */
    private void limpiarCampos() {
        txtCif.setText("");
        txtNombre.setText("");
    }
}
