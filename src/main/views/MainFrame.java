package main.views;

import javax.swing.*;
import java.awt.*;
import main.models.dao.InsumoDAO;
import main.controllers.InventarioController;

public class MainFrame extends JFrame {
   
    private JButton btnInsumos, btnServicios, btnFacturas, btnRegistrarEmp;
    private JPanel panelMenu;
    private JLabel lblTitulo;

    public MainFrame() {
        setTitle("SGS - Sistema de Gestión de Belleza");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initComponents(); 

        // Conectar el evento del botón
        if (btnInsumos != null) { 
            btnInsumos.addActionListener(e -> abrirInventario());
        }
    }

    private void initComponents() {
        // --- Encabezado ---
        lblTitulo = new JLabel("PANEL PRINCIPAL - CONTROL OPERATIVO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // --- Cuerpo (Menú de Botones) ---
        panelMenu = new JPanel(new GridLayout(2, 2, 20, 20));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        btnInsumos = crearBoton("Control de Insumos", new Color(255, 204, 204));
        btnServicios = crearBoton("Generar Servicio", new Color(204, 229, 255));
        btnFacturas = crearBoton("Facturación", new Color(229, 204, 255));
        btnRegistrarEmp = crearBoton("Registrar Empleado", new Color(204, 255, 204));

        panelMenu.add(btnInsumos);
        panelMenu.add(btnServicios);
        panelMenu.add(btnFacturas);
        panelMenu.add(btnRegistrarEmp);

        add(panelMenu, BorderLayout.CENTER);
    }

    /**
     * Este es el método que une todo. 
     * Crea la vista, el DAO y los entrega al controlador.
     */
    public void abrirInventario() {
        try {
            // 1. Creamos la vista (la que ya limpiamos de categorías)
            VistaInsumos vistaInv = new VistaInsumos(); 
            
            // 2. Creamos el DAO (el que ya tiene los nombres de tabla correctos)
            InsumoDAO daoInv = new InsumoDAO();
            
            // 3. El controlador toma el mando y conecta el botón Registrar
            new InventarioController(vistaInv, daoInv);
            
            // 4. Mostramos la ventana
            vistaInv.setVisible(true);
            vistaInv.setLocationRelativeTo(null); 
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al abrir inventario: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setBackground(color);
        boton.setFont(new Font("Arial", Font.BOLD, 16));
        boton.setFocusPainted(false);
        return boton;
    }
}