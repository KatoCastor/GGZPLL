package com.uni.comedor;

import javax.swing.*;
import java.awt.*;
import java.io.*;

public class LoginAppC extends JFrame {
    private final JTextField txtUser = new JTextField(12);
    private final JPasswordField txtPass = new JPasswordField(12);

    public LoginAppC() {
        setTitle("CONTROL DE ACCESO - COMEDOR UNI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12,12));

        JPanel form = new JPanel(new GridLayout(2,2,8,8));
        form.add(new JLabel("Usuario (DNI):"));
        form.add(txtUser);
        form.add(new JLabel("Contraseña (DNI):"));
        form.add(txtPass);

        JButton btn = new JButton("Ingresar");
        btn.addActionListener(e -> login());

        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(btn);

        add(new JLabel("Ingrese sus credenciales", SwingConstants.CENTER), BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }

    private void login() {
        String u = txtUser.getText().trim();
        String p = new String(txtPass.getPassword()).trim();

        if (u.isEmpty() || p.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete usuario y contraseña");
            return;
        }
        if (validarCredenciales(u, p)) {
            JOptionPane.showMessageDialog(this, "Acceso concedido");
            new MenuPrincipal().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
        }
    }

    private boolean validarCredenciales(String USUARIO, String CONTRASENA) {
        File f = new File("DATOS.TXT");
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "No se encontro DATOS.TXT en la carpeta del proyecto");
            return false;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length >= 2) {
                    String tipo = partes[0].trim();  // 1..5
                    String dni  = partes[1].trim();  // DNI (usuario y contraseña)
                    if ("12345".contains(tipo) && USUARIO.equals(dni) && CONTRASENA.equals(dni)) {
                        return true;
                    }
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error leyendo DATOS.TXT: " + ex.getMessage());
        }
        return false;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new LoginAppC().setVisible(true));
    }
}
