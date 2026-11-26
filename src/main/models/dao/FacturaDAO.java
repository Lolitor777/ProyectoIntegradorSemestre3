package main.models.dao;


import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import main.config.DatabaseConnection;
import main.views.VistaGenerarServicio;
import main.views.VistaReportes;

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
                JOptionPane.showMessageDialog(vista, "Soporte #" + folio + " registrado.");
                return folio;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return 0;
    }

    
    public Map<String, Object> filtrarDatos(VistaReportes vista, String asesor, Date inicio, Date fin) {

        Map<String, Object> datos = new HashMap<>();
        List<Object[]> listaRegistros = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
                "SELECT f.id_factura, f.fecha, c.nombre_persona AS cliente, m.tipo_pago, a.nombre_persona AS asesor, " +
                        "f.total_factura, f.comision_asesor " +
                        "FROM facturas f " +
                        "JOIN personas c ON f.id_persona = c.id_persona " +
                        "JOIN personas a ON f.id_asesor = a.id_persona " +
                        "JOIN metodo_pago m ON f.id_metodo_pago = m.id_pago WHERE 1=1 ");

        if (asesor != null && !asesor.equals("Todos los asesores") && !asesor.trim().isEmpty())
            sql.append(" AND a.nombre_persona = '").append(asesor).append("'");
        if (inicio != null && fin != null) {
            sql.append(" AND f.fecha BETWEEN '").append(new java.sql.Date(inicio.getTime()))
                    .append("' AND '").append(new java.sql.Date(fin.getTime())).append("'");
        }

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql.toString())) {

            double totalComisiones = 0;

            while (rs.next()) {
                Object[] fila = {
                        rs.getInt("id_factura"), 
                        rs.getDate("fecha"),
                        rs.getString("cliente"), 
                        rs.getString("tipo_pago"),
                        rs.getString("asesor"), 
                        rs.getDouble("total_factura"), 
                        rs.getDouble("comision_asesor")
                };

                listaRegistros.add(fila);
                totalComisiones += rs.getDouble("comision_asesor");
            }

            datos.put("registros", listaRegistros);
            datos.put("totalComisiones", totalComisiones);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error: " + e.getMessage());
            return null;
        }

        return datos;
    }

}
