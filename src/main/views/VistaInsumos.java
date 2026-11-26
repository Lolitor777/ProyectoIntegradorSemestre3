package main.views;
 
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
 
public class VistaInsumos extends JFrame {
 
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
 
    public JTextField nombreField;
    public JTextField cantidadField;
    public JTextField precioField;
    public JButton guardarButton;
    public JTable tabla;
    public DefaultTableModel tableModel;
    public JButton eliminarButton;
 
    public VistaInsumos() {
        setTitle("Control de Insumos - COB");
        setSize(1100, 720);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
 
        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(new EmptyBorder(24, 28, 24, 28));
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createContent(), BorderLayout.CENTER);
        setContentPane(root);
    }
 
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
 
        JLabel title = new JLabel("Control de Insumos");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        title.setForeground(COLOR_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
 
        JLabel subtitle = new JLabel("Administra el inventario y los precios unitarios");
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
        gbc.anchor = GridBagConstraints.CENTER;
 
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.insets = new Insets(0, 0, 0, 18);
        JPanel formCard = createFormCard();
        formCard.setPreferredSize(new Dimension(340, 0));
        content.add(formCard, gbc);
 
        gbc.gridx = 1;
        gbc.weightx = 1;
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
 
        JLabel sectionTitle = createSectionTitle("Registrar Insumo");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 18, 0);
        formCard.add(sectionTitle, gbc);
 
        nombreField = createTextField();
        cantidadField = createTextField();
        precioField = createTextField();
        agregarCampo(formCard, "Nombre del Insumo:", nombreField, gbc, 1);
        agregarCampo(formCard, "Cantidad (Stock):", cantidadField, gbc, 3);
        agregarCampo(formCard, "Precio Unitario:", precioField, gbc, 5);
 
        guardarButton = createButton("REGISTRAR", COLOR_SECONDARY, COLOR_SECONDARY_HOVER);
        gbc.gridy = 7;
        gbc.insets = new Insets(20, 0, 8, 0);
        formCard.add(guardarButton, gbc);
 
        eliminarButton = createButton("ELIMINAR", COLOR_PRIMARY, COLOR_PRIMARY_HOVER);
        gbc.gridy = 8;
        gbc.insets = new Insets(8, 0, 0, 0);
        formCard.add(eliminarButton, gbc);
        return formCard;
    }
 
    private JPanel createTableCard() {
        JPanel tableCard = createCard(new BorderLayout(0, 14));
 
        JLabel sectionTitle = createSectionTitle("Insumos Registrados");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        tableCard.add(sectionTitle, BorderLayout.NORTH);
 
        tableModel = new DefaultTableModel(new Object[] { "ID", "Nombre", "Cantidad", "Precio" }, 0);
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
        card.setBorder(new EmptyBorder(20, 22, 20, 22));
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
        field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        field.setForeground(COLOR_TEXT);
        field.setCaretColor(COLOR_PRIMARY);
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(280, 40));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER),
                new EmptyBorder(0, 10, 0, 10)));
        return field;
    }
 
    private void agregarCampo(JPanel panel, String texto, JTextField field,
            GridBagConstraints gbc, int filaEtiqueta) {
        gbc.gridy = filaEtiqueta;
        gbc.insets = new Insets(0, 0, 6, 0);
        panel.add(createFieldLabel(texto), gbc);
 
        gbc.gridy = filaEtiqueta + 1;
        gbc.insets = new Insets(0, 0, 12, 0);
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
 
        JTableHeader header = table.getTableHeader();
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 42));
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
    }
 
    private JButton createButton(String text, Color color, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(280, 44);
            }
 
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color background = getBackground();
                g2.setColor(getModel().isRollover()
                        ? (background.equals(color) ? hoverColor : background.darker())
                        : background);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 24, 24));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setBackground(color);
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
}