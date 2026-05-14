package main.views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class InventarioView extends JFrame{
    
  // Definimos los componentes como públicos para que el Controller los vea
    public JTable jtInventario;
    public JScrollPane scrollPane;
    public JButton btnActualizar, btnEliminar, btnRegresar;
    public JTextField txtNombre, txtCantidad, txtPrecio;
    public JLabel lblTitulo;

    public InventarioView() {
        setTitle("Control de Insumos - SGS");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Panel Superior: Título ---
        lblTitulo = new JLabel("GESTIÓN DE INVENTARIO E INSUMOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(lblTitulo, BorderLayout.NORTH);

        // --- Centro: La Tabla ---
        // Definimos las columnas
        String[] columnas = {"ID", "Nombre del Insumo", "Stock Actual", "Precio Unitario"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        jtInventario = new JTable(modelo);
        scrollPane = new JScrollPane(jtInventario);
        add(scrollPane, BorderLayout.CENTER);

        // --- Panel Lateral: Formulario y Botones ---
        JPanel panelDerecho = new JPanel(new GridLayout(10, 1, 5, 5));
        panelDerecho.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelDerecho.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelDerecho.add(txtNombre);

        panelDerecho.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField();
        panelDerecho.add(txtCantidad);

        panelDerecho.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        panelDerecho.add(txtPrecio);

        btnActualizar = new JButton("Actualizar Stock");
        btnEliminar = new JButton("Eliminar Insumo");
        btnRegresar = new JButton("Menú Principal");

        panelDerecho.add(new JLabel("")); // Espacio
        panelDerecho.add(btnActualizar);
        panelDerecho.add(btnEliminar);
        panelDerecho.add(btnRegresar);

        add(panelDerecho, BorderLayout.EAST);
    }
}
