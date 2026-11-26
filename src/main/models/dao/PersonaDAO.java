package main.models.dao;

import main.config.DatabaseConnection;
import main.models.Persona;
import main.views.VistaGenerarServicio;
import main.views.VistaReportes;
import main.views.VistaGestionClientes;
import main.views.ListadoAsesoresView;

import java.awt.Component;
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
                persona.setTelefono(rs.getString("telefono"));
                persona.setIdRol(rs.getInt("id_rol"));
                persona.setCorreoElectronico(rs.getString("correo_electronico"));
                persona.setDireccion(rs.getString("direccion"));
                persona.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            System.err.println("Error en la validación de credenciales: " + e.getMessage());
        }
        return persona;
    }

    public boolean actualizarDatosPersonales(Component parent, Persona persona, String nombre,
            String telefono, String correo, String direccion) {
        String sql = "UPDATE personas SET nombre_persona = ?, telefono = ?, correo_electronico = ?, direccion = ? "
                + "WHERE id_persona = ?";

        try (Connection con = DatabaseConnection.getConnection()) {
            if (con == null) {
                JOptionPane.showMessageDialog(parent, "No fue posible conectarse con la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, nombre);
                ps.setString(2, telefono);
                ps.setString(3, correo);
                ps.setString(4, direccion);
                ps.setInt(5, persona.getIdPersona());

                if (ps.executeUpdate() > 0) {
                    return true;
                }
            }

            String sqlExiste = "SELECT 1 FROM personas WHERE id_persona = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlExiste)) {
                ps.setInt(1, persona.getIdPersona());
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return true;
                    }
                }
            }

            JOptionPane.showMessageDialog(parent, "No se encontró la cuenta para actualizar.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parent, "No se pudieron actualizar los datos personales: "
                    + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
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

    public List<Object[]> listarPersonal() {
        List<Object[]> lista = new ArrayList<>();
        // Incluye roles 1 (Administrador) y 2 (Asesor)
        String sql = "SELECT p.id_persona, p.nombre_persona, p.telefono, p.correo_electronico, p.direccion, p.id_rol, r.nombre_rol " +
                "FROM personas p " +
                "INNER JOIN roles r ON p.id_rol = r.id_rol " +
                "WHERE p.id_rol IN (1, 2) " +
                "ORDER BY p.nombre_persona";

        try (Connection cn = DatabaseConnection.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] fila = {
                        rs.getInt("id_persona"),
                        rs.getString("nombre_persona"),
                        rs.getString("telefono"),
                        rs.getString("correo_electronico"),
                        rs.getString("direccion"),  // Dirección real
                        rs.getString("nombre_rol"), // Nombre del rol (Administrador/Asesor)
                        rs.getInt("id_rol")         // ID del rol
                };
                lista.add(fila);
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

    // --- NUEVOS MÉTODOS PARA GESTIÓN DE CLIENTES ---
    
    public List<Object[]> listarClientes(VistaGestionClientes vista) {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT id_persona, nombre_persona, telefono, correo_electronico, direccion FROM personas WHERE id_rol = 3 AND telefono != 0000000000 ORDER BY nombre_persona";

        try (Connection con = DatabaseConnection.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Object[] fila = {
                        rs.getInt("id_persona"),
                        rs.getString("nombre_persona"),
                        rs.getString("telefono"),
                        rs.getString("correo_electronico"),
                        rs.getString("direccion")
                };
                lista.add(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    public boolean registrarCliente(VistaGestionClientes vista, String nombre, String telefono, String correo, String direccion) {
        String sql = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol, password) VALUES (?, ?, ?, ?, 3, 'cliente123')";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.setString(4, direccion);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Cliente registrado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al registrar: " + e.getMessage());
        }
        return false;
    }

    public boolean actualizarCliente(VistaGestionClientes vista, int id, String nombre, String telefono, String correo, String direccion) {
        String sql = "UPDATE personas SET nombre_persona = ?, telefono = ?, correo_electronico = ?, direccion = ? WHERE id_persona = ? AND id_rol = 3";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.setString(4, direccion);
            ps.setInt(5, id);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Cliente actualizado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + e.getMessage());
        }
        return false;
    }

    public boolean eliminarCliente(VistaGestionClientes vista, int id) {
        String sql = "DELETE FROM personas WHERE id_persona = ? AND id_rol = 3";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Cliente eliminado.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar: " + e.getMessage());
        }
        return false;
    }

    public int obtenerIdClienteGenerico() {
        String sqlCheck = "SELECT id_persona FROM personas WHERE nombre_persona = 'Cliente Sin Datos' AND id_rol = 3";
        String sqlInsert = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol, password) VALUES ('Cliente Sin Datos', '0000000000', '', '', 3, 'cliente123')";

        try (Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            ResultSet rs = psCheck.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_persona");
            }

            PreparedStatement psIns = con.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS);
            psIns.executeUpdate();
            ResultSet rsKeys = psIns.getGeneratedKeys();
            if (rsKeys.next()) {
                return rsKeys.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener cliente generico: " + e.getMessage());
        }
        return -1;
    }

    // --- NUEVO MÉTODO PARA ACTUALIZAR ASESOR ---
    public boolean actualizarAsesor(ListadoAsesoresView vista, int id, String nombre, String telefono, String correo, String direccion, int idRol) {
        String sql = "UPDATE personas SET nombre_persona = ?, telefono = ?, correo_electronico = ?, direccion = ?, id_rol = ? WHERE id_persona = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, telefono);
            ps.setString(3, correo);
            ps.setString(4, direccion);
            ps.setInt(5, idRol);
            ps.setInt(6, id);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(vista, "Asesor actualizado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + e.getMessage());
        }
        return false;
    }
}
