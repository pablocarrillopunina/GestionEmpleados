package view;

import javax.swing.*;
import java.awt.*;

/**
 * La clase `VentanaPrincipal` es la ventana principal de la aplicación de gestión de empleados.
 * Proporciona acceso a las interfaces de gestión de empleados, departamentos y empresas.
 */
public class VentanaPrincipal extends JFrame {

    /**
     * Constructor de la clase `VentanaPrincipal`.
     * Inicializa la ventana principal, sus componentes y los listeners de eventos.
     */
    public VentanaPrincipal() {

        setTitle("Gestión de Empleados - Swing MVC");
        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Fondo oscuro elegante
        getContentPane().setBackground(new Color(30, 30, 30));

        // Panel con layout
        JPanel panel = new JPanel(new GridLayout(3, 1, 20, 20));
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Botones estilo oscuro
        JButton btnEmpleados = crearBotonOscuro("👤  Gestionar Empleados");
        JButton btnDepartamentos = crearBotonOscuro("🏢  Gestionar Departamentos");
        JButton btnEmpresas = crearBotonOscuro("💼  Gestionar Empresas");

        panel.add(btnEmpleados);
        panel.add(btnDepartamentos);
        panel.add(btnEmpresas);

        add(panel);

        // Acciones
        btnEmpleados.addActionListener(e -> new EmpleadoView().setVisible(true));
        btnDepartamentos.addActionListener(e -> new DepartamentoView().setVisible(true));
        btnEmpresas.addActionListener(e -> new EmpresaView().setVisible(true));

        setVisible(true);
    }

    // ======================================================
    //   BOTÓN PROFESIONAL MODO OSCURO - ESTILO MODERNO
    // ======================================================
    /**
     * Crea un botón con un estilo oscuro y moderno.
     *
     * @param texto El texto que se mostrará en el botón.
     * @return Un objeto `JButton` con el estilo aplicado.
     */
    private JButton crearBotonOscuro(String texto) {

        JButton btn = new JButton(texto);

        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btn.setBackground(new Color(50, 50, 50));
        btn.setForeground(new Color(230, 230, 230));

        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(90, 90, 90), 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        // Cursor tipo mano
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Efecto hover moderno
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(70, 70, 70));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(50, 50, 50));
            }
        });

        return btn;
    }
}
