package com.uni.comedor;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {
    public MenuPrincipal() {
        setTitle("Menu Principal - Comedor UNI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("Bienvenido(a) al sistema", SwingConstants.CENTER);
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD, 18f));
        add(lbl, BorderLayout.CENTER);
        setSize(480, 240);
        setLocationRelativeTo(null);
    }
}
