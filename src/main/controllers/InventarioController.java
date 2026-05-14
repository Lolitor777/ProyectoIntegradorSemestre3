package main.controllers;

import main.models.Insumo;
import main.models.dao.InsumoDAO;
import main.views.VistaInsumos;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class InventarioController {
    
  private VistaInsumos vista;
    private InsumoDAO dao;

    public InventarioController(VistaInsumos vista, InsumoDAO dao) {
        this.vista = vista;
        this.dao = dao;
        
        // 1. Cargar los datos de MySQL en la tabla al abrir la ventana
        llenarTabla();
        
        // 2. Configurar el evento del botón Registrar
        // Usamos una expresión lambda para llamar al método guardarInsumo
        this.vista.registrarButton.addActionListener(e -> guardarInsumo());
    }

    /**
     * Captura los datos de la vista y los envía al DAO para guardarlos en MySQL.
     */
    private void guardarInsumo() {
        // Validación básica: que no haya campos vacíos
        if (vista.nombreField.getText().isEmpty() || 
            vista.cantidadField.getText().isEmpty() || 
            vista.precioField.getText().isEmpty()) {
            
            JOptionPane.showMessageDialog(vista, "Por favor, completa todos los campos.");
            return;
        }

        try {
            // Creamos el objeto Insumo con los datos de los JTextField
            Insumo nuevo = new Insumo();
            nuevo.setNombre(vista.nombreField.getText());
            nuevo.setStock(Integer.parseInt(vista.cantidadField.getText()));
            nuevo.setCosto(Double.parseDouble(vista.precioField.getText()));

            // Intentamos registrar a través del DAO
            if (dao.registrarInsumo(nuevo)) {
                JOptionPane.showMessageDialog(vista, "¡Insumo registrado correctamente!");
                limpiarCampos(); // Limpiar el formulario
                llenarTabla();   // Refrescar la tabla para mostrar el nuevo dato
            } else {
                JOptionPane.showMessageDialog(vista, "Error: No se pudo guardar en la base de datos.");
            }
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "La cantidad y el precio deben ser valores numéricos.");
        }
    }

    /**
     * Consulta el DAO y actualiza el contenido de la tabla en la vista.
     */
    public void llenarTabla() {
        // Obtenemos el modelo de la tabla de la vista
        DefaultTableModel modelo = (DefaultTableModel) vista.tabla.getModel();
        
        // Limpiamos la tabla para no duplicar datos
        modelo.setRowCount(0);
        
        // Obtenemos la lista desde MySQL
        List<Insumo> lista = dao.listarInsumos();
        
        // Recorremos la lista y añadimos las filas al modelo
        for (Insumo ins : lista) {
            Object[] fila = {
                ins.getIdInsumo(), // ID
                ins.getNombre(),   // Nombre
                ins.getStock(),    // Cantidad (mapeado a 'cantidad' en DB)
                ins.getCosto()     // Precio (mapeado a 'precio' en DB)
            };
            modelo.addRow(fila);
        }
    }

    /**
     * Limpia los cuadros de texto después de un registro exitoso.
     */
    private void limpiarCampos() {
        vista.nombreField.setText("");
        vista.cantidadField.setText("");
        vista.precioField.setText("");
        vista.nombreField.requestFocus(); // Pone el cursor de nuevo en el nombre
    }
}