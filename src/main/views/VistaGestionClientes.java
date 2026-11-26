package main.views;
 
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
 
public class VistaGestionClientes extends JFrame {
 
    private static final Color COLOR_BACKGROUND = new Color(250, 245, 235);
    private static final Color COLOR_CARD = new Color(255, 253, 248);
    private static final Color COLOR_PRIMARY = new Color(112, 12, 49);
    private static final Color COLOR_PRIMARY_HOVER = new Color(137, 24, 62);
    private static final Color COLOR_SECONDARY_HOVER = new Color(101, 140, 165);
    private static final Color COLOR_ACCENT = new Color(190, 151, 83);
    private static final Color COLOR_ACCENT_HOVER = new Color(160, 120, 60);
    private static final Color COLOR_UPDATE = new Color(60, 170, 100);
    private static final Color COLOR_TEXT = new Color(78, 64, 67);
    private static final Color COLOR_BORDER = new Color(226, 211, 183);
    private static final Color COLOR_AZUL = new Color(119, 157, 181);
 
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
        setSize(1200, 740);
        setMinimumSize(new Dimension(1000, 680));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
 
        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(new EmptyBorder(22, 26, 22, 26));
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createContent(), BorderLayout.CENTER);
        setContentPane(root);
    }
 
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
 
        JLabel title = new JLabel("Gestión de Clientes");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        title.setForeground(COLOR_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        JLabel subtitle = new JLabel("Registra, consulta y administra la información de tus clientes");
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        subtitle.setForeground(COLOR_TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        return header;
    }
 
    private JPanel createContent() {
        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
 
        gbc.gridx = 0;
        gbc.weightx = 0.36;
        gbc.insets = new Insets(0, 0, 0, 18);
        JPanel formCard = createFormCard();
        formCard.setPreferredSize(new Dimension(360, 0));
        content.add(formCard, gbc);
 
        gbc.gridx = 1;
        gbc.weightx = 0.64;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(createTableCard(), gbc);
        return content;
    }
 
    private JPanel createFormCard() {
        JPanel formCard = createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;
 
        JLabel sectionTitle = createSectionTitle("Datos del Cliente");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 16, 0);
        formCard.add(sectionTitle, gbc);
 
        nombreField = createTextField();
        telefonoField = createTextField();
        correoField = createTextField();
        direccionField = createTextField();
        agregarCampo(formCard, "Nombre:", nombreField, gbc, 1);
        agregarCampo(formCard, "Teléfono:", telefonoField, gbc, 3);
        agregarCampo(formCard, "Correo:", correoField, gbc, 5);
        agregarCampo(formCard, "Dirección:", direccionField, gbc, 7);
 
        registrarButton = createButton("REGISTRAR", COLOR_UPDATE, COLOR_UPDATE.darker());
        actualizarButton = createButton("ACTUALIZAR", COLOR_AZUL, COLOR_SECONDARY_HOVER);
        eliminarButton = createButton("ELIMINAR", COLOR_PRIMARY, COLOR_PRIMARY_HOVER);
        limpiarButton = createButton("LIMPIAR", COLOR_ACCENT, COLOR_ACCENT_HOVER);
 
        GridLayout actionsLayout = new GridLayout(2, 2, 8, 8);
        JPanel actions = new JPanel(actionsLayout);
        actions.setOpaque(false);
        actions.add(registrarButton);
        actions.add(actualizarButton);
        actions.add(eliminarButton);
        actions.add(limpiarButton);
 
        gbc.gridy = 9;
        gbc.insets = new Insets(18, 0, 0, 0);
        formCard.add(actions, gbc);
        return formCard;
    }
 
    private JPanel createTableCard() {
        JPanel tableCard = createCard(new BorderLayout(0, 12));
 
        JLabel sectionTitle = createSectionTitle("Clientes Registrados");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        tableCard.add(sectionTitle, BorderLayout.NORTH);
 
        tableModel = new DefaultTableModel(
                new Object[] { "ID", "Nombre", "Teléfono", "Correo", "Dirección" }, 0);
        tabla = new JTable(tableModel);
        styleTable(tabla);
 
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        scrollPane.getViewport().setBackground(Color.WHITE);
        tableCard.add(scrollPane, BorderLayout.CENTER);
        return tableCard;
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
        card.setBorder(new EmptyBorder(18, 20, 18, 20));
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
 
    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        field.setForeground(COLOR_TEXT);
        field.setCaretColor(COLOR_PRIMARY);
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(300, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER),
                new EmptyBorder(0, 10, 0, 10)));
        return field;
    }
 
    private void agregarCampo(JPanel panel, String texto, JTextField field,
            GridBagConstraints gbc, int filaEtiqueta) {
        gbc.gridy = filaEtiqueta;
        gbc.insets = new Insets(0, 0, 5, 0);
        panel.add(createFieldLabel(texto), gbc);
        gbc.gridy = filaEtiqueta + 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        panel.add(field, gbc);
    }
 
    private void styleTable(JTable table) {
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        table.setForeground(COLOR_TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(246, 238, 222));
        table.setSelectionForeground(COLOR_PRIMARY);
        table.setGridColor(new Color(238, 231, 219));
        table.setRowHeight(36);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
 
        int[] widths = { 55, 180, 130, 220, 190 };
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
 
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
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        headerRenderer.setBackground(COLOR_PRIMARY);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        header.setDefaultRenderer(headerRenderer);
    }
 
    private JButton createButton(String text, Color color, Color hoverColor) {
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
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 10, 9, 10));
        button.setPreferredSize(new Dimension(140, 44));
        return button;
    }
}