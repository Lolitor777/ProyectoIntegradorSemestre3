package main.models.dao;

import java.sql.*;// Importa todas las clases necesarias para manejar la conexión y consultas a la base de datos.  
import java.util.ArrayList;// Importa la clase ArrayList para manejar listas dinámicas de objetos.
import java.util.List; // Importa la interfaz List para definir tipos de listas más generales.

import javax.swing.JOptionPane; // Importa la clase JOptionPane para mostrar mensajes de diálogo al usuario.

import main.config.DatabaseConnection; // Importa la clase DatabaseConnection que se encarga de establecer la conexión con la base de datos.
import main.views.VistaGenerarServicio;// Importa la clase VistaGenerarServicio para interactuar con la vista de generación de servicios. 
import main.views.VistaInsumos; // Importa la clase VistaInsumos para interactuar con la vista de insumos.

public class InsumosDAO {

    // Carga los nombres de todos los insumos en el combo box de la vista de generar servicios.
    public void cargarInsumos(VistaGenerarServicio vista) {
        String sql = "SELECT nombre FROM insumos";

        // Resetear el combo box y agregar la opción por defecto.
        vista.cbInsumos.removeAllItems();
        vista.cbInsumos.addItem("Seleccione un insumo...");

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            // Recorre cada fila del resultado y agrega el nombre del insumo al combo box.
            while (rs.next()) {
                vista.cbInsumos.addItem(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            // Si hay un error de base de datos, lo imprime en la consola.
            System.err.println("Error al cargar insumos: " + ex.getMessage());
        }
    }

    // Devuelve la lista de insumos para mostrarla en la tabla de la vista de insumos.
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

    // Inserta un nuevo insumo en la tabla insumos.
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

    // Elimina un insumo por su id.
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
}
