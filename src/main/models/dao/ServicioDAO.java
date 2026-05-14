package main.models.dao;

import java.sql.*;

import javax.swing.JOptionPane;

import main.config.DatabaseConnection;
import main.models.Servicio;
import main.views.VistaCatalogoServicios;
import main.views.VistaGenerarServicio;

public class ServicioDAO {

    public boolean registrarServicio(Servicio s) {
        String query = "INSERT INTO servicios (nombre, precio, comision_servicio) VALUES (?, ?, ?)";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(query)) {
            ps.setString(1, s.getNombre());
            ps.setDouble(2, s.getPrecio());
            ps.setInt(3, s.getComisionServicio());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Servicio registrado.");
            return true;

        } catch (SQLException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + ex.getMessage());
        }

        return true;
    }

    public boolean actualizarServicio(Servicio s, String nombreServicioAEditar, VistaCatalogoServicios vista) {

        String sql = "UPDATE servicios SET nombre=?, precio=?, comision_servicio=? WHERE nombre=?";
        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getNombre());
            ps.setDouble(2, s.getPrecio());
            ps.setInt(3, s.getComisionServicio());
            ps.setString(4, nombreServicioAEditar);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(vista, "Servicio actualizado correctamente.");
            return true;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
            return false;
        }
    }

    public void cargarDatosTabla(VistaCatalogoServicios vista) {

        vista.modeloTabla.setRowCount(0);
        String query = "SELECT nombre, precio, comision_servicio FROM servicios";

        try (Connection con = DatabaseConnection.getConnection();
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

    public void eliminarServicio(VistaCatalogoServicios vista) {

        int fila = vista.tablaServicios.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un servicio de la tabla.");
            return;
        }

        String nombre = vista.modeloTabla.getValueAt(fila, 0).toString();
        int confirmar = JOptionPane.showConfirmDialog(vista, "¿Desea eliminar el servicio: " + nombre + "?");

        if (confirmar == JOptionPane.YES_OPTION) {
            try (Connection con = DatabaseConnection.getConnection()) {

                String sql = "DELETE FROM servicios WHERE nombre = ?";  
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, nombre);
                ps.executeUpdate();
                
                JOptionPane.showMessageDialog(vista, "Servicio eliminado.");
                
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(vista, "Error al eliminar: " + "No puedes eliminar servicios que ya estan alojados en facturas existentes. Para lograr esto, debes eliminar todos los registros del módulo 'Reportes'.");
            }
        }
    }

    public void cargarServicios(VistaGenerarServicio vista) {
        String sql = "SELECT nombre FROM servicios";
        vista.cbServicios.removeAllItems();
        vista.cbServicios.addItem("Seleccione un servicio...");

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbServicios.addItem(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al cargar servicios: " + ex.getMessage());
        }
    }
}
