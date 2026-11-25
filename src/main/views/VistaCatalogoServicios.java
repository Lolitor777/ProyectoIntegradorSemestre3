package main.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class VistaCatalogoServicios extends JFrame {
    // Componentes del Formulario
    public JTextField txtNombreServicio;
    public JTextField txtPrecio;
    public JTextField txtComision;
    public JButton btnGuardar;
    public JButton btnVolver;
    public JButton btnEliminar;
    public JButton btnEditar;
    public JButton btnDesactivarServicio;
    public JButton btnReactivarServicio;
    public JButton btnEliminarPermanentemente;
    public JButton btnCatalogoActivos;
    public JButton btnCatalogoInactivo;
    public JButton btnVerTodos;

    private static final Color COLOR_GRANATE = new Color(112, 12, 49);
    private static final Color COLOR_GRANATE_HOVER = new Color(137, 24, 62);
    private static final Color COLOR_AZUL = new Color(119, 157, 181);
    private static final Color COLOR_AZUL_HOVER = new Color(101, 140, 165);
    private static final Color COLOR_DORADO = new Color(190, 151, 83);
    private static final Color COLOR_DORADO_HOVER = new Color(160, 120, 60);
    private static final Color COLOR_CREMA = new Color(250, 245, 235);

    // Componentes de la Tabla
    public JTable tablaServicios;
    public DefaultTableModel modeloTabla;

    public VistaCatalogoServicios() {
        setTitle("Catálogo de Servicios y Tarifas");
        setSize(1100, 760);
        setMinimumSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setBackground(COLOR_CREMA);
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel lblTitulo = new JLabel("Catálogo de Servicios");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Configuración de Servicio"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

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

        // Botón Guardar (granate, estilo Login)
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        btnGuardar = createButton("Guardar Servicio", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        panelFormulario.add(btnGuardar, gbc);

        panelPrincipal.add(panelFormulario);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 20)));

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(Color.WHITE);
        panelTabla.setBorder(BorderFactory.createTitledBorder("Servicios Registrados"));

        String[] columnas = {"Nombre del Servicio", "Precio", "% Comisión"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaServicios = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaServicios);
        scrollPane.setPreferredSize(new Dimension(700, 150));

        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelFiltros.setBackground(Color.WHITE);
        btnCatalogoActivos = createButton("catalogo de activos", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnCatalogoInactivo = createButton("catalogo inactivo", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnVerTodos = createButton("Ver Todos", COLOR_DORADO, COLOR_DORADO_HOVER);
        panelFiltros.add(btnCatalogoActivos);
        panelFiltros.add(btnCatalogoInactivo);
        panelFiltros.add(btnVerTodos);

        JPanel panelAccionesTabla = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelAccionesTabla.setBackground(Color.WHITE);

        btnEditar = createButton("Editar Seleccionado", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnEliminar = createButton("Eliminar Seleccionado", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        btnDesactivarServicio = createButton("Desactivar Servicio", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        btnReactivarServicio = createButton("Reactivar Servicio", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnEliminarPermanentemente = createButton("Eliminar Permanentemente", COLOR_GRANATE, COLOR_GRANATE_HOVER);

        btnEliminar.setVisible(false);
        btnDesactivarServicio.setVisible(false);
        btnReactivarServicio.setVisible(false);
        btnEliminarPermanentemente.setVisible(false);

        panelAccionesTabla.add(btnEditar);
        panelAccionesTabla.add(btnEliminar);
        panelAccionesTabla.add(btnDesactivarServicio);
        panelAccionesTabla.add(btnReactivarServicio);
        panelAccionesTabla.add(btnEliminarPermanentemente);

        panelTabla.add(panelFiltros, BorderLayout.NORTH);
        panelTabla.add(panelAccionesTabla, BorderLayout.SOUTH);
        panelTabla.add(scrollPane, BorderLayout.CENTER);
        panelPrincipal.add(panelTabla);
        panelPrincipal.add(Box.createRigidArea(new Dimension(0, 10)));

        btnVolver = createButton("Volver", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        btnVolver.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelPrincipal.add(btnVolver);

        add(panelPrincipal);
        resaltarPestañaActiva(btnVerTodos, btnCatalogoActivos, btnCatalogoInactivo);
    }

    private JButton createButton(String text, Color color, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color hover = (Color) getClientProperty("hoverColor");
                g2.setColor(getModel().isRollover() && hover != null ? hover : getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 28, 28));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setBackground(color);
        button.putClientProperty("hoverColor", hoverColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    public void resaltarPestañaActiva(JButton botonActivo, JButton inactivo1, JButton inactivo2) {
        botonActivo.setBackground(COLOR_DORADO);
        inactivo1.setBackground(COLOR_AZUL);
        inactivo2.setBackground(COLOR_AZUL);
        botonActivo.repaint();
        inactivo1.repaint();
        inactivo2.repaint();
    }

    public void panelAccionesTablaRefresco() {
        revalidate();
        repaint();
    }
}

