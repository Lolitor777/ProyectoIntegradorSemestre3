package main.controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import javax.swing.JOptionPane;

import main.views.VistaCatalogoServicios;

public class ServicioController {

    private VistaCatalogoServicios vista;
    // Datos de conexión (Ajustar según tu entorno)
    private final String URL = "jdbc:mysql://localhost:3306/sgpeluqueria";
    private final String USER = "root";
    private final String PASS = "Carvajal.1539";

    private boolean esModoEdicion = false;
    private String nombreServicioAEditar = "";

    public ServicioController(VistaCatalogoServicios vista) {
        this.vista = vista;
        cargarDatosTabla();

        this.vista.btnGuardar.addActionListener(e -> {
            if (esModoEdicion) {
                actualizarServicio();
            } else {
                registrarServicio();
            }
        });

        // BOTÓN VOLVER: Cierra solo esta ventana
        this.vista.btnVolver.addActionListener(e -> vista.dispose());

        this.vista.btnEliminar.addActionListener(e -> eliminarServicio());

        // Acción Editar (Carga los datos al formulario)
        this.vista.btnEditar.addActionListener(e -> prepararEdicion());

    }

    private void registrarServicio() {
        String query = "INSERT INTO servicios (nombre, precio, comision_servicio) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, vista.txtNombreServicio.getText());
            ps.setDouble(2, Double.parseDouble(vista.txtPrecio.getText()));
            ps.setInt(3, Integer.parseInt(vista.txtComision.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Servicio registrado en la base de datos.");
            limpiarCampos();
            cargarDatosTabla(); // Refrescar la tabla

        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + ex.getMessage());
        }
    }

    private void prepararEdicion() {
        int fila = vista.tablaServicios.getSelectedRow();
        if (fila != -1) {
            nombreServicioAEditar = vista.modeloTabla.getValueAt(fila, 0).toString();
            vista.txtNombreServicio.setText(nombreServicioAEditar);
            vista.txtPrecio.setText(vista.modeloTabla.getValueAt(fila, 1).toString());
            // Eliminamos el "%" para poder parsear el número
            String comision = vista.modeloTabla.getValueAt(fila, 2).toString().replace("%", "");
            vista.txtComision.setText(comision);
            
            esModoEdicion = true;
            vista.btnGuardar.setText("Actualizar Servicio");
        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un servicio de la tabla para editar.");
        }
    }

    private void actualizarServicio() {
        String sql = "UPDATE servicios SET nombre=?, precio=?, comision_servicio=? WHERE nombre=?";
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, vista.txtNombreServicio.getText());
            ps.setDouble(2, Double.parseDouble(vista.txtPrecio.getText()));
            ps.setInt(3, Integer.parseInt(vista.txtComision.getText()));
            ps.setString(4, nombreServicioAEditar);
            
            ps.executeUpdate();
            JOptionPane.showMessageDialog(vista, "Servicio actualizado correctamente.");
            
            // Resetear estado
            esModoEdicion = false;
            vista.btnGuardar.setText("Guardar Servicio");
            limpiarCampos();
            cargarDatosTabla();
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
        }
    }

    private void cargarDatosTabla() {
        vista.modeloTabla.setRowCount(0);
        String query = "SELECT nombre, precio, comision_servicio FROM servicios";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                Object[] fila = {
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("comision_servicio") + "%"
                };
                vista.modeloTabla.addRow(fila);
            }
        } catch (SQLException ex) {
            // En lugar de solo System.err, avisamos al usuario
            JOptionPane.showMessageDialog(vista,
                    "No se pudieron cargar los servicios. Verifique la conexión a la base de datos.\n"
                            + ex.getMessage(),
                    "Error de Conexión",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        vista.txtNombreServicio.setText("");
        vista.txtPrecio.setText("");
        vista.txtComision.setText("");
    }

    private void eliminarServicio() {
        int fila = vista.tablaServicios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un servicio de la tabla.");
            return;
        }

        String nombre = vista.modeloTabla.getValueAt(fila, 0).toString();
        int confirmar = JOptionPane.showConfirmDialog(vista, "¿Desea eliminar el servicio: " + nombre + "?");

        if (confirmar == JOptionPane.YES_OPTION) {
            try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
                String sql = "DELETE FROM servicios WHERE nombre = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, nombre);
                ps.executeUpdate();
                limpiarCampos();
                cargarDatosTabla(); 
                JOptionPane.showMessageDialog(vista, "Servicio eliminado.");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar: " + ex.getMessage());
            }
        }
    }

}
