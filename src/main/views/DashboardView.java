package main.views;

import javax.swing.*;
import javax.swing.border.Border;

import main.controllers.AsesorController;
import main.controllers.InventarioController;
import main.models.dao.InsumoDAO;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Clase principal que representa la ventana del sistema SGS.
 * Esta ventana contiene el encabezado, los indicadores y los módulos.
 * También carga imágenes y verifica la conexión a la base de datos.
 */
public class DashboardView extends JFrame implements ActionListener {

    private static final Color COLOR_BACKGROUND = new Color(255, 253, 235);
    private static final Color COLOR_CARD = new Color(255, 255, 255);
    private static final Color COLOR_PRIMARY = new Color(125, 170, 203);
    private static final Color COLOR_SECONDARY = new Color(232, 219, 179);
    private static final Color COLOR_ACCENT = new Color(206, 38, 38);
    private static final Color COLOR_TEXT = new Color(51, 51, 51);

    
    public DashboardView() {
        super("Control Operativo de Belleza - SGS");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        initUI();
    }

    
    private void initUI() {
        JPanel root = new JPanel(new BorderLayout(20, 20));
        root.setBackground(COLOR_BACKGROUND);
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        root.add(createHeaderPanel(), BorderLayout.NORTH);
        root.add(createContentPanel(), BorderLayout.CENTER);
        root.add(createFooterPanel(), BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setVisible(true);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout(10, 10));
        header.setOpaque(false);

        // Panel izquierdo con botón de administrador y nombre del salón
        JPanel headerLeft = new JPanel();
        headerLeft.setLayout(new BoxLayout(headerLeft, BoxLayout.Y_AXIS));
        headerLeft.setOpaque(false);

        JButton adminButton = new JButton("Administrador");
        adminButton.setIcon(loadImageIcon("boton administrador.jpg", 35, 35));
        adminButton.setHorizontalTextPosition(SwingConstants.CENTER);
        adminButton.setVerticalTextPosition(SwingConstants.BOTTOM);
        adminButton.setIconTextGap(5);
        adminButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        adminButton.setBackground(COLOR_CARD);
        adminButton.setForeground(COLOR_TEXT.darker());
        adminButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        adminButton.setFocusPainted(false);
        adminButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        adminButton.setMaximumSize(new Dimension(120, 80));
        adminButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        addHoverEffect(adminButton);

        headerLeft.add(adminButton);
        headerLeft.add(Box.createVerticalStrut(10));
        //headerLeft.add(salonLabel);

       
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

        return content;
    }

    private JPanel createInfoPanel() {
        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        infoPanel.setOpaque(false);

        infoPanel.add(createIndicatorCard("Servicios Hoy", "24", "boton servicios hoy.jpg", COLOR_PRIMARY));
        infoPanel.add(createIndicatorCard("Ingresos Hoy", "$850.000", "boton ingresos hoy.jpg", COLOR_SECONDARY));
        infoPanel.add(createIndicatorCard("Clientes Atendidos", "18", "boton clientes atendidos.jpg", COLOR_ACCENT));

        return infoPanel;
    }

    private JPanel createIndicatorCard(String label, String value, String imageName, Color accent) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(COLOR_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        JLabel icon = new JLabel(loadImageIcon(imageName, 48, 48));
        icon.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel valueLabel = new JLabel(value);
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

        JPanel modules = new JPanel(new GridLayout(2, 3, 20, 20));
        modules.setOpaque(false);

        modules.add(createModuleButton(loadImageIcon("boton catalogo Servicios y Tarifas.jpg", 90, 90), "Catálogo Servicios\ny Tarifas"));
        modules.add(createModuleButton(loadImageIcon("boton Generar Servicios.jpg", 90, 90), "Generar Servicio"));
        modules.add(createModuleButton(loadImageIcon("boton facturacion.jpg", 90, 90), "Facturación"));
        modules.add(createModuleButton(loadImageIcon("boton Control de Insumos.jpg", 90, 90), "Control de Insumos"));
        modules.add(createModuleButton(loadImageIcon("boton reportes.jpg", 90, 90), "Reportes"));
        modules.add(createModuleButton(loadImageIcon("boton configuracion.jpg", 90, 90), "Registrar empleado"));

        modulesWrapper.add(sectionTitle, BorderLayout.NORTH);
        modulesWrapper.add(modules, BorderLayout.CENTER);

        return modulesWrapper;
    }

