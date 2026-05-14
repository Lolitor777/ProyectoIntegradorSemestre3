package main.views;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import java.awt.*;

public class VistaReportes extends JFrame {
    // Componentes de Filtros
    public JComboBox<String> cbFiltroAsesor;
    public JDateChooser jdFechaInicio, jdFechaFin;
    public JButton btnFiltrar;

    // Tabla de Resultados
    public JTable tablaReportes;
    public DefaultTableModel modeloTabla;

    // Resumen de Nómina
    public JLabel lblTotalComisiones;

    // Botones de Acción
    public JButton btnExportarExcel, btnEliminarInventario;

    public VistaReportes() {
        setTitle("Módulo de Reportes y Nómina - Sistema Gestión Peluquería");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Colores consistentes con tu proyecto
        Color colorFondo = new Color(255, 253, 235);
        Color colorAzul = new Color(125, 170, 203);
        Color colorRojo = new Color(206, 38, 38);
        Color colorVerde = new Color(46, 125, 50);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(colorFondo);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- PANEL SUPERIOR: FILTROS ---
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        panelFiltros.setOpaque(false);
        panelFiltros.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(colorAzul), "Filtros de Búsqueda",
                TitledBorder.LEFT, TitledBorder.TOP, new Font("SansSerif", Font.BOLD, 14), colorAzul));

        panelFiltros.add(new JLabel("Asesor:"));
        cbFiltroAsesor = new JComboBox<>();
        cbFiltroAsesor.setPreferredSize(new Dimension(180, 25));
        panelFiltros.add(cbFiltroAsesor);

       // CONFIGURACIÓN DE CALENDARIOS
        panelFiltros.add(new JLabel("Desde:"));
        jdFechaInicio = new JDateChooser();
        jdFechaInicio.setDateFormatString("yyyy-MM-dd"); // Formato para la base de datos
        jdFechaInicio.setPreferredSize(new Dimension(150, 25));
        panelFiltros.add(jdFechaInicio);

        panelFiltros.add(new JLabel("Hasta:"));
        jdFechaFin = new JDateChooser();
        jdFechaFin.setDateFormatString("yyyy-MM-dd");
        jdFechaFin.setPreferredSize(new Dimension(150, 25));
        panelFiltros.add(jdFechaFin);

        btnFiltrar = new JButton("Filtrar Registros");
        btnFiltrar.setBackground(colorAzul);
        btnFiltrar.setForeground(Color.WHITE);
        panelFiltros.add(btnFiltrar);

        // --- PANEL CENTRAL: TABLA ---
        String[] columnas = { "ID Factura", "Cliente", "Método Pago", "Asesor", "Valor Servicio", "Comisión Asesor" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            } // Tabla no editable
        };
        tablaReportes = new JTable(modeloTabla);
        tablaReportes.setRowHeight(25);
        tablaReportes.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollTabla = new JScrollPane(tablaReportes);
        scrollTabla.getViewport().setBackground(Color.WHITE);

        // --- PANEL INFERIOR: ACCIONES Y RESUMEN ---
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setOpaque(false);

        // Panel de botones (Izquierda)
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 20));
        panelBotones.setOpaque(false);

        btnExportarExcel = new JButton("Exportar a Excel");
        btnExportarExcel.setBackground(colorVerde);
        btnExportarExcel.setForeground(Color.WHITE);
        btnExportarExcel.setFont(new Font("SansSerif", Font.BOLD, 12));

        btnEliminarInventario = new JButton("Reiniciar Historial Mensual");
        btnEliminarInventario.setBackground(colorRojo);
        btnEliminarInventario.setForeground(Color.WHITE);
        btnEliminarInventario.setFont(new Font("SansSerif", Font.BOLD, 12));

        panelBotones.add(btnExportarExcel);
        panelBotones.add(btnEliminarInventario);

        // Panel de Nómina (Derecha) - Este es el "cuadrito" de suma
        JPanel panelNomina = new JPanel(new GridBagLayout());
        panelNomina.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorAzul, 2),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        panelNomina.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel txtTitulo = new JLabel("TOTAL COMISIONES (NÓMINA):");
        txtTitulo.setFont(new Font("SansSerif", Font.BOLD, 12));
        txtTitulo.setForeground(Color.DARK_GRAY);
        panelNomina.add(txtTitulo, gbc);

        gbc.gridy = 1;
        lblTotalComisiones = new JLabel("$ 0.00");
        lblTotalComisiones.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTotalComisiones.setForeground(colorVerde);
        panelNomina.add(lblTotalComisiones, gbc);

        panelInferior.add(panelBotones, BorderLayout.WEST);
        panelInferior.add(panelNomina, BorderLayout.EAST);

        // Montaje final
        mainPanel.add(panelFiltros, BorderLayout.NORTH);
        mainPanel.add(scrollTabla, BorderLayout.CENTER);
        mainPanel.add(panelInferior, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }
}