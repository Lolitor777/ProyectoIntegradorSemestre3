package main.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class ListadoAsesoresView extends JDialog {
    private static final Color COLOR_BACKGROUND = new Color(250, 245, 235);
    private static final Color COLOR_CARD = new Color(255, 253, 248);
    private static final Color COLOR_PRIMARY = new Color(112, 12, 49);
    private static final Color COLOR_PRIMARY_HOVER = new Color(137, 24, 62);
    private static final Color COLOR_SECONDARY = new Color(119, 157, 181);
    private static final Color COLOR_SECONDARY_HOVER = new Color(101, 140, 165);
    private static final Color COLOR_ACCENT = new Color(190, 151, 83);
    private static final Color COLOR_ACCENT_HOVER = new Color(160, 120, 60);
    private static final Color COLOR_UPDATE = new Color(60, 150, 95);
    private static final Color COLOR_TEXT = new Color(78, 64, 67);
    private static final Color COLOR_BORDER = new Color(226, 211, 183);

    public JTable tablaAsesores;
    public DefaultTableModel modelo;
    public JButton btnEliminar, btnGuardar;
    public JTextField txtNombre, txtTelefono, txtCorreo, txtDireccion;
    public JComboBox<String> cbCargo;
    private int idAsesorSeleccionado = -1;

    public ListadoAsesoresView(Frame parent) {
        super(parent, "Gestión de Asesores", true);
        setSize(1100, 680);
        setMinimumSize(new Dimension(980, 620));
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(18, 18));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(new EmptyBorder(22, 24, 22, 24));
        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createContent(), BorderLayout.CENTER);
        setContentPane(root);
        setLocationRelativeTo(parent);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Gestión de Asesores");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        title.setForeground(COLOR_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Administra la información y los roles del personal");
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
        gbc.weightx = 0.62;
        gbc.insets = new Insets(0, 0, 0, 16);
        content.add(createTableCard(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.38;
        gbc.insets = new Insets(0, 0, 0, 0);
        content.add(createFormCard(), gbc);
        return content;
    }

    private JPanel createTableCard() {
        JPanel card = createCard(new BorderLayout(0, 12));
        JLabel sectionTitle = createSectionTitle("Asesores Registrados");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(sectionTitle, BorderLayout.NORTH);

        String[] columns = { "ID", "Nombre", "Teléfono", "Correo", "Dirección", "Rol" };
        modelo = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaAsesores = new JTable(modelo);
        styleTable(tablaAsesores);

        JScrollPane scrollPane = new JScrollPane(tablaAsesores);
        scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        scrollPane.getViewport().setBackground(Color.WHITE);
        card.add(scrollPane, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        actions.setOpaque(false);
        btnEliminar = createButton("ELIMINAR SELECCIONADO", COLOR_PRIMARY, COLOR_PRIMARY_HOVER,
                new Dimension(220, 42));
        actions.add(btnEliminar);
        card.add(actions, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createFormCard() {
        JPanel card = createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel sectionTitle = createSectionTitle("Datos del Asesor");
        sectionTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 16, 0);
        card.add(sectionTitle, gbc);

        txtNombre = createTextField();
        txtTelefono = createTextField();
        txtCorreo = createTextField();
        txtDireccion = createTextField();
        cbCargo = new JComboBox<>();
        styleComboBox(cbCargo);

        addField(card, "Nombre:", txtNombre, gbc, 1);
        addField(card, "Teléfono:", txtTelefono, gbc, 3);
        addField(card, "Correo:", txtCorreo, gbc, 5);
        addField(card, "Dirección:", txtDireccion, gbc, 7);
        addField(card, "Cargo:", cbCargo, gbc, 9);

        btnGuardar = createButton("NUEVO ASESOR", COLOR_SECONDARY, COLOR_SECONDARY_HOVER,
                new Dimension(0, 42));
        gbc.gridy = 11;
        gbc.insets = new Insets(12, 0, 8, 0);
        card.add(btnGuardar, gbc);

        JButton btnLimpiar = createButton("LIMPIAR FORMULARIO", COLOR_ACCENT, COLOR_ACCENT_HOVER,
                new Dimension(0, 40));
        btnLimpiar.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        gbc.gridy = 12;
        gbc.insets = new Insets(0, 0, 0, 0);
        card.add(btnLimpiar, gbc);
        return card;
    }

    private void addField(JPanel panel, String text, JComponent field,
            GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        gbc.insets = new Insets(0, 0, 5, 0);
        panel.add(createFieldLabel(text), gbc);
        gbc.gridy = row + 1;
        gbc.insets = new Insets(0, 0, 10, 0);
        panel.add(field, gbc);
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
        label.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        label.setForeground(COLOR_TEXT);
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        field.setForeground(COLOR_TEXT);
        field.setCaretColor(COLOR_PRIMARY);
        field.setBackground(Color.WHITE);
        field.setPreferredSize(new Dimension(250, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER),
                new EmptyBorder(0, 10, 0, 10)));
        return field;
    }

    private void styleComboBox(JComboBox<String> combo) {
        combo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        combo.setForeground(COLOR_TEXT);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(250, 38));
        combo.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
    }

    private void styleTable(JTable table) {
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        table.setForeground(COLOR_TEXT);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(246, 238, 222));
        table.setSelectionForeground(COLOR_PRIMARY);
        table.setGridColor(new Color(238, 231, 219));
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 42));
        header.setBackground(COLOR_PRIMARY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        renderer.setBackground(COLOR_PRIMARY);
        renderer.setForeground(Color.WHITE);
        renderer.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        header.setDefaultRenderer(renderer);
    }

    private JButton createButton(String text, Color color, Color hoverColor, Dimension size) {
        JButton button = new JButton(text) {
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
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(new EmptyBorder(9, 14, 9, 14));
        button.setPreferredSize(size);
        return button;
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
        btnGuardar.setBackground(haySeleccion ? COLOR_UPDATE : COLOR_SECONDARY);
        btnGuardar.repaint();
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
