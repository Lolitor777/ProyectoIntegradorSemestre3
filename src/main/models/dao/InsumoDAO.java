package main.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import main.config.DatabaseConnection;
import main.models.Insumo;

public class InsumoDAO {
   // Instancia de la conexión
    DatabaseConnection connection = new DatabaseConnection();

    // 1. Método para listar todos los insumos (SELECT)
    public List<Insumo> listarInsumos() {
        // SQL basado en tu captura de pantalla de MySQL
        String sql = "SELECT id, nombre, cantidad, precio FROM insumos";
        List<Insumo> lista = new ArrayList<>();
        
        try (Connection con = connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Insumo ins = new Insumo();
                // Mapeo directo de columnas de DB a atributos de Java
                ins.setIdInsumo(rs.getInt("id"));
                ins.setNombre(rs.getString("nombre"));
                ins.setStock(rs.getInt("cantidad")); // Columna 'cantidad' -> variable stock
                ins.setCosto(rs.getDouble("precio"));  // Columna 'precio' -> variable costo
                lista.add(ins);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar insumos: " + e.getMessage());
        }
        return lista;
    }

    // 2. Método para insertar un nuevo insumo (INSERT)
    public boolean registrarInsumo(Insumo ins) {
        // Solo insertamos nombre, cantidad y precio. El ID es autoincremental en tu DB.
        String sql = "INSERT INTO insumos (nombre, cantidad, precio) VALUES (?, ?, ?)";
        
        try (Connection con = connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, ins.getNombre());
            ps.setInt(2, ins.getStock()); // Enviamos stock a la columna 'cantidad'
            ps.setDouble(3, ins.getCosto()); // Enviamos costo a la columna 'precio'
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar insumo: " + e.getMessage());
            return false;
        }
    }

    // 3. Método para actualizar un insumo (UPDATE)
    public boolean actualizarInsumo(Insumo ins) {
        String sql = "UPDATE insumos SET nombre = ?, cantidad = ?, precio = ? WHERE id = ?";
        try (Connection con = connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, ins.getNombre());
            ps.setInt(2, ins.getStock());
            ps.setDouble(3, ins.getCosto());
            ps.setInt(4, ins.getIdInsumo());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    // 4. Método para eliminar un insumo (DELETE)
    public boolean eliminarInsumo(int id) {
        String sql = "DELETE FROM insumos WHERE id = ?";
        try (Connection con = connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}