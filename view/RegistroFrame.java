package view;

import model.Usuario;
import dao.UsuarioDAO;
import javax.swing.*;
import java.util.regex.*;

public class RegistroFrame extends JFrame {
    private JTextField txtId, txtNombres, txtApellidos, txtEmail;
    private JPasswordField txtPass, txtPass2;
    private JButton btnRegistrar, btnIrLogin;

    public RegistroFrame() {
        setTitle("Registro de Usuario");
        setSize(400, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // Componentes
        JLabel lblId = new JLabel("Identificación:");
        lblId.setBounds(30, 20, 120, 25);
        txtId = new JTextField();
        txtId.setBounds(160, 20, 200, 25);

        JLabel lblNombres = new JLabel("Nombres:");
        lblNombres.setBounds(30, 60, 120, 25);
        txtNombres = new JTextField();
        txtNombres.setBounds(160, 60, 200, 25);

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setBounds(30, 100, 120, 25);
        txtApellidos = new JTextField();
        txtApellidos.setBounds(160, 100, 200, 25);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 140, 120, 25);
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 140, 200, 25);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(30, 180, 120, 25);
        txtPass = new JPasswordField();
        txtPass.setBounds(160, 180, 200, 25);
        txtPass.setEchoChar('*');

        JLabel lblPass2 = new JLabel("Repetir contraseña:");
        lblPass2.setBounds(30, 220, 130, 25);
        txtPass2 = new JPasswordField();
        txtPass2.setBounds(160, 220, 200, 25);
        txtPass2.setEchoChar('*');

        btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setBounds(160, 270, 120, 35);

        btnIrLogin = new JButton("Ya tengo cuenta");
        btnIrLogin.setBounds(160, 320, 120, 35);

        add(lblId); add(txtId);
        add(lblNombres); add(txtNombres);
        add(lblApellidos); add(txtApellidos);
        add(lblEmail); add(txtEmail);
        add(lblPass); add(txtPass);
        add(lblPass2); add(txtPass2);
        add(btnRegistrar);
        add(btnIrLogin);

        UsuarioDAO dao = new UsuarioDAO();

        btnRegistrar.addActionListener(e -> {
            String id = txtId.getText().trim();
            String nombres = txtNombres.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String email = txtEmail.getText().trim();
            String pass = new String(txtPass.getPassword());
            String pass2 = new String(txtPass2.getPassword());

            // Validaciones
            if (id.isEmpty() || nombres.isEmpty() || apellidos.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios");
                return;
            }

            // 1. Identificación: 11 caracteres numéricos, más de 5 y menos de 11? Espera, dice "más de 5 y menos de 11"
            // El enunciado dice: "identificación con valores numéricos que incluyan más de 5 y menos de 11 caracteres"
            if (!id.matches("\\d{6,10}")) {  // 6 a 10 dígitos
                JOptionPane.showMessageDialog(this, "Identificación debe tener entre 6 y 10 dígitos numéricos");
                return;
            }

            // 2. Nombres y apellidos solo letras y espacios (ejemplo "Juan Manuel")
            if (!nombres.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+") || !apellidos.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                JOptionPane.showMessageDialog(this, "Nombres y apellidos solo letras y espacios");
                return;
            }

            // 3. Contraseña: mayúscula, minúscula, número, carácter especial, 12 o más
            String regexPass = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{12,}$";
            if (!pass.matches(regexPass)) {
                JOptionPane.showMessageDialog(this, """
                        Contraseña debe tener:
                        - Al menos 12 caracteres
                        - Una mayúscula
                        - Una minúscula
                        - Un número
                        - Un carácter especial""");
                return;
            }

            if (!pass.equals(pass2)) {
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden");
                return;
            }

            if (dao.buscarPorIdentificacion(id) != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un usuario con esa identificación");
                return;
            }

            Usuario u = new Usuario(id, nombres, apellidos, email, pass);
            if (dao.registrar(u)) {
                JOptionPane.showMessageDialog(this, "¡Registro exitoso!");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar");
            }
        });

        btnIrLogin.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void limpiar() {
        txtId.setText("");
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEmail.setText("");
        txtPass.setText("");
        txtPass2.setText("");
    }
}