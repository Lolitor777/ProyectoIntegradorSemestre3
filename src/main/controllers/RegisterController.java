package main.controllers;

import main.models.Persona;
import main.models.dao.PersonaDAO;
import main.views.DashboardView;
import main.views.RegisterView;

import javax.swing.JOptionPane;

public class RegisterController {
    private PersonaDAO dao;
    private RegisterView vistaRegistro;

    public RegisterController (RegisterView vistaRegistro, PersonaDAO  dao) {
        this.vistaRegistro = vistaRegistro;
        this.dao = dao;

        this.vistaRegistro.getBtnRegister().addActionListener(e -> registrar());
    }


    public void registrar () {
        String nombre = vistaRegistro.getNombre().getText();
        String telefono = vistaRegistro.getTelefono().getText();
        String correo = vistaRegistro.getCorreo().getText();
        String contrasenia = new String(vistaRegistro.getContrasenia().getPassword());
        String direccion = vistaRegistro.getDireccion().getText();

        if (!correo.isEmpty() && !contrasenia.isEmpty() && !nombre.isEmpty() && !telefono.isEmpty() && !direccion.isEmpty()) {
            boolean admin = dao.registrarAdministrador(nombre, telefono, correo, contrasenia, direccion);

            if (admin) {
                Persona p = dao.validarUsuario(correo, contrasenia);
                DashboardView dashboard = new DashboardView(p);
                dashboard.setVisible(true);
                vistaRegistro.dispose();
            } else {
                JOptionPane.showMessageDialog(vistaRegistro, "Ocurrió un error en el registro del administrador.");
            }
        } else {
            JOptionPane.showMessageDialog(vistaRegistro, "Por favor, complete todos los campos.");
        }
    }
}
