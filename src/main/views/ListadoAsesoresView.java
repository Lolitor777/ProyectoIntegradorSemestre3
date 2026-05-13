package main.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ListadoAsesoresView extends JDialog {
    public JTable tablaAsesores;
    public DefaultTableModel modelo;
    public JButton btnEliminar, btnNuevo;

    public ListadoAsesoresView(Frame parent) {
        super(parent, "Gestión de Asesores", true);
        setSize(700, 450);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(251, 249, 241));

        // Título
        JLabel lblTitulo = new JLabel("Personal Registrado", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Teléfono", "Correo", "Rol"};
        modelo = new DefaultTableModel(columnas, 0);
        tablaAsesores = new JTable(modelo);
        add(new JScrollPane(tablaAsesores), BorderLayout.CENTER);

        // Panel de Botones (Estilo Granate)
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(new Color(251, 249, 241));

        btnNuevo = new JButton("Nuevo Asesor");
        btnEliminar = new JButton("Eliminar Seleccionado");
        
        btnEliminar.setBackground(new Color(206, 38, 38)); // Granate
        btnEliminar.setForeground(Color.WHITE);
        
        panelBotones.add(btnNuevo);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);

        setLocationRelativeTo(parent);
    }
}