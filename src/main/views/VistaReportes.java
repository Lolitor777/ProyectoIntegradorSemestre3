package main.views;
 
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
 
import com.toedter.calendar.JDateChooser;
 
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
 
public class VistaReportes extends JFrame {
    public JComboBox<String> cbAsesores;
    public JDateChooser jdFechaInicio, jdFechaFin;
    public JButton btnFiltrar;
 
    public JTable tablaReportes;
    public DefaultTableModel modeloTabla;
 
    public JLabel lblTotalComisiones;
 
    public JButton btnExportarExcel, btnEliminarInventario;
 
    private static final Color COLOR_BACKGROUND = new Color(250, 245, 235);
    private static final Color COLOR_CARD = new Color(255, 253, 248);
    private static final Color COLOR_PRIMARY = new Color(112, 12, 49);
    private static final Color COLOR_PRIMARY_HOVER = new Color(137, 24, 62);
    private static final Color COLOR_SECONDARY = new Color(119, 157, 181);
    private static final Color COLOR_SECONDARY_HOVER = new Color(101, 140, 165);
    private static final Color COLOR_ACCENT = new Color(190, 151, 83);
    private static final Color COLOR_ACCENT_HOVER = new Color(160, 120, 60);
    private static final Color COLOR_TEXT = new Color(78, 64, 67);
    private static final Color COLOR_BORDER = new Color(226, 211, 183);
 
