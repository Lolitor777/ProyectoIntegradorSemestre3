package main.views;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class VistaGenerarServicio extends JFrame {
    // Componentes del Cliente
    public JTextField txtNombreCliente, txtTelefono, txtCorreo, txtDireccion;
    public JCheckBox chkTratamientoDatos;
    public JButton btnRegistrarCliente;

    // Componentes de Selección
    public JComboBox<String> cbAsesores, cbServicios, cbInsumos;
    public JTextField txtCantidadInsumo;
    public JButton btnAñadirServicio, btnAñadirInsumo;
    public JComboBox<String> cbMetodosPago;

    // Recuadro y Botones Finales
    public JTextArea txtAreaDetalle;
    public JButton btnFinalizarServicio, btnLimpiar;

    public VistaGenerarServicio() {
        setTitle("Generar Nuevo Servicio - Sistema Gestión Peluquería");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Colores consistentes con tu DashboardView
        Color colorFondo = new Color(255, 253, 235);
        Color colorAzul = new Color(125, 170, 203);
        Color colorBeige = new Color(232, 219, 179);
        Color colorRojo = new Color(206, 38, 38);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(colorFondo);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // --- PANEL IZQUIERDO: REGISTRO CLIENTE ---
        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setPreferredSize(new Dimension(380, 0));
        panelIzquierdo.setBackground(Color.WHITE);
        panelIzquierdo.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorAzul), "1. REGISTRO DE CLIENTE",
                TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 14), colorAzul));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 15, 12, 15);
        gbc.fill = GridBagConstraints.NONE; // IMPORTANTE: No expandir
        gbc.anchor = GridBagConstraints.WEST;

        // Definimos un tamaño estándar para los inputs del cliente
        Dimension dimInput = new Dimension(220, 30);

        txtNombreCliente = new JTextField();
        txtNombreCliente.setPreferredSize(dimInput);
        txtTelefono = new JTextField();
        txtTelefono.setPreferredSize(dimInput);
        txtCorreo = new JTextField();
        txtCorreo.setPreferredSize(dimInput);
        txtDireccion = new JTextField();
        txtDireccion.setPreferredSize(dimInput);

        agregarCampo(panelIzquierdo, "Nombre:", txtNombreCliente, gbc, 0);
        agregarCampo(panelIzquierdo, "Teléfono:", txtTelefono, gbc, 1);
        agregarCampo(panelIzquierdo, "Correo:", txtCorreo, gbc, 2);
        agregarCampo(panelIzquierdo, "Dirección:", txtDireccion, gbc, 3);

        btnRegistrarCliente = new JButton("Validar / Registrar Cliente");
        btnRegistrarCliente.setPreferredSize(new Dimension(220, 40));
        btnRegistrarCliente.setBackground(colorAzul);
        btnRegistrarCliente.setForeground(Color.WHITE);
        btnRegistrarCliente.setFocusPainted(false);

        chkTratamientoDatos = new JCheckBox("Tratamiento de datos personales");
        chkTratamientoDatos.setSelected(true);
        chkTratamientoDatos.setBackground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelIzquierdo.add(chkTratamientoDatos, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panelIzquierdo.add(btnRegistrarCliente, gbc);

        // --- PANEL DERECHO: DETALLE ---
        JPanel panelDerecho = new JPanel(new BorderLayout(10, 10));
        panelDerecho.setOpaque(false);

        // Subpanel Superior: Selección
        JPanel panelSeleccion = new JPanel(new GridBagLayout());
        panelSeleccion.setBackground(Color.WHITE);
        panelSeleccion.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbcS = new GridBagConstraints();
        gbcS.insets = new Insets(8, 10, 8, 10);
        gbcS.anchor = GridBagConstraints.WEST;

        // Asesor
        gbcS.gridx = 0;
        gbcS.gridy = 0;
        panelSeleccion.add(new JLabel("Asesor:"), gbcS);
        cbAsesores = new JComboBox<>();
        cbAsesores.setPreferredSize(new Dimension(350, 30));
        gbcS.gridx = 1;
        gbcS.gridwidth = 2;
        panelSeleccion.add(cbAsesores, gbcS);

        // Servicio
        gbcS.gridx = 0;
        gbcS.gridy = 1;
        gbcS.gridwidth = 1;
        panelSeleccion.add(new JLabel("Servicio:"), gbcS);
        cbServicios = new JComboBox<>();
        cbServicios.setPreferredSize(new Dimension(200, 30));
        gbcS.gridx = 1;
        panelSeleccion.add(cbServicios, gbcS);
        btnAñadirServicio = new JButton("Añadir");
        btnAñadirServicio.setBackground(colorBeige);
        gbcS.gridx = 2;
        panelSeleccion.add(btnAñadirServicio, gbcS);

        // Insumo
        gbcS.gridx = 0;
        gbcS.gridy = 2;
        panelSeleccion.add(new JLabel("Insumo:"), gbcS);

        cbInsumos = new JComboBox<>();
        cbInsumos.setPreferredSize(new Dimension(200, 30));
        gbcS.gridx = 1;
        panelSeleccion.add(cbInsumos, gbcS);

        // El botón y cantidad se quedan en la fila 3
        JPanel pnlCant = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        pnlCant.setOpaque(false);
        txtCantidadInsumo = new JTextField("1", 3);
        btnAñadirInsumo = new JButton("Añadir Insumo");
        btnAñadirInsumo.setBackground(colorBeige);
        pnlCant.add(new JLabel("Cant:"));
        pnlCant.add(txtCantidadInsumo);
        pnlCant.add(btnAñadirInsumo);
        gbcS.gridx = 1;
        gbcS.gridy = 3; // Movido a la columna 1, fila 3
        gbcS.gridwidth = 2;
        panelSeleccion.add(pnlCant, gbcS);

        // --- SECCIÓN PAGO (Fila 4) ---
        gbcS.gridx = 0;
        gbcS.gridy = 4; // NUEVA FILA
        gbcS.gridwidth = 1;
        panelSeleccion.add(new JLabel("Pago:"), gbcS);

        cbMetodosPago = new JComboBox<>();
        cbMetodosPago.setPreferredSize(new Dimension(350, 30));
        gbcS.gridx = 1;
        gbcS.gridwidth = 2;
        panelSeleccion.add(cbMetodosPago, gbcS);

        // Recuadro (Ticket)
        txtAreaDetalle = new JTextArea();
        txtAreaDetalle.setEditable(false);
        txtAreaDetalle.setFont(new Font("Monospaced", Font.BOLD, 13));
        txtAreaDetalle.setBackground(new Color(250, 250, 250));
        JScrollPane scroll = new JScrollPane(txtAreaDetalle);
        scroll.setBorder(BorderFactory.createTitledBorder("Visualización de Facturación"));

        // Botones Finales
        JPanel panelFinal = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFinal.setOpaque(false);
        btnLimpiar = new JButton("Limpiar Todo");
        btnFinalizarServicio = new JButton("GENERAR FACTURA FINAL");
        btnFinalizarServicio.setPreferredSize(new Dimension(220, 45));
        btnFinalizarServicio.setBackground(colorRojo);
        btnFinalizarServicio.setForeground(Color.WHITE);
        btnFinalizarServicio.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelFinal.add(btnLimpiar);
        panelFinal.add(btnFinalizarServicio);

        panelDerecho.add(panelSeleccion, BorderLayout.NORTH);
        panelDerecho.add(scroll, BorderLayout.CENTER);
        panelDerecho.add(panelFinal, BorderLayout.SOUTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelIzquierdo, panelDerecho);
        split.setDividerSize(5);
        split.setDividerLocation(380);

        mainPanel.add(split, BorderLayout.CENTER);
        setContentPane(mainPanel);
    }

    private void agregarCampo(JPanel p, String label, JTextField tf, GridBagConstraints gbc, int y) {
        gbc.gridx = 0;
        gbc.gridy = y;
        gbc.anchor = GridBagConstraints.EAST;
        p.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        p.add(tf, gbc);
    }
}