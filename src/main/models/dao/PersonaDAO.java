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
        
        // Al no usar Singleton, abrimos y cerramos la conexión en el método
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
}
