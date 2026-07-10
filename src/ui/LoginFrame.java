package ui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {

        setTitle("Project Management System");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Color background = new Color(240,244,248);
        Color primary = new Color(41,128,185);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(background);

        // ---------- Header ----------

        JLabel heading = new JLabel("Project Management System");
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(25,10,20,10));

        mainPanel.add(heading, BorderLayout.NORTH);

        // ---------- Login Card ----------

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220)),
                BorderFactory.createEmptyBorder(25,25,25,25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel userLabel = new JLabel("Username");
        JTextField userField = new JTextField(15);

        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        loginButton.setBackground(primary);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD,14));
        loginButton.setFocusPainted(false);

        gbc.gridx = 0;
        gbc.gridy = 0;
        card.add(userLabel, gbc);

        gbc.gridx = 1;
        card.add(userField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        card.add(passLabel, gbc);

        gbc.gridx = 1;
        card.add(passField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        card.add(loginButton, gbc);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(background);
        center.add(card);

        mainPanel.add(center, BorderLayout.CENTER);

        // ---------- Footer ----------

        JLabel footer = new JLabel("© Project Management System");
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setForeground(Color.GRAY);
        footer.setBorder(BorderFactory.createEmptyBorder(10,10,15,10));

        mainPanel.add(footer, BorderLayout.SOUTH);

        // ---------- Login Action ----------

        loginButton.addActionListener(e -> {

            String username = userField.getText();
            String password = new String(passField.getPassword());

            if(username.equals("admin") && password.equals("admin")){

                new DashboardFrame();

                dispose();

            }else{

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

            }

        });

        add(mainPanel);

        setVisible(true);

    }

}