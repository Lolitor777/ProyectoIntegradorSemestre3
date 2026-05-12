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
                p.setDireccion(rs.getString("direccion"));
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
}
