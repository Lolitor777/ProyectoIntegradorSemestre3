package main.models.dao;

import main.config.DatabaseConnection;
import main.models.Persona;
import main.views.VistaGenerarServicio;
import main.views.VistaReportes;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

public class PersonaDAO {

    public Map<String, String> consultarClientePorTelefono(VistaGenerarServicio vista, int idClienteActual,
            String telefono) {

        String sql = "SELECT id_persona, nombre_persona, correo_electronico, direccion FROM personas WHERE telefono = ? AND id_rol = 3";
        Map<String, String> cliente = new HashMap<>();

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, telefono);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                } else {
                    cliente.put("id", rs.getString("id_persona"));
                    cliente.put("nombre", rs.getString("nombre_persona"));
                    cliente.put("correo", rs.getString("correo_electronico"));
                    cliente.put("direccion", rs.getString("direccion"));

                    JOptionPane.showMessageDialog(vista, "Cliente encontrado!");
                }
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar cliente: ");
        }

        return cliente;
    }

    public boolean registrarAdministrador(String nombre, String telefono, String correo, String contrasenia,
            String direccion) {
        String sql = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol, password) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.setString(4, direccion);
            ps.setInt(5, 1);
            ps.setString(6, contrasenia);

            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Registro completado con éxito.");    
            }

        } catch (SQLException e) {
            System.err.println("Error al registrar administrador: " + e.getMessage());
            return false;
        }
        return true;
    }

    public Persona validarUsuario(String correo, String pass) {
        Persona persona = null;

        String sql = "SELECT * FROM personas WHERE correo_electronico = ? AND password = ?";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, correo);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                persona = new Persona();
                persona.setIdPersona(rs.getInt("id_persona"));
                persona.setNombrePersona(rs.getString("nombre_persona"));
                persona.setIdRol(rs.getInt("id_rol"));
                persona.setCorreoElectronico(rs.getString("correo_electronico"));
                persona.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            System.err.println("Error en la validación de credenciales: " + e.getMessage());
        }
        return persona;
    }

    public boolean registrarAsesor(Persona p) {
        String sql = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol, password) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, p.getNombrePersona());
            ps.setString(2, p.getTelefono());
            ps.setString(3, p.getCorreoElectronico());
            ps.setString(4, p.getDireccion());
            ps.setInt(5, p.getIdRol());
            ps.setString(6, p.getPassword());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.err.println("Error al registrar asesor: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarPersona(int id) {
        String sql = "DELETE FROM personas WHERE id_persona = ?";
        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public List<Persona> listarAsesores() {
        List<Persona> lista = new ArrayList<>();
        // Aseguramos que la consulta pida el id_rol explícitamente
        String sql = "SELECT p.*, r.nombre_rol FROM personas p " +
                "INNER JOIN roles r ON p.id_rol = r.id_rol " +
                "WHERE p.id_rol = 2";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Persona p = new Persona();
                p.setIdPersona(rs.getInt("id_persona"));
                p.setNombrePersona(rs.getString("nombre_persona"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreoElectronico(rs.getString("correo_electronico"));

                // --- ESTA ES LA LÍNEA QUE FALTABA ---
                p.setIdRol(rs.getInt("id_rol"));
                // ------------------------------------

                // Seguimos usando el campo dirección temporalmente para el nombre del rol en la
                // tabla
                p.setDireccion(rs.getString("nombre_rol"));

                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public void cargarComboAsesoresGenerarServicio(VistaGenerarServicio vista) {
        String sql = "SELECT nombre_persona FROM personas WHERE id_rol = 2";

        vista.cbAsesores.removeAllItems();
        vista.cbAsesores.addItem("Seleccione un asesor...");

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vista.cbAsesores.addItem(rs.getString("nombre_persona"));
            }

        } catch (SQLException ex) {
            System.err.println("Error al cargar asesores: " + ex.getMessage());
        }
    }

    public void cargarComboAsesoresReportes(VistaReportes vista) {
        String sql = "SELECT nombre_persona FROM personas WHERE id_rol = 2";

        vista.cbAsesores.removeAllItems();
        vista.cbAsesores.addItem("Seleccione un asesor...");

        try (Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vista.cbAsesores.addItem(rs.getString("nombre_persona"));
            }

        } catch (SQLException ex) {
            System.err.println("Error al cargar asesores: " + ex.getMessage());
        }
    }

    public int obtenerIdAsesor(String asesor) {

        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT id_persona FROM personas WHERE nombre_persona = ?");

            ps.setString(1, asesor);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id_asesor = rs.getInt("id_persona");
                return id_asesor;
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return 0;
    }
}
