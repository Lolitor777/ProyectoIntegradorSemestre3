package main.controllers;

import main.models.Persona;
import main.models.Rol;
import main.models.dao.PersonaDAO;
import main.models.dao.RolDAO;
import main.views.RegistroAsesorView;
import main.views.ListadoAsesoresView;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class AsesorController {

    private RegistroAsesorView vistaRegistro;
    private ListadoAsesoresView vistaLista;
    private RolDAO rolDao;
    private PersonaDAO pDao;
    private List<Rol> listaRoles; // Para mantener sincronizados los IDs de los roles

    // --- CONSTRUCTOR PARA EL LISTADO ---
    public AsesorController(ListadoAsesoresView vistaLista) {
        this.vistaLista = vistaLista;
        this.rolDao = new RolDAO();
        this.pDao = new PersonaDAO();

        llenarTabla();

        // Evento para abrir el formulario de nuevo asesor desde la lista
        this.vistaLista.btnNuevo.addActionListener(e -> {
            // Pasamos 'this' como padre para poder refrescar la tabla al guardar
            RegistroAsesorView nuevoRegistro = new RegistroAsesorView((java.awt.Frame) vistaLista.getParent());
            new AsesorController(nuevoRegistro, this);
            nuevoRegistro.setVisible(true);
        });

        // Evento eliminar
        this.vistaLista.btnEliminar.addActionListener(e -> eliminarAsesor());
    }

    // --- CONSTRUCTOR PARA EL REGISTRO ---
    public AsesorController(RegistroAsesorView vistaRegistro, AsesorController padre) {
        this.vistaRegistro = vistaRegistro;
        this.rolDao = new RolDAO();
        this.pDao = new PersonaDAO();

        cargarRoles();

        this.vistaRegistro.btnGuardar.addActionListener(e -> {
            if (guardarAsesor()) {
                // Si venimos desde el listado, refrescamos la tabla automáticamente
                if (padre != null) {
                    padre.llenarTabla();
                }
            }
        });

        this.vistaRegistro.btnCancelar.addActionListener(e -> this.vistaRegistro.dispose());
    }

    // --- LÓGICA DE LA TABLA (LISTADO) ---

    public void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vistaLista.tablaAsesores.getModel();
        modelo.setRowCount(0); // Limpiar tabla antes de cargar

        List<Persona> asesores = pDao.listarAsesores();
        for (Persona p : asesores) {
            Object[] fila = {
                    p.getIdPersona(),
                    p.getNombrePersona(),
                    p.getTelefono(),
                    p.getCorreoElectronico(),
                    p.getDireccion()
            };
            modelo.addRow(fila);
        }
    }

    private void eliminarAsesor() {
        int fila = vistaLista.tablaAsesores.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vistaLista, "Debe seleccionar un asesor de la tabla.");
            return;
        }

        int id = (int) vistaLista.tablaAsesores.getValueAt(fila, 0);
        String nombre = (String) vistaLista.tablaAsesores.getValueAt(fila, 1);

        int confirmacion = JOptionPane.showConfirmDialog(vistaLista,
                "¿Está seguro de eliminar al asesor " + nombre + "?", "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (pDao.eliminarPersona(id)) {
                JOptionPane.showMessageDialog(vistaLista, "Asesor eliminado correctamente.");
                llenarTabla();
            } else {
                JOptionPane.showMessageDialog(vistaLista, "Error: No se pudo eliminar el registro.");
            }
        }
    }

    // --- LÓGICA DE REGISTRO ---

    private void cargarRoles() {
        // Guardamos en la variable de clase 'listaRoles'
        listaRoles = rolDao.listarRoles();

        vistaRegistro.cbCargo.removeAllItems();

        // USAMOS 'listaRoles' aquí también
        for (Rol r : listaRoles) {
            vistaRegistro.cbCargo.addItem(r.getNombreRol());
        }
    }

    private boolean guardarAsesor() {
        // Validaciones
        if (vistaRegistro.txtNombre.getText().isEmpty() || vistaRegistro.txtCorreo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vistaRegistro, "Por favor, llene los campos obligatorios.");
            return false;
        }

        int indice = vistaRegistro.cbCargo.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(vistaRegistro, "Debe seleccionar un cargo.");
            return false;
        }

        // Mapeo de datos
        Persona nuevo = new Persona();
        nuevo.setNombrePersona(vistaRegistro.txtNombre.getText());
        nuevo.setTelefono(vistaRegistro.txtTelefono.getText());
        nuevo.setCorreoElectronico(vistaRegistro.txtCorreo.getText());
        nuevo.setDireccion(vistaRegistro.txtDireccion.getText());
        nuevo.setPassword(vistaRegistro.txtTelefono.getText()); // Clave inicial: su teléfono

        // Obtener ID real del rol seleccionado
        nuevo.setIdRol(listaRoles.get(indice).getIdRol());

        if (pDao.registrarAsesor(nuevo)) {
            JOptionPane.showMessageDialog(vistaRegistro, "¡Asesor registrado con éxito!");
            vistaRegistro.dispose();
            return true;
        } else {
            JOptionPane.showMessageDialog(vistaRegistro, "Error al guardar en la base de datos.");
            return false;
        }
    }
}