    private JButton createModuleButton(Icon icon, String text) {
        String buttonText = text.contains("\n") ? "<html><center>" + text.replace("\n", "<br>") + "</center></html>" : text;
        JButton button = new JButton(buttonText);
        button.setIcon(icon);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setVerticalTextPosition(SwingConstants.BOTTOM);
        button.setHorizontalTextPosition(SwingConstants.CENTER);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setBackground(COLOR_CARD);
        button.setForeground(COLOR_TEXT.darker());
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));

        button.setPreferredSize(new Dimension(220, 180));
        button.setActionCommand(text);
        button.addActionListener(this);
        button.setIconTextGap(12);
        addHoverEffect(button);

        return button;
    }

   
    private void addHoverEffect(JButton button) {
        Color normal = button.getBackground();
        Color hover = new Color(228, 240, 255);
        Border normalBorder = button.getBorder();
        Border hoverBorder = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(90, 130, 220), 2),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );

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

    private JPanel createFooterPanel() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        JLabel footerLabel = new JLabel("© 2026 - Control Operativo de Belleza    Versión 1.0.0");
        footerLabel.setForeground(COLOR_TEXT.darker());
        footerLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        footer.add(footerLabel);

        return footer;
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
        JButton btn = (JButton) e.getSource();
        String command = btn.getActionCommand();

        if (command.equals("Registrar empleado")) { 
            ListadoAsesoresView vistaLista = new ListadoAsesoresView(this);
            new AsesorController(vistaLista); 
            vistaLista.setVisible(true);
        }

        // CORRECCIÓN AQUÍ PARA INSUMOS:
        if (command.equals("Control de Insumos")) { 
            // 1. Creamos la vista corregida
            VistaInsumos vistaInsumo = new VistaInsumos();
            
            // 2. Creamos el DAO que conecta a MySQL
            InsumoDAO daoInv = new InsumoDAO();
            
            // 3. Pasamos AMBOS al controlador (antes pasabas null en el DAO)
            new InventarioController(vistaInsumo, daoInv);
            
            vistaInsumo.setVisible(true);
            vistaInsumo.setLocationRelativeTo(null);
        }
    }
}
    

   
    private Icon loadImageIcon(String filename, int width, int height) {
        // Intentar múltiples ubicaciones
        String[] possiblePaths = {
            "resources/images/" + filename,  // Ruta relativa desde proyecto
            "." + File.separator + "resources" + File.separator + "images" + File.separator + filename,
            System.getProperty("user.dir") + File.separator + "resources" + File.separator + "images" + File.separator + filename,
            "c:\\Users\\zefir\\Downloads\\vista proyecto\\proyectoSGS\\resources\\images\\" + filename
        };

        for (String path : possiblePaths) {
            File imageFile = new File(path);
            if (imageFile.exists()) {
                try {
                    BufferedImage image = ImageIO.read(imageFile);
                    if (image != null) {
                        System.out.println("Imagen cargada: " + imageFile.getAbsolutePath());
                        Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
                        return new ImageIcon(scaledImage);
                    }
                } catch (IOException e) {
                    System.err.println("Error al leer imagen: " + path + " - " + e.getMessage());
                }
            } else {
                // Esta ruta no existe, se intenta la siguiente ruta disponible
                System.err.println("Archivo no encontrado: " + imageFile.getAbsolutePath());
            }
        }

        System.err.println("No se encontró la imagen: " + filename + " en ninguna ubicación.");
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
}
