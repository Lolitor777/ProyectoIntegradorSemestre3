package main.controllers;

import java.util.List;
import javax.swing.JOptionPane;
import main.models.dao.InsumosDAO;
import main.views.VistaInsumos;

public class ControladorInsumos {

    private VistaInsumos vista;
    private InsumosDAO insumoDao;

    public ControladorInsumos(VistaInsumos vista) {
        this.vista = vista;
        this.insumoDao = new InsumosDAO();

        refrescarTabla();

        this.vista.registrarButton.addActionListener(e -> registrarInsumo());
        this.vista.eliminarButton.addActionListener(e -> eliminarSeleccionado());
    }

    private void registrarInsumo() {

        if (vista.nombreField.getText().isEmpty() ||
                vista.cantidadField.getText().isEmpty() ||
                vista.precioField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos.");
            return;
        }

        try {

            String nombre = vista.nombreField.getText();
            int stock = Integer.parseInt(vista.cantidadField.getText());
            double precio = Double.parseDouble(vista.precioField.getText());

            if (insumoDao.registrarInsumo(vista, nombre, stock, precio)) {
                limpiarCampos();
                refrescarTabla();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "Cantidad y Precio deben ser valores numéricos.");
        }
    }

    private void refrescarTabla() {

        vista.tableModel.setRowCount(0);

        List<Object[]> lista = insumoDao.listarInsumos(vista);

        for (Object[] fila : lista) {
            vista.tableModel.addRow(fila);
        }
    }

    public void eliminarSeleccionado() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Por favor, seleccione un insumo de la tabla para eliminar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) vista.tabla.getValueAt(fila, 0);
        String nombre = (String) vista.tabla.getValueAt(fila, 1);

        int confirmar = JOptionPane.showConfirmDialog(vista, "¿Está seguro de eliminar el insumo: " + nombre + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmar == JOptionPane.YES_OPTION) {
            if (insumoDao.eliminarInsumo(vista, id)) {
                refrescarTabla(); 
            }
        }
    }

    private void limpiarCampos() {
        vista.nombreField.setText("");
        vista.cantidadField.setText("");
        vista.precioField.setText("");
        vista.nombreField.requestFocus();
    }
}