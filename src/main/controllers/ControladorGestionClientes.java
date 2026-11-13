package main.controllers;

import java.util.List;
import javax.swing.JOptionPane;
import main.models.dao.PersonaDAO;
import main.views.VistaGestionClientes;

public class ControladorGestionClientes {

    private VistaGestionClientes vista;
    private PersonaDAO personaDao;

    public ControladorGestionClientes(VistaGestionClientes vista) {
        this.vista = vista;
        this.personaDao = new PersonaDAO();

        refrescarTabla();

        this.vista.registrarButton.addActionListener(e -> registrarCliente());
        this.vista.actualizarButton.addActionListener(e -> actualizarCliente());
        this.vista.eliminarButton.addActionListener(e -> eliminarSeleccionado());
        this.vista.limpiarButton.addActionListener(e -> limpiarCampos());

        // Listener para cargar datos al seleccionar fila
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && vista.tabla.getSelectedRow() != -1) {
                cargarDatosSeleccionado();
            }
        });
    }

    private void registrarCliente() {
        String nombre = vista.nombreField.getText().trim();
        String telefono = vista.telefonoField.getText().trim();
        String correo = vista.correoField.getText().trim();
        String direccion = vista.direccionField.getText().trim();

        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Nombre, Teléfono y Correo son obligatorios.");
            return;
        }

        if (personaDao.registrarCliente(vista, nombre, telefono, correo, direccion)) {
            limpiarCampos();
            refrescarTabla();
        }
    }

    private void actualizarCliente() {
        int fila = vista.tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un cliente de la tabla para actualizar.");
            return;
        }

        int id = (int) vista.tabla.getValueAt(fila, 0);
        String nombre = vista.nombreField.getText().trim();
        String telefono = vista.telefonoField.getText().trim();
        String correo = vista.correoField.getText().trim();
        String direccion = vista.direccionField.getText().trim();

        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Nombre, Teléfono y Correo son obligatorios.");
            return;
        }

        if (personaDao.actualizarCliente(vista, id, nombre, telefono, correo, direccion)) {
            limpiarCampos();
            refrescarTabla();
        }
    }

    private void refrescarTabla() {
        vista.tableModel.setRowCount(0);

        List<Object[]> lista = personaDao.listarClientes(vista);

        for (Object[] fila : lista) {
            vista.tableModel.addRow(fila);
        }
    }

    private void eliminarSeleccionado() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Por favor, seleccione un cliente de la tabla para eliminar.", "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int id = (int) vista.tabla.getValueAt(fila, 0);
        String nombre = (String) vista.tabla.getValueAt(fila, 1);

        int confirmar = JOptionPane.showConfirmDialog(vista, "¿Está seguro de eliminar el cliente: " + nombre + "?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmar == JOptionPane.YES_OPTION) {
            if (personaDao.eliminarCliente(vista, id)) {
                limpiarCampos();
                refrescarTabla();
            }
        }
    }

    private void cargarDatosSeleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila != -1) {
            vista.nombreField.setText((String) vista.tabla.getValueAt(fila, 1));
            vista.telefonoField.setText((String) vista.tabla.getValueAt(fila, 2));
            vista.correoField.setText((String) vista.tabla.getValueAt(fila, 3));
            vista.direccionField.setText((String) vista.tabla.getValueAt(fila, 4));
        }
    }

    private void limpiarCampos() {
        vista.nombreField.setText("");
        vista.telefonoField.setText("");
        vista.correoField.setText("");
        vista.direccionField.setText("");
        vista.tabla.clearSelection();
        vista.nombreField.requestFocus();
    }
}