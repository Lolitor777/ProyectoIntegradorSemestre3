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
    private static final Color COLOR_TARJETA = new Color(255, 253, 248);
    private static final Color COLOR_TEXTO = new Color(78, 64, 67);
    private static final Color COLOR_BORDE = new Color(226, 211, 183);
 
    public JTable tablaServicios;
    public DefaultTableModel modeloTabla;
 
    public VistaCatalogoServicios() {
        setTitle("Catálogo de Servicios y Tarifas");
        setSize(1100, 900);
        setMinimumSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
 
        JPanel panelPrincipal = new JPanel(new BorderLayout(18, 18));
        panelPrincipal.setBackground(COLOR_CREMA);
        panelPrincipal.setBorder(new EmptyBorder(28, 36, 24, 36));
        setContentPane(panelPrincipal);
 
        panelPrincipal.add(createHeader(), BorderLayout.NORTH);
        panelPrincipal.add(createContent(), BorderLayout.CENTER);
 
        JPanel panelPie = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelPie.setOpaque(false);
        btnVolver = createButton("Volver", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        panelPie.add(btnVolver);
        panelPrincipal.add(panelPie, BorderLayout.SOUTH);
 
        resaltarPestañaActiva(btnVerTodos, btnCatalogoActivos, btnCatalogoInactivo);
    }
 
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
 
        JLabel lblTitulo = new JLabel("Catálogo de Servicios");
        lblTitulo.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        lblTitulo.setForeground(COLOR_GRANATE);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        JLabel lblSubtitulo = new JLabel("Administra servicios, tarifas y comisiones");
        lblSubtitulo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        lblSubtitulo.setForeground(COLOR_TEXTO);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        header.add(lblTitulo);
        header.add(Box.createVerticalStrut(4));
        header.add(lblSubtitulo);
        return header;
    }
 
    private JPanel createContent() {
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 16, 0);
        JPanel formCard = createFormCard();
        formCard.setMaximumSize(new Dimension(860, Integer.MAX_VALUE));
        content.add(formCard, gbc);
 
        gbc.gridy = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);
        JPanel tableCard = createTableCard();
        content.add(tableCard, gbc);
        return content;
    }
 
    private JPanel createFormCard() {
        JPanel formCard = createCard(new GridBagLayout());
 
        JLabel lblSeccion = createSectionTitle("Configuración de Servicio");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 12, 0);
        formCard.add(lblSeccion, gbc);
 
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 0, 5, 18);
        formCard.add(createFieldLabel("Nombre del Servicio:"), gbc);
 
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 0);
        txtNombreServicio = createTextField();
        formCard.add(txtNombreServicio, gbc);
 
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 0, 5, 18);
        formCard.add(createFieldLabel("Precio / Tarifa:"), gbc);
 
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 0);
        txtPrecio = createTextField();
        formCard.add(txtPrecio, gbc);
 
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(5, 0, 5, 18);
        formCard.add(createFieldLabel("% Comisión del Estilista:"), gbc);
 
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 0, 5, 0);
        txtComision = createTextField();
        formCard.add(txtComision, gbc);
 
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(12, 0, 0, 0);
        btnGuardar = createButton("Guardar Servicio", COLOR_GRANATE, COLOR_GRANATE_HOVER);
        formCard.add(btnGuardar, gbc);
        return formCard;
    }
 
    private JPanel createTableCard() {
        JPanel tableCard = createCard(new BorderLayout(0, 12));
 
        JLabel lblSeccion = createSectionTitle("Servicios Registrados");
 
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panelFiltros.setOpaque(false);
        btnCatalogoActivos = createButton("Catálogo de activos", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnCatalogoInactivo = createButton("Catálogo inactivo", COLOR_AZUL, COLOR_AZUL_HOVER);
        btnVerTodos = createButton("Ver todos", COLOR_DORADO, COLOR_DORADO_HOVER);
        panelFiltros.add(btnCatalogoActivos);
        panelFiltros.add(btnCatalogoInactivo);
        panelFiltros.add(btnVerTodos);
 
        JPanel encabezadoTabla = new JPanel();
        encabezadoTabla.setOpaque(false);
        encabezadoTabla.setLayout(new BoxLayout(encabezadoTabla, BoxLayout.Y_AXIS));
        lblSeccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelFiltros.setAlignmentX(Component.CENTER_ALIGNMENT);
        encabezadoTabla.add(lblSeccion);
        encabezadoTabla.add(Box.createVerticalStrut(12));
        encabezadoTabla.add(panelFiltros);
        tableCard.add(encabezadoTabla, BorderLayout.NORTH);
 
        String[] columnas = {"Nombre del Servicio", "Precio", "% Comisión"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaServicios = new JTable(modeloTabla);
        styleTable(tablaServicios);
        tablaServicios.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tablaServicios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaServicios.getColumnModel().getColumn(0).setPreferredWidth(500);
        tablaServicios.getColumnModel().getColumn(1).setPreferredWidth(180);
        tablaServicios.getColumnModel().getColumn(2).setPreferredWidth(180);
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tablaServicios.getColumnCount(); i++) {
            tablaServicios.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        headerRenderer.setBackground(COLOR_GRANATE);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        tablaServicios.getTableHeader().setDefaultRenderer(headerRenderer);
 
        JScrollPane scrollPane = new JScrollPane(tablaServicios);
        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDE));
        scrollPane.getViewport().setBackground(Color.WHITE);
        tableCard.add(scrollPane, BorderLayout.CENTER);
 
        JPanel panelAccionesTabla = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        panelAccionesTabla.setOpaque(false);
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
        tableCard.add(panelAccionesTabla, BorderLayout.SOUTH);
        return tableCard;
    }
 
    private JPanel createCard(LayoutManager layout) {
        JPanel card = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(74, 48, 41, 18));
                g2.fill(new RoundRectangle2D.Double(3, 5, getWidth() - 6, getHeight() - 8, 26, 26));
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 4, getHeight() - 4, 26, 26));
                g2.setColor(COLOR_BORDE);
                g2.setStroke(new BasicStroke(1.1f));
                g2.draw(new RoundRectangle2D.Double(0.6, 0.6, getWidth() - 5.2, getHeight() - 5.2, 26, 26));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(COLOR_TARJETA);
        card.setBorder(new EmptyBorder(18, 22, 18, 22));
        return card;
    }
 
    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        label.setForeground(COLOR_GRANATE);
        return label;
    }
 
    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        label.setForeground(COLOR_TEXTO);
        return label;
    }
 
    private JTextField createTextField() {
        JTextField field = new JTextField(20);
        field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        field.setForeground(COLOR_TEXTO);
        field.setCaretColor(COLOR_GRANATE);
        field.setBackground(Color.WHITE);
        Dimension inputSize = new Dimension(300, 40);
        field.setPreferredSize(inputSize);
        field.setMinimumSize(inputSize);
        field.setMaximumSize(inputSize);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDE, 1),
                new EmptyBorder(0, 10, 0, 10)));
        return field;
    }
 
    private void styleTable(JTable table) {
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        table.setForeground(COLOR_TEXTO);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(246, 238, 222));
        table.setSelectionForeground(COLOR_GRANATE);
        table.setGridColor(new Color(238, 231, 219));
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
 
        JTableHeader header = table.getTableHeader();
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 40));
        header.setBackground(COLOR_GRANATE);
        header.setForeground(Color.WHITE);
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
    }
 
    private JButton createButton(String text, Color color, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            public Dimension getPreferredSize() {
                FontMetrics metrics = getFontMetrics(getFont());
                Insets insets = getInsets();
                return new Dimension(
                        metrics.stringWidth(getText()) + insets.left + insets.right, 42);
            }
 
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
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(10, 16, 10, 16));
        return button;
    }
 
    public void resaltarPestañaActiva(JButton botonActivo, JButton inactivo1, JButton inactivo2) {
        botonActivo.setBackground(COLOR_DORADO);
        botonActivo.putClientProperty("hoverColor", COLOR_DORADO_HOVER);
        inactivo1.setBackground(COLOR_AZUL);
        inactivo1.putClientProperty("hoverColor", COLOR_AZUL_HOVER);
        inactivo2.setBackground(COLOR_AZUL);
        inactivo2.putClientProperty("hoverColor", COLOR_AZUL_HOVER);
        botonActivo.repaint();
        inactivo1.repaint();
        inactivo2.repaint();
    }
 
    public void panelAccionesTablaRefresco() {
        revalidate();
        repaint();
    }
}