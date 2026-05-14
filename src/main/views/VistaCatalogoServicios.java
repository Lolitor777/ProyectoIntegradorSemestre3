package main.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaCatalogoServicios extends JFrame {
    // Componentes del Formulario
    public JTextField txtNombreServicio;
    public JTextField txtPrecio;
    public JTextField txtComision;
    public JButton btnGuardar;
    public JButton btnVolver;
    public JButton btnEliminar;
    public JButton btnEditar;
    
    // Componentes de la Tabla
    public JTable tablaServicios;
    public DefaultTableModel modeloTabla;

    public VistaCatalogoServicios() {
        setTitle("Catálogo de Servicios y Tarifas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Principal con fondo claro
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setBackground(new Color(255, 255, 240)); // Color similar al prototipo
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        // Título Superior
        JLabel lblTitulo = new JLabel("Catálogo de Servicios");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- SECCIÓN: Configuración de Servicio ---
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Configuración de Servicio"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiquetas y Campos
        gbc.gridx = 0; gbc.gridy = 0;
        panelFormulario.add(new JLabel("Nombre del Servicio:"), gbc);
        gbc.gridx = 1;
        txtNombreServicio = new JTextField(20);
        panelFormulario.add(txtNombreServicio, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelFormulario.add(new JLabel("Precio / Tarifa:"), gbc);
        gbc.gridx = 1;
        txtPrecio = new JTextField(20);
        panelFormulario.add(txtPrecio, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelFormulario.add(new JLabel("% Comisión del Estilista:"), gbc);
        gbc.gridx = 1;
        txtComision = new JTextField(20);
        panelFormulario.add(txtComision, gbc);

        // Botón Guardar (Color Guinda/Rojizo según imagen)
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        btnGuardar = new JButton("Guardar Servicio");
        btnGuardar.setBackground(new Color(128, 0, 0));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        panelFormulario.add(btnGuardar, gbc);

        panelPrincipal.add(panelFormulario);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- SECCIÓN: Servicios Registrados (Tabla) ---
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(Color.WHITE);
        panelTabla.setBorder(BorderFactory.createTitledBorder("Servicios Registrados"));

        String[] columnas = {"Nombre del Servicio", "Precio", "% Comisión"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaServicios = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaServicios);
        scrollPane.setPreferredSize(new Dimension(700, 150));

        JPanel panelAccionesTabla = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAccionesTabla.setBackground(Color.WHITE);

        btnEditar = new JButton("Editar Seleccionado");
        btnEliminar = new JButton("Eliminar Seleccionado");

        btnEditar.setBackground(new Color(125, 170, 203)); 
        btnEliminar.setBackground(new Color(206, 38, 38));
        btnEditar.setForeground(Color.WHITE);
        btnEliminar.setForeground(Color.WHITE);

        panelAccionesTabla.add(btnEditar);
        panelAccionesTabla.add(btnEliminar);

        panelTabla.add(panelAccionesTabla, BorderLayout.SOUTH);
        
        panelTabla.add(scrollPane, BorderLayout.CENTER);
        panelPrincipal.add(panelTabla);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));

        // Botón Volver
        btnVolver = new JButton("Volver");
        btnVolver.setBackground(new Color(128, 0, 0));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(btnVolver);

        add(panelPrincipal);
    }
}