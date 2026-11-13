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
import javax.swing.ListSelectionModel;

public class AsesorController {

    private RegistroAsesorView vistaRegistro;
    private ListadoAsesoresView vistaLista;
    private RolDAO rolDao;
    private PersonaDAO pDao;
    private List<Rol> listaRoles; 

    // --- CONSTRUCTOR PARA EL LISTADO (NUEVA VISTA CON FORMULARIO INTEGRADO) ---
    public AsesorController(ListadoAsesoresView vistaLista) {
        this.vistaLista = vistaLista;
        this.rolDao = new RolDAO();
        this.pDao = new PersonaDAO();

        cargarRolesEnCombo();
        llenarTabla();

        // Evento botón Guardar (NUEVO / ACTUALIZAR)
        this.vistaLista.btnGuardar.addActionListener(e -> guardarOActualizarAsesor());

        // Evento eliminar
        this.vistaLista.btnEliminar.addActionListener(e -> eliminarAsesor());

        // Listener selección tabla
        this.vistaLista.tablaAsesores.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = vistaLista.tablaAsesores.getSelectedRow();
                if (fila != -1) {
                    vistaLista.cargarDatosEnFormulario(fila);
                } else {
                    vistaLista.limpiarFormulario();
                }
            }
        });
    }

    private void cargarRolesEnCombo() {
        listaRoles = rolDao.listarRoles();
        vistaLista.cbCargo.removeAllItems();
        for (Rol r : listaRoles) {
            vistaLista.cbCargo.addItem(r.getNombreRol());
        }
    }

    private void guardarOActualizarAsesor() {
        // Validaciones
        if (vistaLista.txtNombre.getText().isEmpty() || vistaLista.txtCorreo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vistaLista, "Por favor, llene los campos obligatorios.");
            return;
        }

        int indiceRol = vistaLista.cbCargo.getSelectedIndex();
        if (indiceRol == -1) {
            JOptionPane.showMessageDialog(vistaLista, "Debe seleccionar un cargo.");
            return;
        }

        Persona p = new Persona();
        p.setNombrePersona(vistaLista.txtNombre.getText());
        p.setTelefono(vistaLista.txtTelefono.getText());
        p.setCorreoElectronico(vistaLista.txtCorreo.getText());
        p.setDireccion(vistaLista.txtDireccion.getText());
        p.setIdRol(listaRoles.get(indiceRol).getIdRol());

        boolean exito;
        if (vistaLista.getIdAsesorSeleccionado() != -1) {
            // MODO ACTUALIZAR
            p.setIdPersona(vistaLista.getIdAsesorSeleccionado());
            exito = pDao.actualizarAsesor(vistaLista, p.getIdPersona(), p.getNombrePersona(), p.getTelefono(),
                    p.getCorreoElectronico(), p.getDireccion(), p.getIdRol());
        } else {
            // MODO NUEVO - password inicial = teléfono
            p.setPassword(vistaLista.txtTelefono.getText());
            exito = pDao.registrarAsesor(p);
        }

        if (exito) {
            vistaLista.limpiarFormulario();
            llenarTabla();
        }
    }

    // --- LÓGICA DE LA TABLA (LISTADO) ---

    public void llenarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vistaLista.tablaAsesores.getModel();
        modelo.setRowCount(0);

        List<Object[]> personal = pDao.listarPersonal();
        for (Object[] fila : personal) {
            // fila = {id, nombre, telefono, correo, direccion, nombre_rol, id_rol}
            modelo.addRow(new Object[] {
                    fila[0], // ID
                    fila[1], // Nombre
                    fila[2], // Teléfono
                    fila[3], // Correo
                    fila[4], // Dirección (real)
                    fila[5]  // Rol (Administrador/Asesor)
            });
        }
    }

    private void eliminarAsesor() {
        int fila = vistaLista.tablaAsesores.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vistaLista, "Debe seleccionar un registro de la tabla.");
            return;
        }

        int id = (int) vistaLista.tablaAsesores.getValueAt(fila, 0);
        String nombre = (String) vistaLista.tablaAsesores.getValueAt(fila, 1);
        String rol = (String) vistaLista.tablaAsesores.getValueAt(fila, 5);

        int confirmacion = JOptionPane.showConfirmDialog(vistaLista,
                "¿Está seguro de eliminar al " + rol.toLowerCase() + " " + nombre + "?", "Confirmar Eliminación",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            if (pDao.eliminarPersona(id)) {
                JOptionPane.showMessageDialog(vistaLista, rol + " eliminado correctamente.");
                vistaLista.limpiarFormulario();
                llenarTabla();
            } else {
                JOptionPane.showMessageDialog(vistaLista, "Error: No se pudo eliminar el registro.");
            }
        }
    }

    // --- CONSTRUCTOR PARA EL REGISTRO ANTIGUO (COMPATIBILIDAD) ---
    public AsesorController(RegistroAsesorView vistaRegistro, AsesorController padre) {
        this.vistaRegistro = vistaRegistro;
        this.rolDao = new RolDAO();
        this.pDao = new PersonaDAO();

        cargarRoles();

        this.vistaRegistro.btnGuardar.addActionListener(e -> {
            if (guardarAsesor()) {
                if (padre != null) {
                    padre.llenarTabla();
                }
            }
        });

        this.vistaRegistro.btnCancelar.addActionListener(e -> this.vistaRegistro.dispose());
    }

    // --- LÓGICA DE REGISTRO ANTIGUA (COMPATIBILIDAD) ---

    private void cargarRoles() {
        listaRoles = rolDao.listarRoles();

        vistaRegistro.cbCargo.removeAllItems();

        for (Rol r : listaRoles) {
            vistaRegistro.cbCargo.addItem(r.getNombreRol());
        }
    }

    private boolean guardarAsesor() {
        if (vistaRegistro.txtNombre.getText().isEmpty() || vistaRegistro.txtCorreo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(vistaRegistro, "Por favor, llene los campos obligatorios.");
            return false;
        }

        int indice = vistaRegistro.cbCargo.getSelectedIndex();
        if (indice == -1) {
            JOptionPane.showMessageDialog(vistaRegistro, "Debe seleccionar un cargo.");
            return false;
        }

        Persona nuevo = new Persona();
        nuevo.setNombrePersona(vistaRegistro.txtNombre.getText());
        nuevo.setTelefono(vistaRegistro.txtTelefono.getText());
        nuevo.setCorreoElectronico(vistaRegistro.txtCorreo.getText());
        nuevo.setDireccion(vistaRegistro.txtDireccion.getText());
        nuevo.setPassword(vistaRegistro.txtTelefono.getText());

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