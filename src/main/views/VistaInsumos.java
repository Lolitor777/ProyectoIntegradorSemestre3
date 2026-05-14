package main.views;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
/**
 * Clase que representa la ventana de control de insumos del sistema SGS.
 */
public class VistaInsumos extends JFrame {

   private static final Color COLOR_BACKGROUND = new Color(255, 253, 235);
    private static final Color COLOR_CARD = new Color(255, 255, 255);
    private static final Color COLOR_PRIMARY = new Color(125, 170, 203);
    private static final Color COLOR_TEXT = new Color(51, 51, 51);

    // Campos públicos para que el controlador los acceda fácilmente
    public JTextField nombreField;
    public JTextField cantidadField;
    public JTextField precioField;
    public JButton registrarButton;
    public JTable tabla;
    public DefaultTableModel tableModel;

    public VistaInsumos() {
        setTitle("SGS - Control de Insumos");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_BACKGROUND);

        initHeader();
        initMainContent();
    }

    private void initHeader() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(COLOR_PRIMARY);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 60));
        JLabel titleLabel = new JLabel("CONTROL DE INSUMOS");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);
    }

    private void initMainContent() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(COLOR_BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();

        // 1. Panel de Formulario (Izquierda)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(COLOR_CARD);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new RoundedBorder(15), BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.fill = GridBagConstraints.HORIZONTAL;
        fgbc.insets = new Insets(10, 10, 10, 10);

        // Nombre
        fgbc.gridx = 0; fgbc.gridy = 0;
        formPanel.add(new JLabel("Nombre del Insumo:"), fgbc);
        fgbc.gridx = 1;
        nombreField = new JTextField(15);
        formPanel.add(nombreField, fgbc);

        // Cantidad (Stock en DB)
        fgbc.gridx = 0; fgbc.gridy = 1;
        formPanel.add(new JLabel("Cantidad (Stock):"), fgbc);
        fgbc.gridx = 1;
        cantidadField = new JTextField(15);
        formPanel.add(cantidadField, fgbc);

        // Precio
        fgbc.gridx = 0; fgbc.gridy = 2;
        formPanel.add(new JLabel("Precio Unitario:"), fgbc);
        fgbc.gridx = 1;
        precioField = new JTextField(15);
        formPanel.add(precioField, fgbc);

        // Botón Registrar
        fgbc.gridx = 0; fgbc.gridy = 3;
        fgbc.gridwidth = 2;
        registrarButton = new JButton("REGISTRAR INSUMO");
        registrarButton.setBackground(COLOR_PRIMARY);
        registrarButton.setForeground(Color.WHITE);
        registrarButton.setFocusPainted(false);
        registrarButton.setFont(new Font("SansSerif", Font.BOLD, 12));
        formPanel.add(registrarButton, fgbc);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 0.3; gbc.fill = GridBagConstraints.BOTH;
        mainPanel.add(formPanel, gbc);

        // 2. Panel de Tabla (Derecha)
        // Definimos las columnas exactas: ID, Nombre, Cantidad, Precio
        tableModel = new DefaultTableModel(new Object[]{"ID", "Nombre", "Cantidad", "Precio"}, 0);
        tabla = new JTable(tableModel);
        tabla.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(tabla);
        scrollPane.setBorder(new RoundedBorder(15));
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.weightx = 0.7; gbc.insets = new Insets(0, 20, 0, 0);
        mainPanel.add(scrollPane, gbc);

        add(mainPanel, BorderLayout.CENTER);
    }

    // Clase interna para bordes estéticos
    private static class RoundedBorder implements Border {
        private int radius;
        public RoundedBorder(int radius) { this.radius = radius; }
        public Insets getBorderInsets(Component c) { return new Insets(this.radius+1, this.radius+1, this.radius+1, this.radius+1); }
        public boolean isBorderOpaque() { return true; }
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            g.drawRoundRect(x, y, width-1, height-1, radius, radius);
        }
    }
}

