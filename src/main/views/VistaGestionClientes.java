package main.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaGestionClientes extends JFrame {

    private static final Color COLOR_BACKGROUND = new Color(255, 253, 235);
    private static final Color COLOR_CARD = new Color(255, 255, 255);
    private static final Color COLOR_PRIMARY = new Color(125, 170, 203);
    private static final Color COLOR_ACCENT = new Color(206, 38, 38);

    public JTextField nombreField;
    public JTextField telefonoField;
    public JTextField correoField;
    public JTextField direccionField;
    public JButton registrarButton;
    public JButton actualizarButton;
    public JButton eliminarButton;
    public JButton limpiarButton;
    public JTable tabla;
    public DefaultTableModel tableModel;

    public VistaGestionClientes() {

        setTitle("Gestión de Clientes - COB");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_BACKGROUND);

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(COLOR_PRIMARY);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 60));
        JLabel titleLabel = new JLabel("GESTIÓN DE CLIENTES");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(COLOR_BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();

        // 1. Panel de Formulario (Izquierda)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(COLOR_CARD);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_PRIMARY), "Datos del Cliente",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 14), COLOR_PRIMARY));

        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.fill = GridBagConstraints.HORIZONTAL;
        fgbc.insets = new Insets(10, 10, 10, 10);

        // Nombre
        fgbc.gridx = 0;
        fgbc.gridy = 0;
        formPanel.add(new JLabel("Nombre:"), fgbc);
        fgbc.gridx = 1;
        nombreField = new JTextField(20);
        formPanel.add(nombreField, fgbc);

        // Teléfono
        fgbc.gridx = 0;
        fgbc.gridy = 1;
        formPanel.add(new JLabel("Teléfono:"), fgbc);
        fgbc.gridx = 1;
        telefonoField = new JTextField(20);
        formPanel.add(telefonoField, fgbc);

        // Correo
        fgbc.gridx = 0;
        fgbc.gridy = 2;
        formPanel.add(new JLabel("Correo:"), fgbc);
        fgbc.gridx = 1;
        correoField = new JTextField(20);
        formPanel.add(correoField, fgbc);

        // Dirección
        fgbc.gridx = 0;
        fgbc.gridy = 3;
        formPanel.add(new JLabel("Dirección:"), fgbc);
        fgbc.gridx = 1;
        direccionField = new JTextField(20);
        formPanel.add(direccionField, fgbc);

        // Botones de acción
        fgbc.gridx = 0;
        fgbc.gridy = 4;
        fgbc.gridwidth = 1;
        registrarButton = new JButton("REGISTRAR");
        registrarButton.setBackground(COLOR_PRIMARY);
        registrarButton.setForeground(Color.WHITE);
        registrarButton.setFocusPainted(false);
        registrarButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        formPanel.add(registrarButton, fgbc);

        fgbc.gridx = 1;
        fgbc.gridy = 4;
        actualizarButton = new JButton("ACTUALIZAR");
        actualizarButton.setBackground(new Color(60, 170, 100));
        actualizarButton.setForeground(Color.WHITE);
        actualizarButton.setFocusPainted(false);
        actualizarButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        formPanel.add(actualizarButton, fgbc);

        fgbc.gridx = 0;
        fgbc.gridy = 5;
        eliminarButton = new JButton("ELIMINAR");
        eliminarButton.setBackground(COLOR_ACCENT);
        eliminarButton.setForeground(Color.WHITE);
        eliminarButton.setFocusPainted(false);
        eliminarButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        formPanel.add(eliminarButton, fgbc);

        fgbc.gridx = 1;
        fgbc.gridy = 5;
        limpiarButton = new JButton("LIMPIAR");
        limpiarButton.setBackground(new Color(150, 150, 150));
        limpiarButton.setForeground(Color.WHITE);
        limpiarButton.setFocusPainted(false);
        limpiarButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        formPanel.add(limpiarButton, fgbc);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.35;
        gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(formPanel, gbc);

        // 2. Panel de Tabla (Derecha)
        tableModel = new DefaultTableModel(new Object[] { "ID", "Nombre", "Teléfono", "Correo", "Dirección" }, 0);
        tabla = new JTable(tableModel);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(COLOR_PRIMARY), "Lista de Clientes",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 14), COLOR_PRIMARY));

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.65;
        gbc.insets = new Insets(0, 20, 0, 0);
        mainPanel.add(scrollPane, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }
}