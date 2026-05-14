package main.controllers;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.File;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import main.models.dao.FacturaDAO;
import main.models.dao.GenerarServicioDAO;
import main.models.dao.InsumosDAO;
import main.models.dao.MetodoPagoDAO;
import main.models.dao.PersonaDAO;
import main.models.dao.ServicioDAO;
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
    private int contadorServicios = 0;
    private double totalFactura = 0;
    private double totalComisionesAsesor = 0;
    private int idClienteActual = -1;
    private int idAsesorActual = -1;
    private int idServicioActual = -1;
    private GenerarServicioDAO gsDAO;
    private PersonaDAO pDAO;
    private ServicioDAO serDAO;
    private InsumosDAO insumoDAO;
    private MetodoPagoDAO mpDAO;
    private FacturaDAO facDAO;
    private static final String URL = "jdbc:mysql://localhost:3306/sgpeluqueria";
    private static final String USER = "root";
    private static final String PASS = "Carvajal.1539";
    private List<InsumoUsado> listaInsumosFactura = new ArrayList<>();

    public ControladorGenerarServicio(VistaGenerarServicio vista) {
        this.vista = vista;
        this.gsDAO = new GenerarServicioDAO();
        this.pDAO = new PersonaDAO();
        this.serDAO = new ServicioDAO();
        this.insumoDAO = new InsumosDAO();
        this.mpDAO = new MetodoPagoDAO();
        this.facDAO = new FacturaDAO();

        pDAO.cargarComboAsesores(vista);
        serDAO.cargarServicios(vista);
        insumoDAO.cargarInsumos(vista);
        mpDAO.cargarMetodosPago(vista);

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
        Map<String, String> cliente = pDAO.consultarClientePorTelefono(vista, idClienteActual);

        vista.txtNombreCliente.setText(cliente.get("nombre"));
        vista.txtCorreo.setText(cliente.get("correo"));
        vista.txtDireccion.setText(cliente.get("direccion"));
        this.idClienteActual = Integer.parseInt(cliente.get("id"));
    }

    private void verificarOInsertarCliente() {
        idClienteActual = gsDAO.verificarOInsertarCliente(vista);
    }

    private void añadirServicioAlRecuadro() {

        String servicio = (String) vista.cbServicios.getSelectedItem();
        String asesor = (String) vista.cbAsesores.getSelectedItem();

        if (servicio.equals("Seleccione un servicio...") || asesor.equals("Seleccione un asesor...")) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar por lo menos un servicio y un asesor.");
        }

        Map<String, Number> detalleFactura = gsDAO.consultarDatosServicio(vista, servicio, asesor);

        double precio = (Double) detalleFactura.get("precio");
        double comision = (Double) detalleFactura.get("comision");

        idServicioActual = (Integer) detalleFactura.get("id_servicio");
        idAsesorActual = (Integer) detalleFactura.get("id_asesor");
        totalFactura += precio;
        totalComisionesAsesor += comision;
        contadorServicios++;

        vista.txtAreaDetalle.append(String.format("\nServicio %d: %s\n\tPrecio: %.2f  Comisión: %.2f\n",
                contadorServicios, servicio, precio, comision));
    }

    private void añadirInsumoAlRecuadro() {
        String insumo = (String) vista.cbInsumos.getSelectedItem();
        String cantStr = vista.txtCantidadInsumo.getText();

        if (insumo.equals("Seleccione un insumo...") || contadorServicios == 0) {
            JOptionPane.showMessageDialog(vista, "Añada primero un servicio.");
            return;
        }

        Map<String, Number> detalleInsumo = gsDAO.consultarCostoInsumo(vista, insumo, cantStr);

        int cantidad = (Integer) detalleInsumo.get("cantidad");
        double costo = (Double) detalleInsumo.get("costo");

        totalComisionesAsesor -= costo;
        listaInsumosFactura.add(new InsumoUsado(insumo, cantidad));
        vista.txtAreaDetalle.append(String.format("\t\t%-15s x %-3d %-15.2f\n", insumo, cantidad, costo));
    }

    private void guardarFacturaBD() {
        if (contadorServicios == 0 || idClienteActual == -1) {
            JOptionPane.showMessageDialog(vista, "Faltan datos (Servicios o Cliente).");
            return;
        }

        if (vista.cbMetodosPago.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(vista, "Por favor, seleccione un método de pago.");
            return;
        }

        String nombrePago = (String) vista.cbMetodosPago.getSelectedItem();
        Map<String, Number> detalleMetodoPago = mpDAO.consultarCosto(nombrePago);

        double comisionPago = (Double) detalleMetodoPago.get("comision_pago");
        int idPago = (Integer) detalleMetodoPago.get("id_pago");

        double recargo = (totalFactura * comisionPago) / 100;
        double bruto = totalFactura + recargo;
        double neto = bruto - totalComisionesAsesor;

        int folio = facDAO.guardarFacturaBD(vista, contadorServicios, idClienteActual, bruto, totalComisionesAsesor,
                idServicioActual, idAsesorActual, idPago);

        if (folio != 0) {
            descontarInsumosBD();

            vista.txtAreaDetalle.append("\n" + "=".repeat(40));
            vista.txtAreaDetalle.append(String.format("\nTOTAL BRUTO: %.2f\nCOMISION TOTAL: %.2f\nTOTAL NETO: %.2f",
                    bruto, totalComisionesAsesor, neto));
            vista.txtAreaDetalle.append("\nNo. FACTURA: " + folio + "\n" + "=".repeat(40));

            exportarFacturaPDF(folio);
            vista.btnFinalizarServicio.setEnabled(false);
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