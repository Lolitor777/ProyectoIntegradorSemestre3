package main.views;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.CodeSource;
import java.security.ProtectionDomain;
import org.kordamp.ikonli.materialdesign.MaterialDesign;
import org.kordamp.ikonli.swing.FontIcon;

public class RegisterView extends JFrame {
    private JTextField nombre;
    private JTextField telefono;
    private JTextField correo;
    private JTextField direccion;
    private JPasswordField contrasenia;
    private JButton btnRegister;
    private JButton btnBackToLogin;
    private JButton btnTogglePassword;

    private static final Color COLOR_GRANATE = new Color(112, 12, 49);
    private static final Color COLOR_GRANATE_HOVER = new Color(137, 24, 62);
    private static final Color COLOR_AZUL = new Color(119, 157, 181);
    private static final Color COLOR_AZUL_HOVER = new Color(101, 140, 165);
    private static final Color COLOR_CREMA = new Color(250, 245, 235);
    private static final Color COLOR_DORADO = new Color(190, 151, 83);
    private static final Color COLOR_TEXTO = new Color(78, 64, 67);
    private static final Color COLOR_PLACEHOLDER = new Color(132, 126, 126);

    private boolean passwordVisible;
    private char passwordEchoChar;

    public RegisterView() {
        setTitle("COB - Registro");
        setSize(500, 760);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(COLOR_CREMA);
        setContentPane(mainPanel);

        JPanel registerCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(74, 48, 41, 28));
                g2.fill(new RoundRectangle2D.Double(4, 7, getWidth() - 8, getHeight() - 11, 30, 30));
                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 8, getHeight() - 8, 30, 30));
                g2.setColor(COLOR_DORADO);
                g2.setStroke(new BasicStroke(1.2f));
                g2.draw(new RoundRectangle2D.Double(0.6, 0.6, getWidth() - 9.2, getHeight() - 9.2, 30, 30));
                g2.dispose();
            }
        };
        registerCard.setOpaque(false);
        registerCard.setLayout(new BoxLayout(registerCard, BoxLayout.Y_AXIS));
        registerCard.setBorder(new EmptyBorder(24, 34, 24, 34));
        registerCard.setPreferredSize(new Dimension(410, 700));
        registerCard.setMinimumSize(new Dimension(410, 700));
        registerCard.setMaximumSize(new Dimension(410, 700));
        registerCard.setBackground(new Color(255, 253, 248));

        registerCard.add(createHeader());
        registerCard.add(Box.createVerticalStrut(2));

        JLabel title = new JLabel("Crear cuenta");
        title.setFont(new Font(Font.SERIF, Font.PLAIN, 32));
        title.setForeground(COLOR_GRANATE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerCard.add(title);

        JLabel subtitle = new JLabel("Completa tus datos para registrarte");
        subtitle.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 15));
        subtitle.setForeground(new Color(103, 96, 96));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerCard.add(Box.createVerticalStrut(3));
        registerCard.add(subtitle);
        registerCard.add(Box.createVerticalStrut(18));

        nombre = new PlaceholderTextField("Nombre completo");
        registerCard.add(createInput(nombre, MaterialDesign.MDI_ACCOUNT, null));
        registerCard.add(Box.createVerticalStrut(12));

        telefono = new PlaceholderTextField("Teléfono");
        registerCard.add(createInput(telefono, MaterialDesign.MDI_PHONE, null));
        registerCard.add(Box.createVerticalStrut(12));

        correo = new PlaceholderTextField("Correo electrónico");
        registerCard.add(createInput(correo, MaterialDesign.MDI_EMAIL, null));
        registerCard.add(Box.createVerticalStrut(12));

        contrasenia = new PlaceholderPasswordField("Contraseña");
        passwordEchoChar = contrasenia.getEchoChar();
        btnTogglePassword = new JButton(createIcon(MaterialDesign.MDI_EYE, COLOR_DORADO));
        btnTogglePassword.setToolTipText("Mostrar contraseña");
        btnTogglePassword.getAccessibleContext().setAccessibleName("Mostrar u ocultar contraseña");
        btnTogglePassword.setBorderPainted(false);
        btnTogglePassword.setContentAreaFilled(false);
        btnTogglePassword.setFocusPainted(false);
        btnTogglePassword.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnTogglePassword.addActionListener(e -> togglePasswordVisibility());
        registerCard.add(createInput(contrasenia, MaterialDesign.MDI_LOCK, btnTogglePassword));
        registerCard.add(Box.createVerticalStrut(12));

        direccion = new PlaceholderTextField("Dirección");
        registerCard.add(createInput(direccion, MaterialDesign.MDI_MAP_MARKER, null));
        registerCard.add(Box.createVerticalStrut(22));

        btnRegister = createButton("REGISTRAR E INGRESAR");
        registerCard.add(btnRegister);
        registerCard.add(Box.createVerticalStrut(12));

        btnBackToLogin = createButton("YA TENGO CUENTA", COLOR_AZUL, COLOR_AZUL_HOVER);
        registerCard.add(btnBackToLogin);

        mainPanel.add(registerCard);
        getRootPane().setDefaultButton(btnRegister);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        header.setOpaque(false);
        header.setPreferredSize(new Dimension(342, 84));
        header.setMinimumSize(new Dimension(342, 84));
        header.setMaximumSize(new Dimension(342, 84));
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel logo = new JLabel();
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL imageUrl = findLogoResource();
            if (imageUrl == null) {
                throw new IllegalStateException("No se encontró logo_cob.png en classpath ni en resources/images");
            }
            Image image = new ImageIcon(imageUrl).getImage().getScaledInstance(310, -1, Image.SCALE_SMOOTH);
            logo.setIcon(new ImageIcon(image));
        } catch (Exception e) {
            System.err.println("Error cargando el logo: " + e.getMessage());
            logo.setText("COB");
            logo.setFont(new Font(Font.SERIF, Font.BOLD, 32));
            logo.setForeground(COLOR_GRANATE);
        }
        logo.setPreferredSize(new Dimension(342, 80));
        header.add(logo);
        return header;
    }

    private URL findLogoResource() throws URISyntaxException, MalformedURLException {
        URL imageUrl = getClass().getResource("/images/logo_cob.png");
        if (imageUrl != null) {
            return imageUrl;
        }

        imageUrl = findLogoFrom(new File(System.getProperty("user.dir")));
        if (imageUrl != null) {
            return imageUrl;
        }

        ProtectionDomain protectionDomain = getClass().getProtectionDomain();
        CodeSource codeSource = protectionDomain == null ? null : protectionDomain.getCodeSource();
        URL classLocation = codeSource == null ? null : codeSource.getLocation();
        if (classLocation != null && "file".equalsIgnoreCase(classLocation.getProtocol())) {
            return findLogoFrom(new File(classLocation.toURI()));
        }
        return null;
    }

    private URL findLogoFrom(File start) throws MalformedURLException {
        File current = start;
        for (int i = 0; i < 6 && current != null; i++) {
            File candidate = new File(current, "resources" + File.separator + "images"
                    + File.separator + "logo_cob.png");
            if (candidate.isFile()) {
                return candidate.toURI().toURL();
            }
            current = current.getParentFile();
        }
        return null;
    }

    private JPanel createInput(JTextField field, MaterialDesign icon, JButton trailingButton) {
        JPanel input = new JPanel(new BorderLayout(8, 0)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth() - 1, getHeight() - 1, 26, 26));
                g2.setColor(field.isFocusOwner() || (trailingButton != null && trailingButton.isFocusOwner())
                        ? COLOR_GRANATE : COLOR_DORADO);
                g2.setStroke(new BasicStroke(field.isFocusOwner() ? 1.8f : 1.1f));
                g2.draw(new RoundRectangle2D.Double(0.6, 0.6, getWidth() - 2, getHeight() - 2, 26, 26));
                g2.dispose();
            }
        };
        input.setOpaque(false);
        input.setBorder(new EmptyBorder(0, 18, 0, 14));
        input.setPreferredSize(new Dimension(342, 50));
        input.setMinimumSize(new Dimension(342, 50));
        input.setMaximumSize(new Dimension(342, 50));
        input.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel iconLabel = new JLabel(createIcon(icon, COLOR_GRANATE));
        iconLabel.setPreferredSize(new Dimension(24, 24));
        input.add(iconLabel, BorderLayout.WEST);

        field.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 16));
        field.setForeground(COLOR_TEXTO);
        field.setCaretColor(COLOR_GRANATE);
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder(0, 2, 0, 2));
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                input.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                input.repaint();
            }
        });
        input.add(field, BorderLayout.CENTER);

        if (trailingButton != null) {
            trailingButton.setPreferredSize(new Dimension(28, 32));
            trailingButton.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    input.repaint();
                }

                @Override
                public void focusLost(FocusEvent e) {
                    input.repaint();
                }
            });
            input.add(trailingButton, BorderLayout.EAST);
        }
        return input;
    }

    private JButton createButton(String text) {
        return createButton(text, COLOR_GRANATE, COLOR_GRANATE_HOVER);
    }

    private JButton createButton(String text, Color color, Color hoverColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? hoverColor : color);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 28, 28));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        button.setPreferredSize(new Dimension(342, 50));
        button.setMinimumSize(new Dimension(342, 50));
        button.setMaximumSize(new Dimension(342, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 15));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);
        button.setRolloverEnabled(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void togglePasswordVisibility() {
        passwordVisible = !passwordVisible;
        contrasenia.setEchoChar(passwordVisible ? (char) 0 : passwordEchoChar);
        btnTogglePassword.setIcon(createIcon(
                passwordVisible ? MaterialDesign.MDI_EYE_OFF : MaterialDesign.MDI_EYE, COLOR_DORADO));
        btnTogglePassword.setToolTipText(passwordVisible ? "Ocultar contraseña" : "Mostrar contraseña");
    }

    private static Icon createIcon(MaterialDesign icon, Color color) {
        FontIcon fontIcon = new FontIcon();
        fontIcon.setIkon(icon);
        fontIcon.setIconSize(22);
        fontIcon.setIconColor(color);
        return fontIcon;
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

    public JButton getBtnBackToLogin() {
        return btnBackToLogin;
    }

    private static class PlaceholderTextField extends JTextField {
        private final String placeholder;

        private PlaceholderTextField(String placeholder) {
            this.placeholder = placeholder;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getDocument().getLength() == 0) {
                paintPlaceholder(g, placeholder);
            }
        }

        private void paintPlaceholder(Graphics g, String text) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(COLOR_PLACEHOLDER);
            g2.setFont(getFont());
            Insets insets = getInsets();
            FontMetrics metrics = g2.getFontMetrics();
            g2.drawString(text, insets.left, (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent());
            g2.dispose();
        }
    }

    private static class PlaceholderPasswordField extends JPasswordField {
        private final String placeholder;

        private PlaceholderPasswordField(String placeholder) {
            this.placeholder = placeholder;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getPassword().length == 0) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(COLOR_PLACEHOLDER);
                g2.setFont(getFont());
                Insets insets = getInsets();
                FontMetrics metrics = g2.getFontMetrics();
                g2.drawString(placeholder, insets.left,
                        (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent());
                g2.dispose();
            }
        }
    }
}
