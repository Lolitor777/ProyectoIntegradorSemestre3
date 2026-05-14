package main.models.dao;

import java.sql.*;

import javax.swing.JOptionPane;

import main.config.DatabaseConnection;
import main.views.VistaGenerarServicio;

public class FacturaDAO {


    public int guardarFacturaBD(
        VistaGenerarServicio vista, 
        int contadorServicios, 
        int idClienteActual,
        double bruto,
        double totalComisionesAsesor,
        int idServicioActual,
        int idAsesorActual,
        int idPago
    ) {    
       
        try (Connection con = DatabaseConnection.getConnection()) {        

            String sql = "INSERT INTO facturas (fecha, total_factura, comision_asesor, id_servicio, id_persona, id_asesor, id_metodo_pago) VALUES (NOW(),?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setDouble(1, bruto);
            ps.setDouble(2, totalComisionesAsesor);
            ps.setInt(3, idServicioActual);
            ps.setInt(4, idClienteActual);
            ps.setInt(5, idAsesorActual);
            ps.setInt(6, idPago);

            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                int folio = rs.getInt(1);
                JOptionPane.showMessageDialog(vista, "Factura #" + folio + " registrada.");
                return folio;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return 0;
    }

}
