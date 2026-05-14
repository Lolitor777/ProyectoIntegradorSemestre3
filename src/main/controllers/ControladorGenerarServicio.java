package main.controllers;


import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import main.views.VistaGenerarServicio;

class InsumoUsado {
    String nombre;
    int cantidad;

    public InsumoUsado(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }
}

public class ControladorGenerarServicio {

    private VistaGenerarServicio vista;
    private final String URL = "jdbc:mysql://localhost:3306/sgpeluqueria";
    private final String USER = "root";
    private final String PASS = "Carvajal.1539";

    // Variables de estado
    private int contadorServicios = 0;
    private double totalFactura = 0;
    private double totalComisionesAsesor = 0;
    private int idClienteActual = -1;
    private int idAsesorActual = -1;
    private int idServicioActual = -1;

    // Lista para el descuento de inventario
    private List<InsumoUsado> listaInsumosFactura = new ArrayList<>();

    public ControladorGenerarServicio(VistaGenerarServicio vista) {
        this.vista = vista;

        // Carga inicial de datos
        cargarAsesores();
        cargarServicios();
        cargarInsumos();
        cargarMetodosPago();

        // Listeners de botones
        this.vista.btnAñadirServicio.addActionListener(e -> añadirServicioAlRecuadro());
        this.vista.btnAñadirInsumo.addActionListener(e -> añadirInsumoAlRecuadro());
        this.vista.btnFinalizarServicio.addActionListener(e -> guardarFacturaBD());
        this.vista.btnRegistrarCliente.addActionListener(e -> verificarOInsertarCliente());

        this.vista.btnLimpiar.addActionListener(e -> {
            vista.txtAreaDetalle.setText("RESUMEN DE SERVICIOS ADICIONADOS:\n" + "=".repeat(50) + "\n");
            contadorServicios = 0;
            totalFactura = 0;
            totalComisionesAsesor = 0;
            listaInsumosFactura.clear();
            idClienteActual = -1;
            idAsesorActual = -1;
            idServicioActual = -1;
        });

        // Búsqueda automática al perder el foco del teléfono
        this.vista.txtTelefono.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent evt) {
                buscarClientePorTelefono();
            }
        });
    }

    private void buscarClientePorTelefono() {
        String telefono = vista.txtTelefono.getText().trim();
        if (telefono.isEmpty())
            return;

        // CORRECCIÓN: Agregamos id_persona al SELECT
        String sql = "SELECT id_persona, nombre_persona, correo_electronico, direccion FROM personas WHERE telefono = ? AND id_rol = 3";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, telefono);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Guardamos el ID en la variable global para la factura
                this.idClienteActual = rs.getInt("id_persona");

                // Llenamos los campos en la vista
                vista.txtNombreCliente.setText(rs.getString("nombre_persona"));
                vista.txtCorreo.setText(rs.getString("correo_electronico"));
                vista.txtDireccion.setText(rs.getString("direccion"));

                JOptionPane.showMessageDialog(vista, "Cliente encontrado y cargado.");
            }
        } catch (SQLException ex) {
            System.err.println("Error al buscar cliente: " + ex.getMessage());
        }
    }

    private void verificarOInsertarCliente() {
        String nombre = vista.txtNombreCliente.getText().trim();
        String tel = vista.txtTelefono.getText().trim();
        String correo = vista.txtCorreo.getText().trim();
        String dir = vista.txtDireccion.getText().trim();

        if (nombre.isEmpty() || tel.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Nombre y Teléfono son obligatorios.");
            return;
        }

        // Primero verificamos si ya existe para no duplicar
        String sqlCheck = "SELECT id_persona FROM personas WHERE telefono = ?";
        String sqlInsert = "INSERT INTO personas (nombre_persona, telefono, correo_electronico, direccion, id_rol) VALUES (?, ?, ?, ?, 3)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setString(1, tel);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                idClienteActual = rs.getInt("id_persona");
                JOptionPane.showMessageDialog(vista, "El cliente ya está registrado. Puede proceder con el servicio.");
            } else {
                // Si no existe, lo insertamos con id_rol = 3 (Cliente)
                PreparedStatement psIns = con.prepareStatement(sqlInsert);
                psIns.setString(1, nombre);
                psIns.setString(2, tel);
                psIns.setString(3, correo);
                psIns.setString(4, dir);
                psIns.executeUpdate();
                JOptionPane.showMessageDialog(vista, "Cliente registrado exitosamente.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(vista, "Error en la base de datos: " + ex.getMessage());
        }
    }

    private void cargarAsesores() {
        String sql = "SELECT nombre_persona FROM personas WHERE id_rol = 2";

        // Limpiamos el combo por si acaso hay datos previos
        vista.cbAsesores.removeAllItems();
        vista.cbAsesores.addItem("Seleccione un asesor...");

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vista.cbAsesores.addItem(rs.getString("nombre_persona"));
            }

        } catch (SQLException ex) {
            System.err.println("Error al cargar asesores: " + ex.getMessage());
        }
    }

    private void cargarServicios() {
        String sql = "SELECT nombre FROM servicios";
        vista.cbServicios.removeAllItems();
        vista.cbServicios.addItem("Seleccione un servicio...");

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbServicios.addItem(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al cargar servicios: " + ex.getMessage());
        }
    }

    private void cargarInsumos() {
        String sql = "SELECT nombre FROM insumos";
        vista.cbInsumos.removeAllItems();
        vista.cbInsumos.addItem("Seleccione un insumo...");

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbInsumos.addItem(rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al cargar insumos: " + ex.getMessage());
        }
    }

    private void añadirServicioAlRecuadro() {
        String servicio = (String) vista.cbServicios.getSelectedItem();
        String asesor = (String) vista.cbAsesores.getSelectedItem();

        if (servicio.equals("Seleccione un servicio...") || asesor.equals("Seleccione un asesor...")) {
            JOptionPane.showMessageDialog(vista, "Seleccione Asesor y Servicio.");
            return;
        }

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            // Obtener datos del Servicio
            PreparedStatement psS = con
                    .prepareStatement("SELECT id_servicio, precio, comision_servicio FROM servicios WHERE nombre = ?");
            psS.setString(1, servicio);
            ResultSet rsS = psS.executeQuery();

            if (rsS.next()) {
                idServicioActual = rsS.getInt("id_servicio");
                double precio = rsS.getDouble("precio");
                double comision = (precio * rsS.getInt("comision_servicio")) / 100;

                totalFactura += precio;
                totalComisionesAsesor += comision;
                contadorServicios++;

                // Obtener ID del Asesor
                PreparedStatement psA = con
                        .prepareStatement("SELECT id_persona FROM personas WHERE nombre_persona = ?");
                psA.setString(1, asesor);
                ResultSet rsA = psA.executeQuery();
                if (rsA.next())
                    idAsesorActual = rsA.getInt("id_persona");

                vista.txtAreaDetalle.append(String.format("\nServicio %d: %s\n\tPrecio: %.2f  Comisión: %.2f\n",
                        contadorServicios, servicio, precio, comision));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void añadirInsumoAlRecuadro() {
        String insumo = (String) vista.cbInsumos.getSelectedItem();
        String cantStr = vista.txtCantidadInsumo.getText();

        if (insumo.equals("Seleccione un insumo...") || contadorServicios == 0) {
            JOptionPane.showMessageDialog(vista, "Añada primero un servicio.");
            return;
        }

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                PreparedStatement ps = con.prepareStatement("SELECT costo FROM insumos WHERE nombre = ?")) {

            ps.setString(1, insumo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int cantidad = Integer.parseInt(cantStr);
                double costo = rs.getDouble("costo") * cantidad;

                totalComisionesAsesor -= costo; // Resta de la comisión del asesor
                listaInsumosFactura.add(new InsumoUsado(insumo, cantidad));

                vista.txtAreaDetalle.append(String.format("\t\t%-15s x %-3d %-15.2f\n", insumo, cantidad, costo));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error en insumo: " + ex.getMessage());
        }
    }

    private void guardarFacturaBD() {
        if (contadorServicios == 0 || idClienteActual == -1) {
            JOptionPane.showMessageDialog(vista, "Faltan datos (Servicios o Cliente).");
            return;
        }

        String pago = (String) vista.cbMetodosPago.getSelectedItem();
        double pctPago = 0;
        int idPago = 1;

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            // Consultar método de pago
            PreparedStatement psP = con.prepareStatement("SELECT id_pago, comision_pago FROM metodo_pago WHERE tipo_pago = ?");
            psP.setString(1, pago);
            ResultSet rsP = psP.executeQuery();
            if (rsP.next()) {
                idPago = rsP.getInt("id_pago");
                pctPago = rsP.getDouble("comision_pago");
            }

            double recargo = (totalFactura * pctPago) / 100;
            double bruto = totalFactura + recargo;
            double neto = bruto - totalComisionesAsesor;

            String sql = "INSERT INTO facturas (fecha, total_factura, comision_asesor, id_servicio, id_persona, id_asesor, id_metodo_pago) VALUES (NOW(),?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setDouble(1, bruto);
            ps.setDouble(2, totalComisionesAsesor);
            ps.setInt(3, idServicioActual);
            ps.setInt(4, idClienteActual);
            ps.setInt(5, idAsesorActual);
            ps.setInt(6, idPago);

            ps.executeUpdate();
            ResultSet rsK = ps.getGeneratedKeys();

            if (rsK.next()) {
                int folio = rsK.getInt(1);
                descontarInsumosBD(); // Descontar stock
                
                vista.txtAreaDetalle.append("\n" + "=".repeat(40));
                vista.txtAreaDetalle.append(String.format("\nTOTAL BRUTO: %.2f\nCOMISION TOTAL: %.2f\nTOTAL NETO: %.2f", bruto, totalComisionesAsesor, neto));
                vista.txtAreaDetalle.append("\nNo. FACTURA: " + folio + "\n" + "=".repeat(40));

                exportarFacturaPDF(folio);
                JOptionPane.showMessageDialog(vista, "Factura #" + folio + " registrada.");
                vista.btnFinalizarServicio.setEnabled(false);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void cargarMetodosPago() {
        String sql = "SELECT tipo_pago FROM metodo_pago";
        vista.cbMetodosPago.removeAllItems();
        vista.cbMetodosPago.addItem("Seleccione método de pago...");

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                vista.cbMetodosPago.addItem(rs.getString("tipo_pago"));
            }
        } catch (SQLException ex) {
            System.err.println("Error al cargar métodos de pago: " + ex.getMessage());
        }
    }

    private void exportarFacturaPDF(int idFactura) {
        String contenido = vista.txtAreaDetalle.getText();
        // Ruta dinámica al escritorio del usuario
        String rutaCarpeta = System.getProperty("user.home") + "/Desktop/Facturas_Peluqueria/";

        try {
            File folder = new File(rutaCarpeta);
            if (!folder.exists())
                folder.mkdirs();

            String archivo = rutaCarpeta + idFactura + ".pdf";

            // NOTA: Requiere librería iText. Si no la tienes, usa FileWriter para .txt
            com.itextpdf.text.Document documento = new com.itextpdf.text.Document();
            com.itextpdf.text.pdf.PdfWriter.getInstance(documento, new java.io.FileOutputStream(archivo));
            documento.open();
            documento.add(new com.itextpdf.text.Paragraph(contenido));
            documento.close();

        } catch (Exception e) {
            System.err.println("Error al crear PDF: " + e.getMessage());
            // Backup: Si falla el PDF, lo guarda como TXT para no perder la info
            try (java.io.FileWriter fw = new java.io.FileWriter(rutaCarpeta + idFactura + ".txt")) {
                fw.write(contenido);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

   private void descontarInsumosBD() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement("UPDATE insumos SET stock = stock - ? WHERE nombre = ?")) {
            for (InsumoUsado i : listaInsumosFactura) {
                ps.setInt(1, i.cantidad);
                ps.setString(2, i.nombre);
                ps.addBatch();
            }
            ps.executeBatch();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}