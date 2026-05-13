package main.views;

// 1. IMPORTACIONES NECESARIAS
import javax.swing.*;
import java.awt.*;

// 2. ASEGÚRATE DE QUE EXTIENDA DE JDialog
public class RegistroAsesorView extends JDialog {
    
    public JTextField txtNombre, txtTelefono, txtCorreo, txtDireccion;
    public JComboBox<String> cbCargo;
    public JButton btnGuardar, btnCancelar;

    public RegistroAsesorView(Frame parent) {
        // Llama al constructor de JDialog (propietario, título, modalidad)
        super(parent, "Registrar Nuevo Asesor", true);
        setSize(400, 550);
        setLayout(null);
        getContentPane().setBackground(new Color(251, 249, 241)); 

        // Etiquetas e Inputs
        crearLabel("Nombre Completo:", 30, 20);
        txtNombre = crearTextField(30, 45);

        crearLabel("Teléfono:", 30, 95);
        txtTelefono = crearTextField(30, 120);

        crearLabel("Correo Electrónico:", 30, 170);
        txtCorreo = crearTextField(30, 195);

        crearLabel("Dirección:", 30, 245);
        txtDireccion = crearTextField(30, 270);

        crearLabel("Cargo / Rol:", 30, 320);
        cbCargo = new JComboBox<>();
        cbCargo.setBounds(30, 345, 320, 35);
        add(cbCargo); // Ahora 'add' funcionará porque la clase es un JDialog

        // Botones
        btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(30, 420, 150, 45);
        btnGuardar.setBackground(new Color(206, 38, 38)); // Color Granate COB
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        add(btnGuardar);

        btnCancelar = new JButton("CANCELAR");
        btnCancelar.setBounds(200, 420, 150, 45);
        add(btnCancelar);

        setLocationRelativeTo(parent);
    }

    // Métodos auxiliares para evitar repetir código
    private void crearLabel(String texto, int x, int y) {
        JLabel label = new JLabel(texto);
        label.setBounds(x, y, 200, 20);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        this.add(label);
    }

    private JTextField crearTextField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 320, 35);
        this.add(field);
        return field;
    }
}