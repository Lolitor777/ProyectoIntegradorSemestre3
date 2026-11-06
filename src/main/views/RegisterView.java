package main.views;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.net.URL;

public class RegisterView extends JFrame {
    private JTextField nombre;
    private JTextField telefono;
    private JTextField correo;
    private JTextField direccion;
    private JPasswordField contrasenia;
    private JButton btnRegister;

    private final Color COLOR_GRANATE = new Color(206, 38, 38);
    private final Color COLOR_CREMA = new Color(251, 249, 241);

    public RegisterView () {
        setTitle("COB - Registro");
        setSize(450, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(COLOR_CREMA);
        mainPanel.setLayout(new GridBagLayout());
        add(mainPanel);

        JPanel registerCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 30, 30));
                g2.dispose();
            }
        };


        registerCard.setPreferredSize(new Dimension(350, 600));
        registerCard.setOpaque(false);
        registerCard.setLayout(null);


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
        registerCard.add(lblLogo);

        
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(40, 130, 100, 20);
        registerCard.add(lblNombre);

        nombre = new JTextField();
        nombre.setBounds(40, 155, 270, 35);
        registerCard.add(nombre);


        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(40, 215, 100, 20);
        registerCard.add(lblTelefono);

        telefono = new JTextField();
        telefono.setBounds(40, 240, 270, 35);
        registerCard.add(telefono);


        JLabel lblCorreo = new JLabel("Correo electrónico:");
        lblCorreo.setBounds(40, 290, 100, 20);
        registerCard.add(lblCorreo);

        correo = new JTextField();
        correo.setBounds(40, 315, 270, 35);
        registerCard.add(correo);


        JLabel lblContrasenia = new JLabel("Contraseña:");
        lblContrasenia.setBounds(40, 365, 100, 20);
        registerCard.add(lblContrasenia);

        contrasenia = new JPasswordField();
        contrasenia.setBounds(40, 390, 270, 35);
        registerCard.add(contrasenia);


        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setBounds(40, 440, 100, 20);
        registerCard.add(lblDireccion);

        direccion = new JTextField();
        direccion.setBounds(40, 465, 270, 35);
        registerCard.add(direccion);

        
        btnRegister = new JButton("REGISTRAR E INGRESAR");
        btnRegister.setBounds(40, 535, 270, 45);
        btnRegister.setBackground(COLOR_GRANATE);
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setFont(new Font("SansSerif", Font.BOLD, 14));
        registerCard.add(btnRegister);

        mainPanel.add(registerCard);
    }

    public JTextField getNombre() {
        return nombre;
    }


    public JTextField getTelefono() {
        return telefono;
    }


    public JTextField getCorreo() {
        return correo;
    }


    public JTextField getDireccion() {
        return direccion;
    }


    public JPasswordField getContrasenia() {
        return contrasenia;
    }


    public JButton getBtnRegister() {
        return btnRegister;
    }

}
