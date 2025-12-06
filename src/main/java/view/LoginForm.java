package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginForm extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public LoginForm() {
        setTitle("Login - Gestión de Equipos");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        initComponents();
    }

    private void initComponents() {
        Font labelFont = new Font("Arial", Font.BOLD, 14);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 50, 100, 25);
        lblUsuario.setFont(labelFont);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 50, 180, 25);
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(50, 100, 100, 25);
        lblPassword.setFont(labelFont);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 100, 180, 25);
        add(txtPassword);

        JButton btnLogin = new JButton("Ingresar");
        btnLogin.setBounds(120, 160, 150, 35);
        btnLogin.setBackground(new Color(0, 150, 250));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.addActionListener(this::login);
        add(btnLogin);
    }

    private void login(ActionEvent evt) {
        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        // Usuario y contraseña fijos
        if(usuario.equals("yojana.aburto@vallegrande.edu.pe") && password.equals("aburto2025")) {
            JOptionPane.showMessageDialog(this, "Bienvenida Yojana!");
            new FormEquipos().setVisible(true); // Abrir formulario principal
            this.dispose(); // Cerrar login
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrecta ❌");
        }
    }
}