package main.models.dao;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

import main.config.DatabaseConnection;
import main.views.VistaGenerarServicio;

public class MetodoPagoDAO {

    public Map<String, Number> consultarCosto(String nombrePago){
        
        String sql = "SELECT id_pago, comision_pago FROM metodo_pago WHERE tipo_pago = ?";
        Map<String, Number> detalleMetodoPago = new HashMap<>();

        try (Connection con = DatabaseConnection.getConnection()) {
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombrePago);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                detalleMetodoPago.put("id_pago", rs.getInt("id_pago"));
                detalleMetodoPago.put("comision_pago", rs.getDouble("comision_pago"));

                return detalleMetodoPago;
            }         
        }
        catch (SQLException ex) {
            System.out.println(ex);
        }

        return null;
    }
    
    public void cargarMetodosPago(VistaGenerarServicio vista) {
        String sql = "SELECT tipo_pago FROM metodo_pago";
        vista.cbMetodosPago.removeAllItems();
        vista.cbMetodosPago.addItem("Seleccione método de pago...");

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbMetodosPago.addItem(rs.getString("tipo_pago"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al cargar métodos de nombrePago: " + ex.getMessage());
        }
    }
}
