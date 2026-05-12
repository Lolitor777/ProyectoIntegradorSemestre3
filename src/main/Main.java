package main;

import main.controllers.LoginController;
import main.models.dao.PersonaDAO;
import main.views.LoginView;

public class Main {
    public static void main(String[] args) {

        LoginView vista = new LoginView();
        PersonaDAO dao = new PersonaDAO();
        
        new LoginController(vista, dao);

        vista.setVisible(true);  
    }
}
