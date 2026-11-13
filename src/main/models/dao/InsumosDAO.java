package main.models.dao;

import java.sql.*;// Importa todas las clases necesarias para manejar la conexión y consultas a la base de datos.  
import java.util.ArrayList;
import java.util.List; 

import javax.swing.JOptionPane; 

import main.config.DatabaseConnection; 
import main.views.VistaGenerarServicio;
import main.views.VistaInsumos; 

public class InsumosDAO {

    public void cargarInsumos(VistaGenerarServicio vista) {
        String sql = "SELECT nombre FROM insumos";

        vista.cbInsumos.removeAllItems();
        vista.cbInsumos.addItem("Seleccione un insumo...");

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbInsumos.addItem(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            // Si hay un error de base de datos, lo imprime en la consola.
            System.err.println("Error al cargar insumos: " + ex.getMessage());
        }
    }

    public List<Object[]> listarInsumos(VistaInsumos vista) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id_insumo, nombre, costo, stock FROM insumos";

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            // Cada fila del result set se convierte en un arreglo de objetos.
            while (rs.next()) {
                Object[] fila = {
                        rs.getInt("id_insumo"),
                        rs.getString("nombre"),
                        rs.getInt("stock"),
                        rs.getDouble("costo")
                };
                lista.add(fila);
            }
        } catch (SQLException e) {
            // Si ocurre un error, se muestra un mensaje en pantalla.
            JOptionPane.showMessageDialog(vista, "Error al listar insumos: " + e.getMessage());
        }
        return lista;
    }


    public boolean registrarInsumo(VistaInsumos vista, String nombre, int stock, double costo) {
        String sql = "INSERT INTO insumos (nombre, costo, stock) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Asigna los valores a los parámetros del query.
            ps.setString(1, nombre);
            ps.setDouble(2, costo);
            ps.setInt(3, stock);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Insumo registrado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al registrar: " + e.getMessage());
        }
        return false;
    }

   
    public boolean eliminarInsumo(VistaInsumos vista, int idInsumo) {
        String sql = "DELETE FROM insumos WHERE id_insumo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idInsumo);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Insumo eliminado.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar: " + e.getMessage());
        }
        return false;
    }

    public boolean actualizarInsumo(VistaInsumos vista, int idInsumo, String nombre, int stock, double costo) {
        String sql = "UPDATE insumos SET nombre = ?, costo = ?, stock = ? WHERE id_insumo = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setDouble(2, costo);
            ps.setInt(3, stock);
            ps.setInt(4, idInsumo);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Insumo actualizado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + e.getMessage());
        }
        return false;
    }
}
