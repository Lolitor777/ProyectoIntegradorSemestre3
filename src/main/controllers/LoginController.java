package main.controllers;

import main.models.Persona;
import main.models.dao.PersonaDAO;
import main.views.DashboardView;
import main.views.LoginView;
import main.views.RegisterView;

import javax.swing.JOptionPane;

public class LoginController {

    private LoginView vista;
    private PersonaDAO dao;
    private RegisterView vistaRegistro;

    public LoginController(LoginView vista, PersonaDAO dao) {
        this.vista = vista;
        this.dao = dao;
        this.vistaRegistro = new RegisterView();
        
        this.vista.getBtnLogin().addActionListener(e -> autenticar());
        this.vista.getBtnRegister().addActionListener(e -> abrirRegistro());
    }

    private void autenticar() {
        String correo = vista.getTxtUser().getText();
        String pass = new String(vista.getTxtPass().getPassword());

        if (!correo.isEmpty() && !pass.isEmpty()) {
            Persona p = dao.validarUsuario(correo, pass);

            if (p != null) {
                DashboardView dashboard = new DashboardView();
                dashboard.setVisible(true);
                vista.dispose();
            } else {
                JOptionPane.showMessageDialog(vista, "Acceso denegado: Credenciales incorrectas.");
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos.");
        }
    }

    private void abrirRegistro() {
        new RegisterController(vistaRegistro, dao);
        vistaRegistro.setVisible(true); 
        vista.dispose();
    }

    
}
