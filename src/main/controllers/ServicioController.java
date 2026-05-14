package main.controllers;

import javax.swing.JOptionPane;


import main.models.Servicio;
import main.models.dao.ServicioDAO;
import main.views.VistaCatalogoServicios;

public class ServicioController {

    private VistaCatalogoServicios vista;
    private boolean esModoEdicion = false;
    private String nombreServicioAEditar = "";
    private ServicioDAO serDAO;

    public ServicioController(VistaCatalogoServicios vista) {
        this.vista = vista;
        this.serDAO = new ServicioDAO();
        
        serDAO.cargarDatosTabla(vista);

        this.vista.btnGuardar.addActionListener(e -> {
            if (esModoEdicion) {
                actualizarServicio();
            } else {
                registrarServicio();
            }
        });

        this.vista.btnVolver.addActionListener(e -> vista.dispose());
        this.vista.btnEliminar.addActionListener(e -> eliminarServicio());
        this.vista.btnEditar.addActionListener(e -> prepararEdicion());
    }

    public VistaCatalogoServicios getVista() {
        return this.vista;
    }

    public void setVista(VistaCatalogoServicios vista) {
        this.vista = vista;
    }

    private void registrarServicio() {
        Servicio servicio = new Servicio();

        servicio.setNombre(vista.txtNombreServicio.getText());
        servicio.setPrecio(Double.parseDouble(vista.txtPrecio.getText()));
        servicio.setComisionServicio(Integer.parseInt(vista.txtComision.getText()));

        boolean res = serDAO.registrarServicio(servicio);

        if (res) {
            limpiarCampos();
            serDAO.cargarDatosTabla(vista);
        }
    }

    private void prepararEdicion() {

        int fila = vista.tablaServicios.getSelectedRow();
        if (fila != -1) {
            nombreServicioAEditar = vista.modeloTabla.getValueAt(fila, 0).toString();
            vista.txtNombreServicio.setText(nombreServicioAEditar);
            vista.txtPrecio.setText(vista.modeloTabla.getValueAt(fila, 1).toString());
            String comision = vista.modeloTabla.getValueAt(fila, 2).toString().replace("%", "");
            vista.txtComision.setText(comision);

            esModoEdicion = true;
            vista.btnGuardar.setText("Actualizar Servicio");

        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un servicio de la tabla para editar.");
        }
    }

    private void actualizarServicio() {
        Servicio servicio = new Servicio();
        servicio.setNombre(vista.txtNombreServicio.getText());
        servicio.setPrecio(Double.parseDouble(vista.txtPrecio.getText()));
        servicio.setComisionServicio(Integer.parseInt(vista.txtComision.getText()));

        boolean res = serDAO.actualizarServicio(servicio, nombreServicioAEditar, vista);

        if (res) {
            esModoEdicion = false;
            vista.btnGuardar.setText("Guardar Servicio");
            limpiarCampos();
            serDAO.cargarDatosTabla(vista);
        }
    }

    private void limpiarCampos() {
        vista.txtNombreServicio.setText("");
        vista.txtPrecio.setText("");
        vista.txtComision.setText("");
    }

    private void eliminarServicio() {
        serDAO.eliminarServicio(vista);
        limpiarCampos();
        serDAO.cargarDatosTabla(vista);
    }
}

