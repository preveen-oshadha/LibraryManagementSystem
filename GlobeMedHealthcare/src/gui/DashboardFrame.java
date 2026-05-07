package gui;

import roles.*;
import security.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class DashboardFrame extends JFrame {

    private User currentUser;
    private JTabbedPane tabbedPane;
    private Color primaryColor = new Color(41, 128, 185); // Professional Blue
    private Color secondaryColor = new Color(236, 240, 241); // Light Grey

    public DashboardFrame(User user) {
        this.currentUser = user;
        setTitle("GlobeMed Healthcare - Management System (" + user.getRole().getClass().getSimpleName() + ")");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main Layout
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(Color.WHITE);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(primaryColor);
        header.setPreferredSize(new Dimension(1200, 80));
        JLabel titleLabel = new JLabel("  GLOBEMED HEALTHCARE MANAGEMENT SYSTEM", JLabel.LEFT);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        header.add(titleLabel, BorderLayout.WEST);
        
        JLabel roleLabel = new JLabel("Welcome, " + user.getRole().getClass().getSimpleName() + "  ", JLabel.RIGHT);
        roleLabel.setForeground(Color.WHITE);
        roleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        header.add(roleLabel, BorderLayout.EAST);
        
        mainContainer.add(header, BorderLayout.NORTH);

        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tabbedPane.setTabPlacement(JTabbedPane.TOP);

        // Add Management Tabs
        tabbedPane.addTab(" Patient Management ", createPatientPanel());
        tabbedPane.addTab(" Appointment Management ", createAppointmentPanel());
        tabbedPane.addTab(" Billing & Payments ", createBillingPanel());
        tabbedPane.addTab(" Staff Directory ", createStaffPanel());
        tabbedPane.addTab(" System Reports ", createReportPanel());

        mainContainer.add(tabbedPane, BorderLayout.CENTER);
        add(mainContainer);

        // Permissions
        if (!(currentUser.getRole() instanceof AdminRole)) {
            tabbedPane.setEnabledAt(3, false); // Staff tab
        }
    }

    // --- PATIENT PANEL ---
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form Section
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 15));
        formPanel.setBorder(new TitledBorder("Patient Details"));
        formPanel.setPreferredSize(new Dimension(300, 200));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextArea historyArea = new JTextArea(3, 20);
        
        formPanel.add(new JLabel("Patient ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Medical History:"));
        formPanel.add(new JScrollPane(historyArea));

        // Table Section
        String[] cols = {"ID", "Name", "Medical History"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        loadData("patients", model);

        // Actions
        JPanel actionPanel = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Add Patient");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnClear = new JButton("Clear");

        actionPanel.add(btnAdd); actionPanel.add(btnUpdate); 
        actionPanel.add(btnDelete); actionPanel.add(btnClear);

        btnAdd.addActionListener(e -> {
            executeSQL("INSERT INTO patients (id, name, medical_history) VALUES (?, ?, ?)", 
                       idField.getText(), nameField.getText(), historyArea.getText());
            loadData("patients", model);
        });

        btnDelete.addActionListener(e -> {
            executeSQL("DELETE FROM patients WHERE id = ?", idField.getText());
            loadData("patients", model);
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                historyArea.setText(model.getValueAt(row, 2).toString());
            }
        });

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(formPanel, BorderLayout.NORTH);
        leftPanel.add(actionPanel, BorderLayout.CENTER);

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // --- BILLING PANEL ---
    private JPanel createBillingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 15));
        formPanel.setBorder(new TitledBorder("Billing & Payment Form"));
        formPanel.setPreferredSize(new Dimension(350, 250));

        JTextField billIdField = new JTextField(); billIdField.setEditable(false);
        JTextField pIdField = new JTextField();
        JTextField amountField = new JTextField();
        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"Pending", "Paid", "Partially Paid"});

        formPanel.add(new JLabel("Bill ID (Auto):")); formPanel.add(billIdField);
        formPanel.add(new JLabel("Patient ID:")); formPanel.add(pIdField);
        formPanel.add(new JLabel("Amount ($):")); formPanel.add(amountField);
        formPanel.add(new JLabel("Status:")); formPanel.add(statusCombo);

        String[] cols = {"Bill ID", "Patient ID", "Amount", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);
        loadData("billing", model);

        JPanel actions = new JPanel();
        JButton btnSave = new JButton("Save Bill");
        JButton btnUpdate = new JButton("Update Status");
        JButton btnDelete = new JButton("Remove Record");
        actions.add(btnSave); actions.add(btnUpdate); actions.add(btnDelete);

        btnSave.addActionListener(e -> {
            executeSQL("INSERT INTO billing (patient_id, amount, status) VALUES (?, ?, ?)", 
                       pIdField.getText(), amountField.getText(), statusCombo.getSelectedItem());
            loadData("billing", model);
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                billIdField.setText(model.getValueAt(row, 0).toString());
                pIdField.setText(model.getValueAt(row, 1).toString());
                amountField.setText(model.getValueAt(row, 2).toString());
                statusCombo.setSelectedItem(model.getValueAt(row, 3).toString());
            }
        });

        JPanel leftSide = new JPanel(new BorderLayout());
        leftSide.add(formPanel, BorderLayout.NORTH);
        leftSide.add(actions, BorderLayout.CENTER);

        panel.add(leftSide, BorderLayout.WEST);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // --- APPOINTMENT PANEL ---
    private JPanel createAppointmentPanel() {
        // Similar structure to Patients
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel form = new JPanel(new GridLayout(5, 2, 5, 10));
        form.setBorder(new TitledBorder("Appointment Scheduling"));
        form.setPreferredSize(new Dimension(300, 200));

        JTextField pNameField = new JTextField();
        JTextField dNameField = new JTextField();
        JTextField dateField = new JTextField("YYYY-MM-DD");

        form.add(new JLabel("Patient Name:")); form.add(pNameField);
        form.add(new JLabel("Doctor Name:")); form.add(dNameField);
        form.add(new JLabel("Date:")); form.add(dateField);

        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Patient", "Doctor", "Date"}, 0);
        JTable table = new JTable(model);
        loadData("appointments", model);

        JButton btnBook = new JButton("Book Now");
        btnBook.addActionListener(e -> {
            executeSQL("INSERT INTO appointments (patient_name, doctor_name, appointment_date) VALUES (?, ?, ?)", 
                       pNameField.getText(), dNameField.getText(), dateField.getText());
            loadData("appointments", model);
        });

        JPanel left = new JPanel(new BorderLayout());
        left.add(form, BorderLayout.NORTH);
        left.add(btnBook, BorderLayout.CENTER);

        panel.add(left, BorderLayout.WEST);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);

        return panel;
    }

    // --- STAFF PANEL ---
    private JPanel createStaffPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Username", "Role"}, 0);
        JTable table = new JTable(model);
        loadData("staff", model);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(new JLabel("Staff management is only available for Admins."), BorderLayout.NORTH);
        return panel;
    }

    // --- REPORT PANEL ---
    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTextArea reportArea = new JTextArea();
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);
        
        JButton btnGen = new JButton("Refresh System Report");
        btnGen.addActionListener(e -> {
            reportArea.setText("GLOBEMED SYSTEM REPORT\n=======================\n");
            reportArea.append("Generated at: " + new java.util.Date() + "\n\n");
            // Add some stats here...
            reportArea.append("Status: Active\nDatabase: globmed_dbm\n");
        });
        panel.add(btnGen, BorderLayout.NORTH);
        return panel;
    }

    // --- HELPER METHODS ---
    private void loadData(String tableName, DefaultTableModel model) {
        model.setRowCount(0);
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);
            int columnCount = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.add(rs.getObject(i));
                }
                model.addRow(row);
            }
        } catch (SQLException e) {
            System.err.println("Load Error: " + e.getMessage());
        }
    }

    private void executeSQL(String sql, Object... params) {
        try {
            Connection conn = DatabaseConnection.getInstance().getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < params.length; i++) {
                pstmt.setObject(i + 1, params[i]);
            }
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Success!", "Operation", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
