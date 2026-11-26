package main.views;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;

import main.models.Persona;
import main.config.DatabaseConnection;
import main.controllers.AsesorController;
import main.controllers.ControladorGenerarServicio;
import main.controllers.ControladorInsumos;
import main.controllers.ControladorReportes;
import main.controllers.ControladorGestionClientes;
import main.controllers.ServicioController;

import java.awt.*;
import java.awt.event.*;
import org.kordamp.ikonli.materialdesign.MaterialDesign;
import org.kordamp.ikonli.swing.FontIcon;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.sql.*;

import javax.imageio.ImageIO;


public class DashboardView extends JFrame implements ActionListener {

    private static final Color COLOR_BACKGROUND = new Color(250, 245, 235);
    private static final Color COLOR_CARD = new Color(255, 253, 248);
    private static final Color COLOR_PRIMARY = new Color(112, 12, 49);
    private static final Color COLOR_SECONDARY = new Color(119, 157, 181);
    private static final Color COLOR_ACCENT = new Color(190, 151, 83);
    private static final Color COLOR_TEXT = new Color(78, 64, 67);
    private JLabel lblServiciosHoy;
    private JLabel lblIngresosHoy;
    private JLabel lblClientesHoy;

    public DashboardView() {
        this(null);
    }

    public DashboardView(Persona usuario) {
        this.usuarioLogueado = usuario;
        super("Control Operativo de Belleza - SGS");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();

        Timer timerRefresco = new Timer(10000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarIndicadoresReales();
            }
        });
        timerRefresco.start();
    }

    private Persona usuarioLogueado;

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(20, 20));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        root.add(createHeaderPanel(), BorderLayout.NORTH);
        root.add(createContentPanel(), BorderLayout.CENTER);
        root.add(createFooterPanel(), BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(10, 10));
        header.setOpaque(false);

        // Panel izquierdo con perfil del usuario y nombre del salón
        JPanel headerLeft = new JPanel();
        headerLeft.setLayout(new BoxLayout(headerLeft, BoxLayout.Y_AXIS));
        headerLeft.setOpaque(false);

        String nombreCompleto = (usuarioLogueado != null && usuarioLogueado.getNombrePersona() != null)
                ? usuarioLogueado.getNombrePersona()
                : "Usuario";
        String[] partesNombre = nombreCompleto.trim().split("\\s+");
        String primerNombre = partesNombre[0];
        String inicial = primerNombre.substring(0, 1).toUpperCase();

        JPanel contenedorPerfil = new JPanel();
        contenedorPerfil.setLayout(new BoxLayout(contenedorPerfil, BoxLayout.Y_AXIS));
        contenedorPerfil.setOpaque(false);
        contenedorPerfil.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel cuadradoInicial = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(COLOR_ACCENT);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("SansSerif", Font.BOLD, 24));
                FontMetrics fm = g2d.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(inicial)) / 2;
                int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                g2d.drawString(inicial, x, y);
                g2d.dispose();
            }
        };
        cuadradoInicial.setPreferredSize(new Dimension(40, 40));
        cuadradoInicial.setMaximumSize(new Dimension(40, 40));
        cuadradoInicial.setMinimumSize(new Dimension(40, 40));
        cuadradoInicial.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNombrePerfil = new JLabel(primerNombre);
        lblNombrePerfil.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblNombrePerfil.setForeground(COLOR_ACCENT);
        lblNombrePerfil.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenedorPerfil.add(cuadradoInicial);
        contenedorPerfil.add(Box.createVerticalStrut(6));
        contenedorPerfil.add(lblNombrePerfil);

        JButton btnPerfil = createRoundedButton("");
        btnPerfil.setPreferredSize(new Dimension(120, 100));
        btnPerfil.setMaximumSize(new Dimension(120, 100));
        btnPerfil.setMinimumSize(new Dimension(120, 100));
        btnPerfil.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnPerfil.setBackground(COLOR_CARD);
        btnPerfil.setBorder(createRoundedBorder(new Color(220, 220, 220), 1, 18));
        btnPerfil.setFocusPainted(false);
        btnPerfil.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnPerfil.setLayout(new BoxLayout(btnPerfil, BoxLayout.Y_AXIS));
        btnPerfil.add(contenedorPerfil);

        btnPerfil.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnPerfil.setBorder(createRoundedBorder(COLOR_ACCENT, 1, 18));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnPerfil.setBorder(createRoundedBorder(new Color(220, 220, 220), 1, 18));
            }
        });

        headerLeft.add(btnPerfil);
        headerLeft.add(Box.createVerticalStrut(10));

        JLabel logo = new JLabel(loadImageIcon("logo_cob.png", 500, 120));
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setPreferredSize(new Dimension(500, 120));

        header.add(logo, BorderLayout.WEST);
        header.add(headerLeft, BorderLayout.EAST);

        return header;
    }

    private JPanel createContentPanel() {
        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setOpaque(false);

        content.add(createInfoPanel(), BorderLayout.NORTH);
        content.add(createModulesPanel(), BorderLayout.CENTER);

        actualizarIndicadoresReales();

        return content;
    }

    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        infoPanel.setOpaque(false);

        // Inicializamos las etiquetas globales
        lblServiciosHoy = new JLabel("0");
        lblIngresosHoy = new JLabel("$0");
        lblClientesHoy = new JLabel("0");

        infoPanel.add(createIndicatorCard("Servicios Hoy", lblServiciosHoy,
                createIcon(MaterialDesign.MDI_CONTENT_CUT, COLOR_PRIMARY, 42), COLOR_PRIMARY));
        infoPanel.add(createIndicatorCard("Ingresos Hoy", lblIngresosHoy,
                createIcon(MaterialDesign.MDI_CASH, COLOR_SECONDARY, 42), COLOR_SECONDARY));
        infoPanel.add(createIndicatorCard("Clientes Atendidos", lblClientesHoy,
                createIcon(MaterialDesign.MDI_ACCOUNT_MULTIPLE, COLOR_ACCENT, 42), COLOR_ACCENT));

        // Ejecutamos la carga inicial de datos
        actualizarIndicadoresReales();

        return infoPanel;
    }

    private JPanel createIndicatorCard(String label, JLabel valueLabel, Icon indicatorIcon, Color accent) {
        JPanel card = new JPanel(new BorderLayout(10, 10)) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 28, 28);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
        card.setBackground(COLOR_CARD);
        card.setOpaque(false);
        card.setBorder(createRoundedBorder(new Color(220, 220, 220), 1, 18));

        JLabel icon = new JLabel(indicatorIcon);

        valueLabel.setForeground(COLOR_TEXT.darker());
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 28));

        JLabel labelText = new JLabel(label);
        labelText.setForeground(COLOR_TEXT);
        labelText.setFont(new Font("SansSerif", Font.PLAIN, 16));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        top.add(icon, BorderLayout.WEST);
        top.add(valueLabel, BorderLayout.CENTER);

        card.add(top, BorderLayout.NORTH);
        card.add(labelText, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createModulesPanel() {
        JPanel modulesWrapper = new JPanel(new BorderLayout());
        modulesWrapper.setOpaque(false);

        JLabel sectionTitle = new JLabel("Módulos del Sistema");
        sectionTitle.setForeground(COLOR_TEXT.darker());
        sectionTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        sectionTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        // 3 columnas, 2 filas
        GridBagLayout modulesLayout = new GridBagLayout();
        modulesLayout.columnWeights = new double[] { 1, 1, 1 };
        JPanel modules = new JPanel(modulesLayout);
        modules.setOpaque(false);

        JButton catalogoButton = createModuleButton(createIcon(MaterialDesign.MDI_BOOK_OPEN_PAGE_VARIANT,
                COLOR_PRIMARY, 52), "Catálogo Servicios\ny Tarifas");
        JButton serviciosButton = createModuleButton(createIcon(MaterialDesign.MDI_CONTENT_CUT,
                COLOR_PRIMARY, 52), "Generar Servicio");
        JButton insumosButton = createModuleButton(createIcon(MaterialDesign.MDI_PACKAGE_VARIANT,
                COLOR_PRIMARY, 52), "Control de Insumos");
        JButton reportesButton = createModuleButton(createIcon(MaterialDesign.MDI_CHART_BAR,
                COLOR_PRIMARY, 52), "Reportes");
        JButton empleadoButton = createModuleButton(createIcon(MaterialDesign.MDI_ACCOUNT,
                COLOR_PRIMARY, 52), "Registrar empleado");
        JButton clientesButton = createModuleButton(createIcon(MaterialDesign.MDI_ACCOUNT_MULTIPLE,
                COLOR_PRIMARY, 52), "Gestión de\nClientes");

        // Fila 0: 3 botones
        addModuleToGrid(modules, catalogoButton, 0, 0);
        addModuleToGrid(modules, serviciosButton, 1, 0);
        addModuleToGrid(modules, insumosButton, 2, 0);
        // Fila 1: 3 botones
        addModuleToGrid(modules, reportesButton, 0, 1);
        addModuleToGrid(modules, empleadoButton, 1, 1);
        addModuleToGrid(modules, clientesButton, 2, 1);

        modulesWrapper.add(sectionTitle, BorderLayout.NORTH);
        modulesWrapper.add(modules, BorderLayout.CENTER);

        return modulesWrapper;
    }

    private void addModuleToGrid(JPanel panel, JButton button, int column, int row) {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.gridwidth = 1;
        constraints.weightx = 1;
        constraints.weighty = 1;
        constraints.fill = GridBagConstraints.BOTH;
        constraints.insets = new Insets(10, 10, 10, 10);
        panel.add(button, constraints);
    }

    private JButton createModuleButton(Icon icon, String text) {
        String buttonText = text.contains("\n") ? "<html><center>" + text.replace("\n", "<br>") + "</center></html>"
                : text;
        JButton button = createRoundedButton(buttonText);
        button.setIcon(icon);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setFont(new Font("SansSerif", Font.BOLD, 17));
        button.setBackground(COLOR_CARD);
        button.setForeground(COLOR_TEXT.darker());
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(createRoundedBorder(new Color(220, 220, 220), 1, 18));

        button.setPreferredSize(new Dimension(230, 190));
        button.setActionCommand(text);
        button.addActionListener(this);
        button.setIconTextGap(12);
        addHoverEffect(button, 18);

        return button;
    }

    private JButton createRoundedButton(String text) {
        return new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(getBackground());
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 28, 28);
                g2d.dispose();
                super.paintComponent(g);
            }
        };
    }

    private void addHoverEffect(JButton button, int padding) {
        Color normal = button.getBackground();
        Color hover = new Color(228, 240, 255);
        Border normalBorder = button.getBorder();
        Border hoverBorder = createRoundedBorder(new Color(90, 130, 220), 2, padding);

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(hover);
                button.setBorder(hoverBorder);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(normal);
                button.setBorder(normalBorder);
            }
        });
    }

    private Border createRoundedBorder(Color color, int thickness, int padding) {
        return new AbstractBorder() {
            @Override
            public void paintBorder(Component component, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(color);
                g2d.setStroke(new BasicStroke(thickness));
                int inset = thickness / 2;
                g2d.drawRoundRect(x + inset, y + inset, width - thickness, height - thickness, 28, 28);
                g2d.dispose();
            }

            @Override
            public Insets getBorderInsets(Component component) {
                int inset = padding + thickness;
                return new Insets(inset, inset, inset, inset);
            }
        };
    }

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JLabel footerLabel = new JLabel("© 2026 - Control Operativo de Belleza    Versión 2.0");
        footerLabel.setForeground(COLOR_TEXT.darker());
        footerLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        footer.add(footerLabel);

        return footer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton btn = (JButton) e.getSource();
            String command = btn.getActionCommand().trim();

            if (command.equals("Catálogo Servicios\ny Tarifas")) {
                VistaCatalogoServicios vistaServicios = new VistaCatalogoServicios();
                new ServicioController(vistaServicios);
                vistaServicios.setVisible(true);
            }

            if (command.equals("Registrar empleado")) {
                ListadoAsesoresView vistaLista = new ListadoAsesoresView(this);
                new AsesorController(vistaLista);
                vistaLista.setVisible(true);
            }

            if (command.equals("Generar Servicio")) {
                VistaGenerarServicio vistaGenerarServicio = new VistaGenerarServicio();
                new ControladorGenerarServicio(vistaGenerarServicio);
                vistaGenerarServicio.setVisible(true);
            }

            if (command.equals("Reportes")) {
                VistaReportes vistaReportes = new VistaReportes();
                new ControladorReportes(vistaReportes);
                vistaReportes.setVisible(true);
            }
        
