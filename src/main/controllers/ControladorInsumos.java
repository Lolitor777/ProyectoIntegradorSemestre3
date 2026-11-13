package main.controllers;

import java.awt.Color;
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
        actualizarEstadoBoton(); // Estado inicial: REGISTRAR

        this.vista.guardarButton.addActionListener(e -> guardarInsumo());
        this.vista.eliminarButton.addActionListener(e -> eliminarSeleccionado());

        // Listener para cargar datos al seleccionar fila y cambiar botón
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                if (vista.tabla.getSelectedRow() != -1) {
                    cargarDatosSeleccionado();
                }
                actualizarEstadoBoton();
            }
        });
    }

    private void actualizarEstadoBoton() {
        boolean haySeleccion = vista.tabla.getSelectedRow() != -1;
        vista.guardarButton.setText(haySeleccion ? "ACTUALIZAR" : "REGISTRAR");
        vista.guardarButton.setBackground(haySeleccion ? new Color(60, 170, 100) : new Color(125, 170, 203));
    }

    private void guardarInsumo() {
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

            boolean exito;
            if (vista.tabla.getSelectedRow() != -1) {
                // MODO ACTUALIZAR
                int id = (int) vista.tabla.getValueAt(vista.tabla.getSelectedRow(), 0);
                exito = insumoDao.actualizarInsumo(vista, id, nombre, stock, precio);
            } else {
                // MODO REGISTRAR
                exito = insumoDao.registrarInsumo(vista, nombre, stock, precio);
            }

            if (exito) {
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
                limpiarCampos();
                refrescarTabla(); 
            }
        }
    }

    private void cargarDatosSeleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila != -1) {
            vista.nombreField.setText((String) vista.tabla.getValueAt(fila, 1));
            vista.cantidadField.setText(String.valueOf(vista.tabla.getValueAt(fila, 2)));
            vista.precioField.setText(String.valueOf(vista.tabla.getValueAt(fila, 3)));
        }
    }

    private void limpiarCampos() {
        vista.nombreField.setText("");
        vista.cantidadField.setText("");
        vista.precioField.setText("");
        vista.tabla.clearSelection();
        vista.nombreField.requestFocus();
    }
}