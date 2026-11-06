package main.views;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.net.URL;

public class LoginView extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin;
    private JButton btnRegister;

    private final Color COLOR_GRANATE = new Color(206, 38, 38);
    private final Color COLOR_CREMA = new Color(251, 249, 241);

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
        try {
            URL imageUrl = getClass().getResource("/images/logo_cob.png");

            if (imageUrl == null) {
                String relPath = "resources" + File.separator + "images" + File.separator + "logo_cob.png";
                File cwd = new File(System.getProperty("user.dir"));
                File found = null;
                File current = cwd;
                // search upwards a few levels for resources/images/logo_cob.png
                for (int i = 0; i < 6 && current != null; i++) {
                    File candidate = new File(current, relPath);
                    if (candidate.exists()) {
                        found = candidate;
                        break;
                    }
                    current = current.getParentFile();
                }

                // fallback: check common project subfolder
                if (found == null) {
                    File alt = new File(cwd, "ProyectoIntegradorSemestre3" + File.separator + relPath);
                    if (alt.exists()) found = alt;
                }

                if (found != null) {
                    imageUrl = found.toURI().toURL();
                }
            }

            if (imageUrl == null) {
                throw new IllegalStateException("No se encontró logo_cob.png en classpath ni en resources/images");
            }

            ImageIcon iconOriginal = new ImageIcon(imageUrl);
            Image imgEscalada = iconOriginal.getImage().getScaledInstance(250, -1, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(imgEscalada));

        } catch (Exception e) {
            System.out.println("Error cargando el logo: " + e.getMessage());
            lblLogo.setText("LOGO COB");
        }
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        lblLogo.setBounds(50, 20, 250, 120);
        loginCard.add(lblLogo);


        
        JLabel lblUser = new JLabel("Correo:");
        lblUser.setBounds(40, 130, 100, 20);
        loginCard.add(lblUser);

        txtUser = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        txtUser.setOpaque(false);
        txtUser.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        txtUser.setBounds(40, 155, 270, 35);
        loginCard.add(txtUser);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(40, 210, 100, 20);
        loginCard.add(lblPass);

        txtPass = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        txtPass.setOpaque(false);
        txtPass.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        txtPass.setBounds(40, 235, 270, 35);
        loginCard.add(txtPass);

        
        btnLogin = new JButton("INGRESAR") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 25, 25));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnLogin.setBounds(40, 320, 270, 45);
        btnLogin.setBackground(COLOR_GRANATE);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setOpaque(false);
        btnLogin.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginCard.add(btnLogin);
        getRootPane().setDefaultButton(btnLogin);

        btnRegister = new JButton("REGISTRAR") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 25, 25));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnRegister.setBounds(40, 380, 270, 45);
        btnRegister.setBackground(Color.decode("#7DAACB"));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setContentAreaFilled(false);
        btnRegister.setOpaque(false);
        btnRegister.setFont(new Font("SansSerif", Font.BOLD, 14));
        loginCard.add(btnRegister);

        mainPanel.add(loginCard);

    }

    public JTextField getTxtUser() { 
            return txtUser; 
    }
    
    public JPasswordField getTxtPass() { 
        return txtPass; 
    }

    public JButton getBtnLogin() { 
        return btnLogin; 
    }

    public JButton getBtnRegister() { 
        return btnRegister; 
    }
}
