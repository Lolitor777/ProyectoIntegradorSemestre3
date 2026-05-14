package main.controllers;

import java.sql.*;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;

import main.models.dao.FacturaDAO;
import main.models.dao.PersonaDAO;
import main.views.VistaReportes;

// Librerías de Apache POI
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ControladorReportes {
    private VistaReportes vista;
    private PersonaDAO pDao;
    private FacturaDAO facDao;

    private final String URL = "jdbc:mysql://localhost:3306/sgpeluqueria";
    private final String USER = "root";
    private final String PASS = "Carvajal.1539";

    public ControladorReportes(VistaReportes vista) {
        this.vista = vista;
        this.pDao = new PersonaDAO();
        this.facDao = new FacturaDAO();

        pDao.cargarComboAsesoresReportes(vista);

        this.vista.btnFiltrar.addActionListener(e -> filtrarDatos());
        this.vista.btnEliminarInventario.addActionListener(e -> vaciarRegistrosMensuales());
        this.vista.btnExportarExcel.addActionListener(e -> exportarAExcel());
    }

    private void filtrarDatos() {

        Object seleccionado = vista.cbAsesores.getSelectedItem();
        String asesor = (seleccionado != null) ? seleccionado.toString() : "Todos los asesores";
        Date inicio = vista.jdFechaInicio.getDate();
        Date fin = vista.jdFechaFin.getDate();

        vista.modeloTabla.setRowCount(0);

        if (vista.cbAsesores.getSelectedIndex() == 0) {
            asesor = "Todos los asesores";
        }

        // Si el usuario dejó la opción por defecto (índice 0), forzamos a que traiga
        // todos
        if (vista.cbAsesores.getSelectedIndex() == 0) {
            asesor = "Todos los asesores";
        }

        java.sql.Date inicioSql = (inicio != null) ? new java.sql.Date(inicio.getTime()) : null;
        java.sql.Date finSql = (fin != null) ? new java.sql.Date(fin.getTime()) : null;

        Map<String, Object> datos = facDao.filtrarDatos(vista, asesor, inicioSql, finSql);

        @SuppressWarnings("unchecked")
        List<Object[]> fila = (List<Object[]>) datos.get("registros");
        double totalComisiones = (double) datos.get("totalComisiones");

        for (Object[] f : fila) {
            vista.modeloTabla.addRow(f);
        }

        vista.lblTotalComisiones.setText(String.format("$ %.2f", totalComisiones));
    }

    // private void filtrarDatos() {
    // String asesor = (String) vista.cbAsesores.getSelectedItem();
    // Date inicio = vista.jdFechaInicio.getDate();
    // Date fin = vista.jdFechaFin.getDate();

    // StringBuilder sql = new StringBuilder(
    // "SELECT f.id_factura, c.nombre_persona AS cliente, m.tipo_pago,
    // a.nombre_persona AS asesor, " +
    // "f.total_factura, f.comision_asesor " +
    // "FROM facturas f " +
    // "JOIN personas c ON f.id_persona = c.id_persona " +
    // "JOIN personas a ON f.id_asesor = a.id_persona " +
    // "JOIN metodo_pago m ON f.id_metodo_pago = m.id_pago WHERE 1=1 ");

    // if (!asesor.equals("Todos los asesores"))
    // sql.append(" AND a.nombre_persona = '").append(asesor).append("'");
    // if (inicio != null && fin != null) {
    // sql.append(" AND f.fecha BETWEEN '").append(new
    // java.sql.Date(inicio.getTime()))
    // .append("' AND '").append(new java.sql.Date(fin.getTime())).append("'");
    // }

    // try (Connection con = DriverManager.getConnection(URL, USER, PASS);
    // Statement st = con.createStatement();
    // ResultSet rs = st.executeQuery(sql.toString())) {

    // vista.modeloTabla.setRowCount(0);
    // double totalComisiones = 0;

    // while (rs.next()) {
    // Object[] fila = {
    // rs.getInt("id_factura"), rs.getString("cliente"), rs.getString("tipo_pago"),
    // rs.getString("asesor"), rs.getDouble("total_factura"),
    // rs.getDouble("comision_asesor")
    // };
    // totalComisiones += rs.getDouble("comision_asesor");
    // vista.modeloTabla.addRow(fila);
    // }
    // vista.lblTotalComisiones.setText(String.format("$ %.2f", totalComisiones));

    // } catch (SQLException e) {
    // JOptionPane.showMessageDialog(vista, "Error: " + e.getMessage());
    // }
    // }

    private void exportarAExcel() {
        if (vista.tablaReportes.getRowCount() == 0) {
            JOptionPane.showMessageDialog(vista, "No hay datos para exportar.");
            return;
        }

        String ruta = System.getProperty("user.home") + "/Desktop/Reporte_Mensual_Peluqueria.xlsx";

        try (Workbook libro = new XSSFWorkbook()) {
            Sheet hoja = libro.createSheet("Reporte Detallado");

            // --- ESTILOS ---
            // Estilo para encabezado (Azul oscuro y letra blanca)
            CellStyle estiloEncabezado = libro.createCellStyle();
            Font fuenteEncabezado = libro.createFont();
            fuenteEncabezado.setBold(true);
            fuenteEncabezado.setColor(IndexedColors.WHITE.getIndex());
            estiloEncabezado.setFont(fuenteEncabezado);
            estiloEncabezado.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            estiloEncabezado.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            estiloEncabezado.setBorderBottom(BorderStyle.THIN);

            CellStyle estiloNormal = libro.createCellStyle();
            estiloNormal.setAlignment(HorizontalAlignment.CENTER);
            estiloNormal.setBorderBottom(BorderStyle.THIN);
            estiloNormal.setBorderLeft(BorderStyle.THIN);
            estiloNormal.setBorderRight(BorderStyle.THIN);
            estiloNormal.setBorderTop(BorderStyle.THIN);

            // Estilo para celdas de moneda
            CellStyle estiloMoneda = libro.createCellStyle();
            estiloMoneda.setDataFormat(libro.createDataFormat().getFormat("$ #,##0.00"));
            estiloMoneda.setBorderBottom(BorderStyle.THIN);
            estiloMoneda.setBorderLeft(BorderStyle.THIN);
            estiloMoneda.setBorderRight(BorderStyle.THIN);
            estiloMoneda.setBorderTop(BorderStyle.THIN);

            // --- ENCABEZADOS ---
            Row filaH = hoja.createRow(0);
            for (int i = 0; i < vista.tablaReportes.getColumnCount(); i++) {
                Cell celda = filaH.createCell(i);
                celda.setCellValue(vista.tablaReportes.getColumnName(i));
                celda.setCellStyle(estiloEncabezado);
            }

            // --- DATOS ---
            int totalFilas = vista.tablaReportes.getRowCount();
            for (int i = 0; i < totalFilas; i++) {
                Row fila = hoja.createRow(i + 1);
                for (int j = 0; j < vista.tablaReportes.getColumnCount(); j++) {
                    Cell celda = fila.createCell(j);
                    Object val = vista.tablaReportes.getValueAt(i, j);

                    if (val instanceof Double || val instanceof Integer) {
                        celda.setCellValue(Double.parseDouble(val.toString()));
                        celda.setCellStyle(estiloMoneda);

                        if (j == 0) {
                            celda.setCellStyle(estiloNormal);
                        } else if (j >= 4) {
                            celda.setCellStyle(estiloMoneda);
                        } else {
                            celda.setCellStyle(estiloNormal);
                        }
                    } else {
                        celda.setCellValue(val.toString());
                    }
                }
            }

            // --- FILA DE TOTALES (SUMAS) ---
            int filaTotalesNum = totalFilas + 1;
            Row filaTotales = hoja.createRow(filaTotalesNum);

            Cell celdaEtiqueta = filaTotales.createCell(3); // Columna "Asesor"
            celdaEtiqueta.setCellValue("TOTALES:");

            // Fórmulas de suma para Valor Servicio (Columna 4) y Comisión (Columna 5)
            // La fórmula en Excel sería algo como: SUM(E2:E8)
            char colE = 'E'; // Letra de columna Valor Servicio
            char colF = 'F'; // Letra de columna Comisión

            Cell sumaValor = filaTotales.createCell(4);
            sumaValor.setCellFormula(String.format("SUM(%c2:%c%d)", colE, colE, totalFilas + 1));
            sumaValor.setCellStyle(estiloMoneda);

            Cell sumaComision = filaTotales.createCell(5);
            sumaComision.setCellFormula(String.format("SUM(%c2:%c%d)", colF, colF, totalFilas + 1));
            sumaComision.setCellStyle(estiloMoneda);

            // Autoajustar columnas
            for (int i = 0; i < vista.tablaReportes.getColumnCount(); i++) {
                hoja.autoSizeColumn(i);
            }

            try (FileOutputStream out = new FileOutputStream(ruta)) {
                libro.write(out);
                JOptionPane.showMessageDialog(vista, "¡Reporte estético generado en el Escritorio!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al generar Excel: " + e.getMessage());
        }
    }

    private void vaciarRegistrosMensuales() {
        int conf = JOptionPane.showConfirmDialog(vista, "¿Borrar TODAS las facturas? Respalde en Excel primero.",
                "CUIDADO", JOptionPane.YES_NO_OPTION);
        if (conf == JOptionPane.YES_OPTION) {
            try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                    Statement st = con.createStatement()) {
                st.execute("SET FOREIGN_KEY_CHECKS = 0");
                st.executeUpdate("TRUNCATE TABLE facturas");
                st.execute("SET FOREIGN_KEY_CHECKS = 1");
                filtrarDatos(); // Refresca la tabla (quedará vacía)
                JOptionPane.showMessageDialog(vista, "Registros borrados.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}