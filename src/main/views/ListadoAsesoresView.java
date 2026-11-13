package main.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListadoAsesoresView extends JDialog {
    public JTable tablaAsesores;
    public DefaultTableModel modelo;
    public JButton btnEliminar, btnGuardar;
    
    // Formulario
    public JTextField txtNombre, txtTelefono, txtCorreo, txtDireccion;
    public JComboBox<String> cbCargo;
    private int idAsesorSeleccionado = -1;

    public ListadoAsesoresView(Frame parent) {
        super(parent, "Gestión de Asesores", true);
        setSize(900, 550);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(251, 249, 241));

        // Título
        JLabel lblTitulo = new JLabel("Personal Registrado", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Panel principal con splitter (Tabla | Formulario)
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();

        // --- TABLA (Izquierda) ---
        JPanel tablaPanel = new JPanel(new BorderLayout());
        tablaPanel.setOpaque(false);
        tablaPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(206, 38, 38)), "Lista de Asesores",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 14), new Color(206, 38, 38)));

        String[] columnas = {"ID", "Nombre", "Teléfono", "Correo", "Dirección", "Rol"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaAsesores = new JTable(modelo);
        tablaAsesores.setRowHeight(25);
        tablaAsesores.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaPanel.add(new JScrollPane(tablaAsesores), BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.55;
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.add(tablaPanel, gbc);

        // --- FORMULARIO (Derecha) ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(125, 170, 203)), "Datos del Asesor",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new Font("SansSerif", Font.BOLD, 14), new Color(125, 170, 203)));

        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.fill = GridBagConstraints.HORIZONTAL;
        fgbc.insets = new Insets(8, 10, 8, 10);
        fgbc.anchor = GridBagConstraints.WEST;

        // Nombre
        fgbc.gridx = 0; fgbc.gridy = 0;
        formPanel.add(new JLabel("Nombre:"), fgbc);
        fgbc.gridx = 1;
        txtNombre = new JTextField(20);
        formPanel.add(txtNombre, fgbc);

        // Teléfono
        fgbc.gridx = 0; fgbc.gridy = 1;
        formPanel.add(new JLabel("Teléfono:"), fgbc);
        fgbc.gridx = 1;
        txtTelefono = new JTextField(20);
        formPanel.add(txtTelefono, fgbc);

        // Correo
        fgbc.gridx = 0; fgbc.gridy = 2;
        formPanel.add(new JLabel("Correo:"), fgbc);
        fgbc.gridx = 1;
        txtCorreo = new JTextField(20);
        formPanel.add(txtCorreo, fgbc);

        // Dirección
        fgbc.gridx = 0; fgbc.gridy = 3;
        formPanel.add(new JLabel("Dirección:"), fgbc);
        fgbc.gridx = 1;
        txtDireccion = new JTextField(20);
        formPanel.add(txtDireccion, fgbc);

        // Cargo/Rol
        fgbc.gridx = 0; fgbc.gridy = 4;
        formPanel.add(new JLabel("Cargo:"), fgbc);
        fgbc.gridx = 1;
        cbCargo = new JComboBox<>();
        cbCargo.setPreferredSize(new Dimension(200, 30));
        formPanel.add(cbCargo, fgbc);

        // Botón Guardar (cambia entre NUEVO / ACTUALIZAR)
        fgbc.gridx = 0; fgbc.gridy = 5;
        fgbc.gridwidth = 2;
        fgbc.anchor = GridBagConstraints.CENTER;
        fgbc.insets = new Insets(20, 10, 10, 10);
        btnGuardar = new JButton("NUEVO ASESOR");
        btnGuardar.setBackground(new Color(125, 170, 203));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnGuardar.setPreferredSize(new Dimension(200, 40));
        formPanel.add(btnGuardar, fgbc);

        // Botón Limpiar (pequeño)
        fgbc.gridx = 0; fgbc.gridy = 6;
        fgbc.gridwidth = 2;
        fgbc.insets = new Insets(5, 10, 10, 10);
        JButton btnLimpiar = new JButton("LIMPIAR FORMULARIO");
        btnLimpiar.setBackground(new Color(150, 150, 150));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.setFont(new Font("SansSerif", Font.BOLD, 11));
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        formPanel.add(btnLimpiar, fgbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.45;
        gbc.insets = new Insets(0, 20, 0, 0);
        gbc.fill = GridBagConstraints.BOTH;
        centerPanel.add(formPanel, gbc);

        add(centerPanel, BorderLayout.CENTER);

        // Panel inferior - Eliminar
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBackground(new Color(251, 249, 241));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        btnEliminar = new JButton("ELIMINAR SELECCIONADO");
        btnEliminar.setBackground(new Color(206, 38, 38));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.setFont(new Font("SansSerif", Font.BOLD, 12));
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        setLocationRelativeTo(parent);
    }

    public int getIdAsesorSeleccionado() {
        return idAsesorSeleccionado;
    }

    public void setIdAsesorSeleccionado(int id) {
        this.idAsesorSeleccionado = id;
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        cbCargo.setSelectedIndex(-1);
        tablaAsesores.clearSelection();
        idAsesorSeleccionado = -1;
        actualizarBotonGuardar();
    }

    public void actualizarBotonGuardar() {
        boolean haySeleccion = tablaAsesores.getSelectedRow() != -1;
        btnGuardar.setText(haySeleccion ? "ACTUALIZAR ASESOR" : "NUEVO ASESOR");
        btnGuardar.setBackground(haySeleccion ? new Color(60, 170, 100) : new Color(125, 170, 203));
    }

    public void cargarDatosEnFormulario(int fila) {
        if (fila >= 0) {
            idAsesorSeleccionado = (int) tablaAsesores.getValueAt(fila, 0);
            txtNombre.setText((String) tablaAsesores.getValueAt(fila, 1));
            txtTelefono.setText((String) tablaAsesores.getValueAt(fila, 2));
            txtCorreo.setText((String) tablaAsesores.getValueAt(fila, 3));
            txtDireccion.setText((String) tablaAsesores.getValueAt(fila, 4));
            cbCargo.setSelectedItem((String) tablaAsesores.getValueAt(fila, 5));
            actualizarBotonGuardar();
        }
    }
}