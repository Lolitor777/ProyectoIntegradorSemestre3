package main.models.dao;

import java.sql.*;

import main.config.DatabaseConnection;
import main.views.VistaGenerarServicio;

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
            System.err.println("Error al cargar insumos: " + ex.getMessage());
        }
    }
}
