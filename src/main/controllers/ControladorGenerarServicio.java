package main.controllers;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ItemEvent;
import java.io.File;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Date;

import javax.swing.JOptionPane;

import main.config.DatabaseConnection;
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
    double costo;
    int indiceServicio;

    public InsumoUsado(String nombre, int cantidad, double costo, int indiceServicio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.costo = costo;
        this.indiceServicio = indiceServicio;
    }
}

class ServicioFacturado {
    String nombre;
    String asesor;
    double precio;
    double comision;

    public ServicioFacturado(String nombre, String asesor, double precio, double comision) {
        this.nombre = nombre;
        this.asesor = asesor;
        this.precio = precio;
        this.comision = comision;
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
    private List<InsumoUsado> listaInsumosFactura = new ArrayList<>();
    private List<ServicioFacturado> listaServiciosFactura = new ArrayList<>();

    public ControladorGenerarServicio(VistaGenerarServicio vista) {
        this.vista = vista;
        this.gsDAO = new GenerarServicioDAO();
        this.pDAO = new PersonaDAO();
        this.serDAO = new ServicioDAO();
        this.insumoDAO = new InsumosDAO();
        this.mpDAO = new MetodoPagoDAO();
        this.facDAO = new FacturaDAO();

        pDAO.cargarComboAsesoresGenerarServicio(vista);
        serDAO.cargarServicios(vista);
        insumoDAO.cargarInsumos(vista);
        mpDAO.cargarMetodosPago(vista);
        actualizarEstadoBotonFactura();

        // Listeners de botones
        this.vista.btnAñadirServicio.addActionListener(e -> añadirServicioAlRecuadro());
        this.vista.btnAñadirInsumo.addActionListener(e -> añadirInsumoAlRecuadro());
        this.vista.btnFinalizarServicio.addActionListener(e -> guardarFacturaBD());
        this.vista.btnRegistrarCliente.addActionListener(e -> verificarOInsertarCliente());

        this.vista.btnLimpiar.addActionListener(e -> limpiarCampos());

        this.vista.cbMetodosPago.addItemListener(e -> actualizarEstadoBotonFactura());

        this.vista.txtTelefono.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent evt) {
                buscarClientePorTelefono();
            }
        });

        this.vista.chkTratamientoDatos.addItemListener(e -> {
            boolean habilitado = e.getStateChange() == ItemEvent.SELECTED;
            vista.establecerEstadoRegistroCliente(habilitado);
            actualizarEstadoBotonFactura();
        });
    }

    private void actualizarEstadoBotonFactura() {
        boolean camposLlenos = !vista.txtNombreCliente.getText().trim().isEmpty()
                && !vista.txtTelefono.getText().trim().isEmpty()
                && !vista.txtCorreo.getText().trim().isEmpty()
                && !vista.txtDireccion.getText().trim().isEmpty();
        boolean servicioAñadido = contadorServicios > 0;
        boolean pagoSeleccionado = vista.cbMetodosPago.getSelectedIndex() > 0;

        boolean habilitado;
        if (vista.chkTratamientoDatos.isSelected()) {
            habilitado = camposLlenos && servicioAñadido && pagoSeleccionado;
        } else {
            habilitado = servicioAñadido && pagoSeleccionado;
        }

        vista.btnFinalizarServicio.setEnabled(habilitado);
    }

    private void limpiarCampos() {
        vista.txtAreaDetalle.setText("");
        contadorServicios = 0;
        totalFactura = 0;
        totalComisionesAsesor = 0;
        listaInsumosFactura.clear();
        listaServiciosFactura.clear();
        vista.txtNombreCliente.setText("");
        vista.txtTelefono.setText("");
        vista.txtCorreo.setText("");
        vista.txtDireccion.setText("");
        actualizarEstadoBotonFactura();
    }

    private void buscarClientePorTelefono() {

        String telefono = vista.txtTelefono.getText().trim();
        Map<String, String> cliente = pDAO.consultarClientePorTelefono(vista, idClienteActual, telefono);

        if (cliente != null) {
            vista.txtNombreCliente.setText(cliente.get("nombre"));
            vista.txtCorreo.setText(cliente.get("correo"));
            vista.txtDireccion.setText(cliente.get("direccion"));
            actualizarEstadoBotonFactura();
        }
        else return;

        if (idClienteActual == -1) {
            idClienteActual = Integer.parseInt(cliente.get("id"));
            actualizarEstadoBotonFactura();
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

        idClienteActual = gsDAO.verificarOInsertarCliente(vista, idClienteActual, nombre, tel, correo, dir);
        actualizarEstadoBotonFactura();
    }

    private void añadirServicioAlRecuadro() {

        String servicio = (String) vista.cbServicios.getSelectedItem();
        String asesor = (String) vista.cbAsesores.getSelectedItem();

        if (servicio.equals("Seleccione un servicio...") || asesor.equals("Seleccione un asesor...")) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar por lo menos un servicio y un asesor.");
            return;
        }

        Map<String, Number> detalleFactura = gsDAO.consultarDatosServicio(vista, servicio, asesor);

        double precio = (Double) detalleFactura.get("precio");
        double comision = (Double) detalleFactura.get("comision");

        idServicioActual = (Integer) detalleFactura.get("id_servicio");
        idAsesorActual = (Integer) detalleFactura.get("id_asesor");
        totalFactura += precio;
        totalComisionesAsesor += comision;
        contadorServicios++;
        listaServiciosFactura.add(new ServicioFacturado(servicio, asesor, precio, comision));

        vista.txtAreaDetalle.append(String.format("\nServicio %d: %s\n\tPrecio: %.2f  Comisión: %.2f\n",
                contadorServicios, servicio, precio, comision));
        actualizarEstadoBotonFactura();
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
        listaInsumosFactura.add(new InsumoUsado(insumo, cantidad, costo, contadorServicios));
        vista.txtAreaDetalle.append(String.format("\t\t%-15s x %-3d %-15.2f\n", insumo, cantidad, costo));
    }

    private void guardarFacturaBD() {
        if (contadorServicios == 0) {
            JOptionPane.showMessageDialog(vista, "Faltan datos (Servicios).");
            return;
        }

        if (vista.chkTratamientoDatos.isSelected() && idClienteActual == -1) {
            JOptionPane.showMessageDialog(vista, "El cliente es obligatorio cuando se acepta el tratamiento de datos.");
            return;
        }

        if (!vista.chkTratamientoDatos.isSelected() && idClienteActual == -1) {
            idClienteActual = pDAO.obtenerIdClienteGenerico();
            if (idClienteActual == -1) {
                JOptionPane.showMessageDialog(vista, "No se pudo asignar un cliente predeterminado.");
                return;
            }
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

            vista.txtAreaDetalle.append("\n" + repeatChar('=', 40));
            vista.txtAreaDetalle.append(String.format("\nTOTAL DE LA VENTA: %.2f\nCOMISION ASESOR: %.2f\nINGRESO ESTABLECIMIENTO: %.2f",
                    bruto, totalComisionesAsesor, neto));
            vista.txtAreaDetalle.append("\nNo. SOPORTE: " + folio + "\n" + repeatChar('=', 40));

            exportarFacturaPDF(folio, bruto, totalComisionesAsesor, neto);
            idClienteActual = -1;
            actualizarEstadoBotonFactura();
        }
    }

    private String repeatChar(char ch, int count) {
        if (count <= 0) return "";
        char[] arr = new char[count];
        for (int i = 0; i < count; i++) arr[i] = ch;
        return new String(arr);
    }

    private void exportarFacturaPDF(int idFactura, double totalVenta, double comisionAsesor,
            double ingresoEstablecimiento) {
        String home = System.getProperty("user.home");
        File desktop = new File(home, "Desktop");

        // Si no existe el escritorio estándar, intentamos con el de OneDrive
        if (!desktop.exists()) {
            desktop = new File(home, "OneDrive/Desktop");
        }

        String rutaCarpeta = desktop.getAbsolutePath() + "/Soportes_Servicios/";

        try {
            File folder = new File(rutaCarpeta);
            if (!folder.exists() && !folder.mkdirs()) {
                throw new Exception("No se pudo crear la carpeta en: " + rutaCarpeta);
            }

            String archivo = rutaCarpeta + idFactura + ".pdf";
            com.itextpdf.text.Rectangle papelTermico = new com.itextpdf.text.Rectangle(
                    com.itextpdf.text.Utilities.millimetersToPoints(58),
                    com.itextpdf.text.Utilities.millimetersToPoints(200));
            com.itextpdf.text.Document documento = new com.itextpdf.text.Document(papelTermico);
            com.itextpdf.text.pdf.PdfWriter.getInstance(documento, new java.io.FileOutputStream(archivo));
            documento.setMargins(
                    com.itextpdf.text.Utilities.millimetersToPoints(3),
                    com.itextpdf.text.Utilities.millimetersToPoints(3),
                    com.itextpdf.text.Utilities.millimetersToPoints(3),
                    com.itextpdf.text.Utilities.millimetersToPoints(3));
            documento.open();

            com.itextpdf.text.pdf.BaseFont courier = com.itextpdf.text.pdf.BaseFont.createFont(
                    com.itextpdf.text.pdf.BaseFont.COURIER,
                    com.itextpdf.text.pdf.BaseFont.WINANSI,
                    com.itextpdf.text.pdf.BaseFont.EMBEDDED);
            com.itextpdf.text.Font fuenteNormal = new com.itextpdf.text.Font(courier, 7.2f);
            com.itextpdf.text.Font fuentePequena = new com.itextpdf.text.Font(courier, 6.2f);
            com.itextpdf.text.Font fuenteNegrita = new com.itextpdf.text.Font(courier, 7.5f,
                    com.itextpdf.text.Font.BOLD);

            String rutaLogo = new File("resources/images/logo_cob.png").getAbsolutePath();
            File archivoLogo = new File(rutaLogo);
            if (!archivoLogo.exists()) {
                rutaLogo = new File("bin/images/logo_cob.png").getAbsolutePath();
                archivoLogo = new File(rutaLogo);
            }
            if (archivoLogo.exists()) {
                com.itextpdf.text.Image logo = com.itextpdf.text.Image.getInstance(archivoLogo.getAbsolutePath());
                logo.scaleToFit(
                        com.itextpdf.text.Utilities.millimetersToPoints(48),
                        com.itextpdf.text.Utilities.millimetersToPoints(20));
                logo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
                documento.add(logo);
            }

            com.itextpdf.text.Paragraph encabezado = new com.itextpdf.text.Paragraph(
                    "SOPORTE DE SERVICIO",
                    new com.itextpdf.text.Font(courier, 9, com.itextpdf.text.Font.BOLD));
            encabezado.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            encabezado.setSpacingBefore(4);
            encabezado.setSpacingAfter(4);
            documento.add(encabezado);

            String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
            documento.add(crearLineaPdf("Fecha: " + fecha, fuenteNormal));
            documento.add(crearLineaPdf("No. SOPORTE: " + idFactura, fuenteNegrita));

            LinkedHashSet<String> asesores = new LinkedHashSet<>();
            for (ServicioFacturado servicio : listaServiciosFactura) {
                asesores.add(servicio.asesor);
            }
            if (!asesores.isEmpty()) {
                documento.add(crearLineaPdf("Asesor: " + String.join(", ", asesores), fuenteNormal));
            }

            documento.add(crearLineaPdf("--------------------------------", fuentePequena));

            com.itextpdf.text.pdf.PdfPTable tablaServicios =
                    new com.itextpdf.text.pdf.PdfPTable(new float[]{3.1f, 1.1f});
            tablaServicios.setWidthPercentage(100);
            tablaServicios.setSpacingAfter(3);
            tablaServicios.getDefaultCell().setBorder(com.itextpdf.text.Rectangle.NO_BORDER);

            for (int i = 0; i < listaServiciosFactura.size(); i++) {
                ServicioFacturado servicio = listaServiciosFactura.get(i);
                int indiceServicio = i + 1;

                com.itextpdf.text.pdf.PdfPCell nombreServicio =
                        crearCeldaPdf(servicio.nombre, fuenteNormal, com.itextpdf.text.Element.ALIGN_LEFT);
                com.itextpdf.text.pdf.PdfPCell precioServicio =
                        crearCeldaPdf(String.format("%.2f", servicio.precio), fuenteNormal,
                                com.itextpdf.text.Element.ALIGN_RIGHT);
                tablaServicios.addCell(nombreServicio);
                tablaServicios.addCell(precioServicio);

                com.itextpdf.text.pdf.PdfPCell comisionServicio =
                        crearCeldaPdf("  Comisión bruta:", fuentePequena,
                                com.itextpdf.text.Element.ALIGN_LEFT);
                com.itextpdf.text.pdf.PdfPCell valorComisionServicio =
                        crearCeldaPdf(String.format("%.2f", servicio.comision), fuentePequena,
                                com.itextpdf.text.Element.ALIGN_RIGHT);
                tablaServicios.addCell(comisionServicio);
                tablaServicios.addCell(valorComisionServicio);

                for (InsumoUsado insumo : listaInsumosFactura) {
                    if (insumo.indiceServicio == indiceServicio) {
                        tablaServicios.addCell(crearCeldaPdf(
                                "    - " + insumo.nombre + " x " + insumo.cantidad,
                                fuentePequena, com.itextpdf.text.Element.ALIGN_LEFT));
                        tablaServicios.addCell(crearCeldaPdf(String.format("%.2f", insumo.costo), fuentePequena,
                                com.itextpdf.text.Element.ALIGN_RIGHT));
                    }
                }
            }
            documento.add(tablaServicios);

            documento.add(new com.itextpdf.text.Paragraph(
                    "--------------------------------",
                    fuentePequena));

            com.itextpdf.text.pdf.PdfPTable tablaTotales =
                    new com.itextpdf.text.pdf.PdfPTable(new float[]{2f, 1f});
            tablaTotales.setWidthPercentage(100);
            tablaTotales.getDefaultCell().setBorder(com.itextpdf.text.Rectangle.NO_BORDER);

            agregarTotalPdf(tablaTotales, "TOTAL DE LA VENTA", totalVenta, fuenteNegrita);
            agregarTotalPdf(tablaTotales, "COMISION ASESOR:", comisionAsesor, fuenteNormal);
            agregarTotalPdf(tablaTotales, "INGRESO LOCAL:", ingresoEstablecimiento, fuenteNegrita);
            documento.add(tablaTotales);

            com.itextpdf.text.Paragraph cierre = new com.itextpdf.text.Paragraph(
                    "\nGracias por su visita", fuentePequena);
            cierre.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            documento.add(cierre);

            documento.close();

            // Confirmación visual
            javax.swing.JOptionPane.showMessageDialog(null, "Soporte guardado en: " + archivo);

        } catch (Exception e) {
            // Esto te dirá exactamente por qué falla en el equipo de tu amigo
            javax.swing.JOptionPane.showMessageDialog(null, "Error crítico: " + e.getMessage(), "Error de Exportación",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private com.itextpdf.text.Paragraph crearLineaPdf(String texto, com.itextpdf.text.Font fuente) {
        com.itextpdf.text.Paragraph linea = new com.itextpdf.text.Paragraph(texto, fuente);
        linea.setLeading(fuente.getCalculatedLeading(1.15f));
        return linea;
    }

    private com.itextpdf.text.pdf.PdfPCell crearCeldaPdf(String texto, com.itextpdf.text.Font fuente,
            int alineacion) {
        com.itextpdf.text.pdf.PdfPCell celda =
                new com.itextpdf.text.pdf.PdfPCell(new com.itextpdf.text.Phrase(texto, fuente));
        celda.setBorder(com.itextpdf.text.Rectangle.NO_BORDER);
        celda.setHorizontalAlignment(alineacion);
        celda.setPadding(1);
        if (alineacion == com.itextpdf.text.Element.ALIGN_RIGHT) {
            celda.setNoWrap(true);
        }
        return celda;
    }

    private void agregarTotalPdf(com.itextpdf.text.pdf.PdfPTable tabla, String etiqueta, double valor,
            com.itextpdf.text.Font fuente) {
        tabla.addCell(crearCeldaPdf(etiqueta, fuente, com.itextpdf.text.Element.ALIGN_LEFT));
        tabla.addCell(crearCeldaPdf(String.format("%.2f", valor), fuente,
                com.itextpdf.text.Element.ALIGN_RIGHT));
    }

    private void descontarInsumosBD() {
        try (Connection con = DatabaseConnection.getConnection();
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