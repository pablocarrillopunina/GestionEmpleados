package view;

import controller.EmpleadoController;
import controller.DepartamentoController;
import model.Empleado;
import model.Departamento;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

/**
 * La clase `EmpleadoView` representa la interfaz gráfica de usuario para la gestión de empleados.
 * Permite realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre los empleados
 * interactuando con `EmpleadoController` y `DepartamentoController`.
 */
public class EmpleadoView extends JFrame {

    private EmpleadoController empleadoController = new EmpleadoController();
    private DepartamentoController departamentoController = new DepartamentoController();

    private JTextField txtDni, txtNombre, txtEdad, txtEstado, txtCargo, txtSueldo;
    private JComboBox<String> comboDepartamento;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    /**
     * Constructor de la clase `EmpleadoView`.
     * Inicializa la interfaz gráfica, los componentes y los listeners de eventos.
     */
    public EmpleadoView() {

        setTitle("Gestión de Empleados");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // =============== FORMULARIO ===============
        JPanel panelForm = new JPanel(new GridLayout(7, 2, 10, 10));

        txtDni = new JTextField();
        txtNombre = new JTextField();
        txtEdad = new JTextField();
        txtEstado = new JTextField();
        txtCargo = new JTextField();
        txtSueldo = new JTextField();
        comboDepartamento = new JComboBox<>();

        panelForm.add(new JLabel("DNI:")); panelForm.add(txtDni);
        panelForm.add(new JLabel("Nombre:")); panelForm.add(txtNombre);
        panelForm.add(new JLabel("Edad:")); panelForm.add(txtEdad);
        panelForm.add(new JLabel("Estado:")); panelForm.add(txtEstado);
        panelForm.add(new JLabel("Cargo:")); panelForm.add(txtCargo);
        panelForm.add(new JLabel("Sueldo:")); panelForm.add(txtSueldo);
        panelForm.add(new JLabel("Departamento (ID):"));
        cargarDepartamentos();
        panelForm.add(comboDepartamento);

        add(panelForm, BorderLayout.NORTH);

        // =============== TABLA ===============
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("DNI");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Edad");
        modeloTabla.addColumn("Estado");
        modeloTabla.addColumn("Cargo");
        modeloTabla.addColumn("Sueldo");
        modeloTabla.addColumn("Departamento ID");

        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // =============== BOTONES ===============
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

        // =============== EVENTOS CRUD ===============

        // CREAR
        btnCrear.addActionListener(e -> {
            try {

                if (!validarCampos()) return;

                int edad = Integer.parseInt(txtEdad.getText().trim());
                double sueldo = Double.parseDouble(txtSueldo.getText().trim());
                String dep = comboDepartamento.getSelectedItem() != null ?
                        comboDepartamento.getSelectedItem().toString() : null;

                boolean ok = empleadoController.crearEmpleado(
                        txtDni.getText().trim(),
                        txtNombre.getText().trim(),
                        edad,
                        txtEstado.getText().trim(),
                        sueldo,
                        txtCargo.getText().trim(),
                        dep
                );

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Empleado creado correctamente ✔");
                    limpiarCampos();
                    listar();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al crear empleado");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Edad y Sueldo deben ser números válidos",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ACTUALIZAR
        btnActualizar.addActionListener(e -> {
            try {

                if (!validarCampos()) return;

                int edad = Integer.parseInt(txtEdad.getText().trim());
                double sueldo = Double.parseDouble(txtSueldo.getText().trim());
                String dep = comboDepartamento.getSelectedItem() != null ?
                        comboDepartamento.getSelectedItem().toString() : null;

                boolean ok = empleadoController.actualizarEmpleado(
                        txtDni.getText().trim(),
                        txtNombre.getText().trim(),
                        edad,
                        txtEstado.getText().trim(),
                        sueldo,
                        txtCargo.getText().trim(),
                        dep
                );

                if (ok) {
                    JOptionPane.showMessageDialog(this, "Empleado actualizado ✔");
                    limpiarCampos();
                    listar();
                } else {
                    JOptionPane.showMessageDialog(this, "❌ Error al actualizar empleado");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "⚠️ Edad y Sueldo deben ser números válidos",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ELIMINAR
        btnEliminar.addActionListener(e -> {
            if (txtDni.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Ingresa un DNI para eliminar");
                return;
            }

            if (empleadoController.eliminarEmpleado(txtDni.getText().trim())) {
                JOptionPane.showMessageDialog(this, "Empleado eliminado ✔");
                limpiarCampos();
                listar();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al eliminar empleado");
            }
        });

        // BUSCAR
        btnBuscar.addActionListener(e -> {
            if (txtDni.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠️ Ingresa un DNI para buscar");
                return;
            }

            Empleado emp = empleadoController.obtenerEmpleado(txtDni.getText().trim());

            if (emp != null) {
                txtNombre.setText(emp.getNombre());
                txtEdad.setText(String.valueOf(emp.getEdad()));
                txtEstado.setText(emp.getEstado());
                txtCargo.setText(emp.getCargo());
                txtSueldo.setText(String.valueOf(emp.getSueldo()));
                comboDepartamento.setSelectedItem(emp.getDepartamento().getId());
            } else {
                JOptionPane.showMessageDialog(this, "❌ Empleado no encontrado");
            }
        });

        // LISTAR
        btnListar.addActionListener(e -> listar());

        setVisible(true);
    }

    // ================================================================
    // MÉTODOS DE APOYO
    // ================================================================

    /**
     * Valida que los campos de texto obligatorios no estén vacíos.
     *
     * @return `true` si todos los campos obligatorios tienen contenido, `false` en caso contrario.
     */
    private boolean validarCampos() {

        if (txtDni.getText().trim().isEmpty() ||
                txtNombre.getText().trim().isEmpty() ||
                txtEdad.getText().trim().isEmpty() ||
                txtEstado.getText().trim().isEmpty() ||
                txtCargo.getText().trim().isEmpty() ||
                txtSueldo.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "⚠️ Todos los campos deben estar completos",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Carga los departamentos existentes en el `JComboBox` de departamentos.
     * Obtiene los departamentos del `DepartamentoController` y los añade al combo.
     */
    private void cargarDepartamentos() {
        comboDepartamento.removeAllItems();

        ArrayList<Departamento> deps = departamentoController.listarDepartamentos();

        for (Departamento d : deps) {
            comboDepartamento.addItem(d.getId());
        }
    }

    /**
     * Lista todos los empleados en la tabla.
     * Obtiene los empleados del `EmpleadoController` y actualiza el modelo de la tabla.
     */
    private void listar() {
        modeloTabla.setRowCount(0);
        ArrayList<Empleado> empleados = empleadoController.listarEmpleados();

        for (Empleado emp : empleados) {
            modeloTabla.addRow(new Object[]{
                    emp.getDni(),
                    emp.getNombre(),
                    emp.getEdad(),
                    emp.getEstado(),
                    emp.getCargo(),
                    emp.getSueldo(),
                    emp.getDepartamento().getId()
            });
        }
    }

    /**
     * Limpia los campos de texto del formulario.
     */
    private void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtEdad.setText("");
        txtEstado.setText("");
        txtCargo.setText("");
        txtSueldo.setText("");
    }
}
