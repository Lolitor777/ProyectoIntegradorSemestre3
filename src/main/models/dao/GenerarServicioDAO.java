package main.models.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

import main.config.DatabaseConnection;
import main.views.VistaGenerarServicio;

public class GenerarServicioDAO {

    private PersonaDAO pDAO;

    public GenerarServicioDAO() {
        this.pDAO = new PersonaDAO();
    }

    public int verificarOInsertarCliente(VistaGenerarServicio vista, int idClienteActual, String nombre, String tel,
            String correo, String dir) {

        String sqlCheck = "SELECT id_persona FROM personas WHERE telefono = ?";
        String sqlInsert = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol) VALUES (?, ?, ?, ?, 3)";

        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setString(1, tel);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                idClienteActual = rs.getInt("id_persona");
                JOptionPane.showMessageDialog(vista, "El cliente ya está registrado. Puede proceder con el servicio.");
                return idClienteActual;

            } else {
                PreparedStatement psIns = con.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS);
                psIns.setString(1, nombre);
                psIns.setString(2, tel);
                psIns.setString(3, correo);
                psIns.setString(4, dir);
                psIns.executeUpdate();

                ResultSet rsKeys = psIns.getGeneratedKeys();
                if (rsKeys.next()) {
                    idClienteActual = rsKeys.getInt(1);
                }

                JOptionPane.showMessageDialog(vista, "Cliente registrado exitosamente.");

            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error en la base de datos: " + ex.getMessage());
        }
        return idClienteActual;
    }
    

    public Map<String, Number> consultarDatosServicio(VistaGenerarServicio vista, String servicio, String asesor) {

        String sql = "SELECT id_servicio, precio, comision_servicio FROM servicios WHERE nombre = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(sql);
            Map<String, Number> detalleServicio = new HashMap<>();

            ps.setString(1, servicio);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double precio = rs.getDouble("precio");
                double comision = (precio * rs.getInt("comision_servicio")) / 100;

                detalleServicio.put("id_servicio", rs.getInt("id_servicio"));
                detalleServicio.put("precio", precio);
                detalleServicio.put("comision", comision);

                int id_asesor = pDAO.obtenerIdAsesor(asesor);

                if (id_asesor != 0) {
                    detalleServicio.put("id_asesor", id_asesor);
                }

                return detalleServicio;
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        return null;
    }

    public Map<String, Number> consultarCostoInsumo(VistaGenerarServicio vista, String insumo, String cantStr) {

        String sql = "SELECT costo FROM insumos WHERE nombre = ?";
        Map<String, Number> detalleInsumo = new HashMap<>();

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, insumo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int cantidad = Integer.parseInt(cantStr);
                double costo = rs.getDouble("costo") * cantidad;

                detalleInsumo.put("cantidad", cantidad);
                detalleInsumo.put("costo", costo);

                return detalleInsumo;
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error en insumo: " + ex.getMessage());
        }

        return null;
    }
}
