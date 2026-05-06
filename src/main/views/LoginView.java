package main.views;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class LoginView extends JFrame {
    private final Color COLOR_GRANATE = new Color(206, 38, 38);
    private final Color COLOR_CREMA = new Color(251, 249, 241);
    private final Color COLOR_TEXTO = new Color(51, 51, 51);

    public LoginView() {
        setTitle("COB - Iniciar Sesión");
        setSize(450, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(COLOR_CREMA);
        mainPanel.setLayout(new GridBagLayout());
        add(mainPanel);

        
        JPanel loginCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
                g2.dispose();
            }
        };

        loginCard.setPreferredSize(new Dimension(350, 450));
        loginCard.setOpaque(false);
        loginCard.setLayout(null);

        
        JLabel lblLogo = new JLabel();
        // Cargamos la imagen desde la carpeta de recursos/icons
        try {
            // Ajusta la ruta según tu estructura de carpetas
            ImageIcon iconOriginal = new ImageIcon(getClass().getResource("/resources/icons/logo_cob.png"));
            // Escalamos el logo para que quepa bien en la tarjeta (ej: 250px de ancho)
            Image imgEscalada = iconOriginal.getImage().getScaledInstance(250, -1, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(imgEscalada));
        } catch (Exception e) {
            System.out.println("Error cargando el logo: " + e.getMessage());
            lblLogo.setText("LOGO COB"); // Texto de respaldo
        }
        lblLogo.setBounds(55, 30, 250, 100); // Posición centrada arriba
        loginCard.add(lblLogo);


        // Campos
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setBounds(40, 130, 100, 20);
        loginCard.add(lblUser);

        JTextField txtUser = new JTextField();
        txtUser.setBounds(40, 155, 270, 35);
        loginCard.add(txtUser);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(40, 210, 100, 20);
        loginCard.add(lblPass);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBounds(40, 235, 270, 35);
        loginCard.add(txtPass);

        
        JButton btnLogin = new JButton("INGRESAR");
        btnLogin.setBounds(40, 320, 270, 45);
        btnLogin.setBackground(COLOR_GRANATE);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginCard.add(btnLogin);

        mainPanel.add(loginCard);
}
}
