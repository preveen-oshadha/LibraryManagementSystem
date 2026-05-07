package gui;

import roles.*;
import security.AppSecurityManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleSelector;

    public LoginFrame() {
        setTitle("GlobeMed Healthcare - Secure Login");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Background Panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(450, 80));
        JLabel titleLabel = new JLabel("GLOBEMED LOGIN");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerPanel.add(titleLabel);
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        usernameField = new JTextField();
        usernameField.setBorder(BorderFactory.createTitledBorder("Username"));
        
        passwordField = new JPasswordField();
        passwordField.setBorder(BorderFactory.createTitledBorder("Password"));

        roleSelector = new JComboBox<>(new String[]{"Admin", "Doctor", "Nurse"});
        roleSelector.setBorder(BorderFactory.createTitledBorder("Access Role"));

        JButton loginButton = new JButton("LOGIN TO SYSTEM");
        loginButton.setBackground(new Color(41, 128, 185));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        loginButton.setFocusPainted(false);
        
        formPanel.add(usernameField);
        formPanel.add(passwordField);
        formPanel.add(roleSelector);
        formPanel.add(loginButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        add(mainPanel);

        loginButton.addActionListener(this::handleLogin);
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String roleStr = (String) roleSelector.getSelectedItem();

        try {
            java.sql.Connection conn = security.DatabaseConnection.getInstance().getConnection();
            String sql = "SELECT * FROM staff WHERE username = ? AND password = ? AND role = ?";
            java.sql.PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, roleStr);
            java.sql.ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Role role;
                switch (roleStr) {
                    case "Admin": role = new AdminRole(); break;
                    case "Doctor": role = new DoctorRole(); break;
                    case "Nurse": role = new NurseRole(); break;
                    default: role = new NurseRole();
                }

                User user = new User(role);
                System.out.println("User " + username + " logged in as " + roleStr);
                
                new DashboardFrame(user).setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials or role!", "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
        }
    }
}