if (command.equals("Control de Insumos")) {
            VistaInsumos vistaInsumo = new VistaInsumos();
            new ControladorInsumos(vistaInsumo);
            vistaInsumo.setVisible(true);
        }

        if (command.equals("Gestión de\nClientes")) {
            VistaGestionClientes vistaGestionClientes = new VistaGestionClientes();
            new ControladorGestionClientes(vistaGestionClientes);
            vistaGestionClientes.setVisible(true);
        }
    }
}
    

    private Icon loadImageIcon(String filename, int width, int height) {
        URL res = null;

        try {
            res = getClass().getResource("/images/" + filename);
            if (res == null) {
                res = Thread.currentThread().getContextClassLoader().getResource("images/" + filename);
            }
        } catch (Exception e) {
        }

        if (res == null) {
            try {
                ProtectionDomain pd = getClass().getProtectionDomain();
                CodeSource cs = pd == null ? null : pd.getCodeSource();
                URL classLocation = cs == null ? null : cs.getLocation();
                if (classLocation != null && "file".equalsIgnoreCase(classLocation.getProtocol())) {
                    File probe = new File(classLocation.toURI());
                    for (int i = 0; i < 4 && probe != null; i++) {
                        File test = new File(probe, "resources" + File.separator + "images" + File.separator + filename);
                        if (test.isFile()) {
                            res = test.toURI().toURL();
                            break;
                        }
                        probe = probe.getParentFile();
                    }
                }
            } catch (Exception ignored) {
            }
        }

        if (res != null) {
            try {
                ImageIcon icon = new ImageIcon(res);
                Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            } catch (Exception e) {
            }
        }

        String relPath = "resources" + File.separator + "images" + File.separator + filename;
        File cwd = new File(System.getProperty("user.dir"));
        File found = null;
        File current = cwd;
        for (int i = 0; i < 6 && current != null; i++) {
            File candidate = new File(current, relPath);
            if (candidate.exists()) {
                found = candidate;
                break;
            }
            current = current.getParentFile();
        }

        if (found == null) {
            File alt = new File(cwd, "ProyectoIntegradorSemestre3" + File.separator + relPath);
            if (alt.exists()) found = alt;
        }

        if (found != null) {
            try {
                BufferedImage image = ImageIO.read(found);
                if (image != null) {
                    Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                    System.out.println("Imagen cargada: " + found.getAbsolutePath());
                    return new ImageIcon(scaledImage);
                }
            } catch (IOException e) {
                System.err.println("Error al leer imagen: " + found.getAbsolutePath() + " - " + e.getMessage());
            }
        }

        System.err.println("No se encontró la imagen: " + filename + " en classpath ni en filesystem.");
        return createPlaceholderIcon(width, height);
    }

    private Icon createPlaceholderIcon(int width, int height) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setColor(new Color(220, 220, 220));
                g2d.fillRect(x, y, width, height);
                g2d.setColor(new Color(150, 150, 150));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRect(x, y, width - 1, height - 1);
            }

            @Override
            public int getIconWidth() {
                return width;
            }

            @Override
            public int getIconHeight() {
                return height;
            }
        };
    }

    private static Icon createIcon(MaterialDesign icon, Color color, int size) {
        FontIcon fontIcon = new FontIcon();
        fontIcon.setIkon(icon);
        fontIcon.setIconSize(size);
        fontIcon.setIconColor(color);
        return fontIcon;
    }

    private void actualizarIndicadoresReales() {

        // Consultas optimizadas para el día laboral
        String sqlServicios = "SELECT COUNT(*) FROM facturas WHERE DATE(fecha) = CURDATE()";
        String sqlIngresos = "SELECT SUM(total_factura) FROM facturas WHERE DATE(fecha) = CURDATE()";
        String sqlClientes = "SELECT COUNT(DISTINCT id_persona) FROM facturas WHERE DATE(fecha) = CURDATE()";

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement()) {

            // 1. Conteo de Servicios
            ResultSet rs1 = st.executeQuery(sqlServicios);
            if (rs1.next()) {
                lblServiciosHoy.setText(String.valueOf(rs1.getInt(1)));
            }

            // 2. Suma de Ingresos (Manejo de null si no hay ventas hoy)
            ResultSet rs2 = st.executeQuery(sqlIngresos);
            if (rs2.next()) {
                double ingresos = rs2.getDouble(1); // Si es null, Java devuelve 0.0
                lblIngresosHoy.setText(String.format("$%,.0f", ingresos));
            }

            // 3. Conteo de Clientes únicos
            ResultSet rs3 = st.executeQuery(sqlClientes);
            if (rs3.next()) {
                lblClientesHoy.setText(String.valueOf(rs3.getInt(1)));
            }


        } catch (SQLException e) {
            System.err.println("Error en auto-refresco: " + e.getMessage());
        }
    }
}
