package main.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class VistaGenerarServicio extends JFrame {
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

    public JTextField txtNombreCliente, txtTelefono, txtCorreo, txtDireccion;
    public JCheckBox chkTratamientoDatos;
    public JButton btnRegistrarCliente;
    public JComboBox<String> cbAsesores, cbServicios, cbInsumos;
    public JTextField txtCantidadInsumo;
    public JButton btnAñadirServicio, btnAñadirInsumo;
    public JComboBox<String> cbMetodosPago;
    public JTextArea txtAreaDetalle;
    public JButton btnFinalizarServicio, btnLimpiar;

    public VistaGenerarServicio() {
        setTitle("Generar Nuevo Servicio - Sistema Gestión Peluquería");
        setSize(1180, 800);
        setMinimumSize(new Dimension(1020, 700));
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

        JLabel title = new JLabel("Generar Servicio");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 30));
        title.setForeground(COLOR_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Registra al cliente, agrega servicios y revisa el soporte");
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        subtitle.setForeground(COLOR_TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(title);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitle);
        return header;
    }

    private JPanel createMainContent() {
        JPanel clientCard = createClientCard();
        clientCard.setPreferredSize(new Dimension(350, 0));

        JPanel rightPanel = new JPanel(new BorderLayout(14, 14));
        rightPanel.setOpaque(false);
        rightPanel.add(createServiceCard(), BorderLayout.NORTH);
        rightPanel.add(createSupportCard(), BorderLayout.CENTER);
        rightPanel.add(createActionsPanel(), BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, clientCard, rightPanel);
        splitPane.setBorder(null);
        splitPane.setDividerSize(8);
        splitPane.setDividerLocation(360);
        splitPane.setResizeWeight(0.32);
        splitPane.setOpaque(false);

        JPanel content = new JPanel(new BorderLayout());
        content.setOpaque(false);
        content.add(splitPane, BorderLayout.CENTER);
        return content;
    }

    private JPanel createClientCard() {
        JPanel card = createCard(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JLabel title = createSectionTitle("Registro de Cliente");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 18, 0);
        card.add(title, gbc);

        txtNombreCliente = createTextField();
        txtTelefono = createTextField();
        txtCorreo = createTextField();
        txtDireccion = createTextField();
        addClientField(card, "Nombre:", txtNombreCliente, gbc, 1);
        addClientField(card, "Teléfono:", txtTelefono, gbc, 3);
        addClientField(card, "Correo:", txtCorreo, gbc, 5);
        addClientField(card, "Dirección:", txtDireccion, gbc, 7);

        btnRegistrarCliente = createButton("Validar / Registrar Cliente", COLOR_SECONDARY,
                COLOR_SECONDARY_HOVER, new Dimension(0, 44));
        gbc.gridy = 9;
        gbc.insets = new Insets(14, 0, 0, 0);
        card.add(btnRegistrarCliente, gbc);
        return card;
    }

    private JPanel createServiceCard() {
        JPanel card = createCard(new BorderLayout(14, 14));

        cbAsesores = createComboBox();
        cbServicios = createComboBox();
        cbInsumos = createComboBox();
        cbMetodosPago = createComboBox();
        txtCantidadInsumo = createTextField();
        txtCantidadInsumo.setText("1");
        txtCantidadInsumo.setPreferredSize(new Dimension(64, 38));

        // --- PANEL IZQUIERDO: ASESOR Y CHECKBOX ---
        JPanel panelIzquierdo = new JPanel(new GridBagLayout());
        panelIzquierdo.setOpaque(false);
        GridBagConstraints lgbc = new GridBagConstraints();
        lgbc.gridx = 0;
        lgbc.weightx = 1;
        lgbc.fill = GridBagConstraints.HORIZONTAL;
        lgbc.anchor = GridBagConstraints.WEST;

        lgbc.gridy = 0;
        lgbc.insets = new Insets(0, 0, 5, 0);
        panelIzquierdo.add(createFieldLabel("Asesor:"), lgbc);
        lgbc.gridy = 1;
        lgbc.insets = new Insets(0, 0, 10, 0);
        panelIzquierdo.add(cbAsesores, lgbc);

        chkTratamientoDatos = new JCheckBox("Tratamiento de datos personales");
        chkTratamientoDatos.setSelected(true);
        chkTratamientoDatos.setBackground(Color.WHITE);
        lgbc.gridy = 2;
        lgbc.anchor = GridBagConstraints.CENTER;
        lgbc.insets = new Insets(0, 0, 10, 0);
        panelIzquierdo.add(chkTratamientoDatos, lgbc);

        card.add(panelIzquierdo, BorderLayout.WEST);

        // --- PANEL DERECHO: DETALLE ---
        JPanel panelDerecho = new JPanel(new GridBagLayout());
        panelDerecho.setOpaque(false);
        GridBagConstraints rgbc = new GridBagConstraints();
        rgbc.gridx = 0;
        rgbc.weightx = 1;
        rgbc.fill = GridBagConstraints.HORIZONTAL;
        rgbc.anchor = GridBagConstraints.WEST;

        rgbc.gridy = 0;
        rgbc.insets = new Insets(0, 0, 5, 0);
        panelDerecho.add(createFieldLabel("Servicio:"), rgbc);
        rgbc.gridy = 1;
        rgbc.insets = new Insets(0, 0, 10, 0);
        JPanel serviceSelection = new JPanel(new BorderLayout(10, 0));
        serviceSelection.setOpaque(false);
        serviceSelection.add(cbServicios, BorderLayout.CENTER);
        btnAñadirServicio = createButton("Añadir", COLOR_ACCENT, COLOR_ACCENT_HOVER,
                new Dimension(120, 40));
        serviceSelection.add(btnAñadirServicio, BorderLayout.EAST);
        panelDerecho.add(serviceSelection, rgbc);

        rgbc.gridy = 2;
        rgbc.insets = new Insets(0, 0, 5, 0);
        panelDerecho.add(createFieldLabel("Insumo:"), rgbc);
        rgbc.gridy = 3;
        rgbc.insets = new Insets(0, 0, 10, 0);
        JPanel supplySelection = new JPanel(new BorderLayout(10, 0));
        supplySelection.setOpaque(false);
        supplySelection.add(cbInsumos, BorderLayout.CENTER);
        JPanel quantityPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        quantityPanel.setOpaque(false);
        quantityPanel.add(createFieldLabel("Cant."));
        quantityPanel.add(txtCantidadInsumo);
        btnAñadirInsumo = createButton("Añadir Insumo", COLOR_ACCENT, COLOR_ACCENT_HOVER,
                new Dimension(140, 40));
        quantityPanel.add(btnAñadirInsumo);
        supplySelection.add(quantityPanel, BorderLayout.SOUTH);
        panelDerecho.add(supplySelection, rgbc);

        rgbc.gridy = 4;
        rgbc.insets = new Insets(0, 0, 5, 0);
        panelDerecho.add(createFieldLabel("Método de Pago:"), rgbc);
        rgbc.gridy = 5;
        rgbc.insets = new Insets(0, 0, 10, 0);
        panelDerecho.add(cbMetodosPago, rgbc);

        card.add(panelDerecho, BorderLayout.CENTER);

        return card;
    }

    private JPanel createSupportCard() {
        JPanel card = createCard(new BorderLayout(0, 12));
        JLabel title = createSectionTitle("Visualización Soporte de Servicio");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(title, BorderLayout.NORTH);

        txtAreaDetalle = new JTextArea();
        txtAreaDetalle.setEditable(false);
        txtAreaDetalle.setLineWrap(false);
        txtAreaDetalle.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        txtAreaDetalle.setForeground(COLOR_TEXT);
        txtAreaDetalle.setBackground(Color.WHITE);
        txtAreaDetalle.setBorder(new EmptyBorder(12, 14, 12, 14));

        JScrollPane scroll = new JScrollPane(txtAreaDetalle);
        scroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER));
        scroll.getViewport().setBackground(Color.WHITE);
        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    private JPanel createActionsPanel() {
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);

        btnLimpiar = createButton("Limpiar Todo", COLOR_ACCENT, COLOR_ACCENT_HOVER,
                new Dimension(150, 44));
        btnFinalizarServicio = createButton("GENERAR FACTURA FINAL", COLOR_PRIMARY,
                COLOR_PRIMARY_HOVER, new Dimension(230, 44));
        actions.add(btnLimpiar);
        actions.add(btnFinalizarServicio);
        return actions;
    }

    private void addClientField(JPanel panel, String text, JTextField field,
            GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        gbc.insets = new Insets(0, 0, 5, 0);
        panel.add(createFieldLabel(text), gbc);
        gbc.gridy = row + 1;
        gbc.insets = new Insets(0, 0, 12, 0);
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
        field.setPreferredSize(new Dimension(0, 38));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_BORDER),
                new EmptyBorder(0, 10, 0, 10)));
        return field;
    }

    private JComboBox<String> createComboBox() {
        JComboBox<String> combo = new JComboBox<>();
        combo.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        combo.setForeground(COLOR_TEXT);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(0, 38));
        return combo;
    }

    private JButton createButton(String text, Color color, Color hoverColor, Dimension size) {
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
        button.setPreferredSize(size);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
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
