package main.models.dao;

import main.config.DatabaseConnection;
import main.models.Persona;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public List<Persona> listarPersonas() {

        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT * FROM personas";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Persona p = new Persona();
                p.setIdPersona(rs.getInt("id_persona"));
                p.setNombrePersona(rs.getString("nombre_persona"));
                p.setTelefono(rs.getString("telefono"));
                p.setCorreoElectronico(rs.getString("correo_electronico"));
                p.setIdRol(rs.getInt("id_rol"));
                lista.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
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
                "WHERE p.id_rol != 1";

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
}