    public VistaReportes() {
        setTitle("Módulo de Reportes y Nómina - Sistema Gestión Peluquería");
        setSize(1200, 760);
        setMinimumSize(new Dimension(1000, 680));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
 
        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(new EmptyBorder(22, 26, 22, 26));
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createMainContent(), BorderLayout.CENTER);
        setContentPane(root);
    }
 
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
 
        JLabel title = new JLabel("Reportes y Nómina");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        title.setForeground(COLOR_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        JLabel subtitle = new JLabel("Consulta soportes, filtra resultados y revisa las comisiones");
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        subtitle.setForeground(COLOR_TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        return header;
    }
 
    private JPanel createMainContent() {
        JPanel content = new JPanel(new BorderLayout(16, 16));
        content.setOpaque(false);
        content.add(createFiltersCard(), BorderLayout.NORTH);
        content.add(createTableCard(), BorderLayout.CENTER);
        content.add(createFooter(), BorderLayout.SOUTH);
        return content;
    }
 
    private JPanel createFiltersCard() {
        JPanel filtersCard = createCard(new GridBagLayout());
 
        JLabel sectionTitle = createSectionTitle("Filtros de Búsqueda");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 12, 0);
        filtersCard.add(sectionTitle, gbc);
 
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
 
        gbc.gridx = 0;
        filtersCard.add(createFieldLabel("Asesor"), gbc);
        gbc.gridx = 1;
        filtersCard.add(createFieldLabel("Desde"), gbc);
        gbc.gridx = 2;
        filtersCard.add(createFieldLabel("Hasta"), gbc);
        gbc.gridx = 3;
        filtersCard.add(new JLabel(" "), gbc);
 
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 8, 0, 8);
        cbAsesores = new JComboBox<>();
        styleComboBox(cbAsesores, new Dimension(220, 38));
        gbc.gridx = 0;
        filtersCard.add(cbAsesores, gbc);
 
        jdFechaInicio = createDateChooser();
        gbc.gridx = 1;
        filtersCard.add(jdFechaInicio, gbc);
 
        jdFechaFin = createDateChooser();
        gbc.gridx = 2;
        filtersCard.add(jdFechaFin, gbc);
 
        btnFiltrar = createButton("Filtrar Registros", COLOR_SECONDARY, COLOR_SECONDARY_HOVER,
                new Dimension(190, 42));
        gbc.gridx = 3;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        filtersCard.add(btnFiltrar, gbc);
        return filtersCard;
    }
 
    private JPanel createTableCard() {
        JPanel tableCard = createCard(new BorderLayout(0, 12));
 
        JLabel sectionTitle = createSectionTitle("Registros de Facturación");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        tableCard.add(sectionTitle, BorderLayout.NORTH);
 
        String[] columnas = {
                "ID Factura", "Fecha", "Cliente", "Método Pago", "Asesor", "Valor Servicio", "Comisión Asesor"
        };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaReportes = new JTable(modeloTabla);
        styleTable(tablaReportes);
 
        JScrollPane scrollTabla = new JScrollPane(tablaReportes);
        scrollTabla.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        scrollTabla.getViewport().setBackground(Color.WHITE);
        tableCard.add(scrollTabla, BorderLayout.CENTER);
        return tableCard;
    }
 
    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout(16, 0));
        footer.setOpaque(false);
 
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actions.setOpaque(false);
        btnExportarExcel = createButton("Exportar a Excel", COLOR_ACCENT, COLOR_ACCENT_HOVER,
                new Dimension(180, 44));
        btnEliminarInventario = createButton("Reiniciar Historial Mensual", COLOR_PRIMARY,
                COLOR_PRIMARY_HOVER, new Dimension(255, 44));
        actions.add(btnExportarExcel);
        actions.add(btnEliminarInventario);
        footer.add(actions, BorderLayout.WEST);
 
        JPanel payrollCard = createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 5, 0);
 
        JLabel payrollTitle = createFieldLabel("Total Comisiones (Nómina)");
        payrollCard.add(payrollTitle, gbc);
 
        lblTotalComisiones = new JLabel("$ 0.00");
        lblTotalComisiones.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 26));
        lblTotalComisiones.setForeground(COLOR_PRIMARY);
        gbc.gridy = 1;
        payrollCard.add(lblTotalComisiones, gbc);
 
        footer.add(payrollCard, BorderLayout.EAST);
        return footer;
    }
 
    private JPanel createCard(LayoutManager layout) {
        JPanel card = new JPanel(layout) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(74, 48, 41, 18));
                g2.fill(new RoundRectangle2D.Double(3, 5, getWidth() - 6, getHeight() - 8, 24, 24));
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 4, getHeight() - 4, 24, 24));
                g2.setColor(COLOR_BORDER);
                g2.setStroke(new BasicStroke(1.1f));
                g2.draw(new RoundRectangle2D.Double(0.6, 0.6, getWidth() - 5.2, getHeight() - 5.2, 24, 24));
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBackground(COLOR_CARD);
        card.setBorder(new EmptyBorder(16, 20, 16, 20));
        return card;
    }
 
    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        label.setForeground(COLOR_PRIMARY);
        return label;
    }
 
    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        label.setForeground(COLOR_TEXT);
        return label;
    }
 
    private JDateChooser createDateChooser() {
        JDateChooser chooser = new JDateChooser();
        chooser.setDateFormatString("yyyy-MM-dd");
        chooser.setPreferredSize(new Dimension(170, 38));
        chooser.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        Component dateEditor = chooser.getDateEditor().getUiComponent();
        dateEditor.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        dateEditor.setBackground(Color.WHITE);
        if (dateEditor instanceof JComponent) {
            ((JComponent) dateEditor).setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER),
                    new EmptyBorder(0, 8, 0, 8)));
        }
        return chooser;
    }
 
    private void styleComboBox(JComboBox<String> combo, Dimension dimension) {
        combo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        combo.setForeground(COLOR_TEXT);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(dimension);
        combo.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
    }
 
    private void styleTable(JTable table) {
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        table.setForeground(COLOR_TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(246, 238, 222));
        table.setSelectionForeground(COLOR_PRIMARY);
        table.setGridColor(new Color(238, 231, 219));
        table.setRowHeight(36);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
 
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
        }
 
        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 42));
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        headerRenderer.setBackground(COLOR_PRIMARY);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        header.setDefaultRenderer(headerRenderer);
    }
 
    private JButton createButton(String text, Color color, Color hoverColor, Dimension dimension) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hoverColor : color);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 24, 24));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setPreferredSize(dimension);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        return button;
    }
}