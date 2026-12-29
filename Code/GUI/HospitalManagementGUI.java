package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;


public class HospitalManagementGUI {
    private JFrame mainFrame;
    private JPanel currentPanel;
    private Connection connection;

    private void connectToDatabase() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
            System.out.println("Database connected successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame,
                    "Could not connect to database.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }



    public HospitalManagementGUI() {
        mainFrame = new JFrame("Hospital Management System");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(900, 600);
        mainFrame.setLocationRelativeTo(null);

        connectToDatabase();
        showMainMenu();

        mainFrame.setVisible(true);
    }

    private void showMainMenu() {
        if (currentPanel != null) {
            mainFrame.remove(currentPanel);
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Hospital Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        panel.add(titleLabel, gbc);

        JButton patientBtn = new JButton("Patient");
        patientBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        patientBtn.addActionListener(e -> showPatientMenu());
        panel.add(patientBtn, gbc);

        JButton doctorBtn = new JButton("Doctor");
        doctorBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        doctorBtn.addActionListener(e -> showDoctorMenu());
        panel.add(doctorBtn, gbc);

        JButton staffBtn = new JButton("Staff");
        staffBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        staffBtn.addActionListener(e -> showStaffMenu());
        panel.add(staffBtn, gbc);

        JButton pharmacyBtn = new JButton("Pharmacy");
        pharmacyBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        pharmacyBtn.addActionListener(e -> showPharmacyMenu());
        panel.add(pharmacyBtn, gbc);

        JButton adminBtn = new JButton("Admin");
        adminBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        adminBtn.addActionListener(e -> showAdminMenu());
        panel.add(adminBtn, gbc);

        JButton exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("Arial", Font.PLAIN, 16));
        exitBtn.addActionListener(e -> System.exit(0));
        panel.add(exitBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    private void showPatientMenu() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Patient Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        JButton makeAppointmentBtn = new JButton("Make an Appointment");
        makeAppointmentBtn.addActionListener(e -> new PatientAppointmentGUI());
        panel.add(makeAppointmentBtn, gbc);

        JButton viewDetailsBtn = new JButton("View Appointment Details");
        viewDetailsBtn.addActionListener(e -> showPatientDetailsDialog());
        panel.add(viewDetailsBtn, gbc);

        JButton generateBillBtn = new JButton("Generate Bill");
        generateBillBtn.addActionListener(e -> showBillingDialog());
        panel.add(generateBillBtn, gbc);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> showMainMenu());
        panel.add(backBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    private void showDoctorMenu() {
        if (!authenticateUser("doctor")) {
            return;
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Doctor Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        JButton viewPatientsBtn = new JButton("View Assigned Patients");
        viewPatientsBtn.addActionListener(e -> showAssignedPatientsDialog());
        panel.add(viewPatientsBtn, gbc);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> showMainMenu());
        panel.add(backBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    private void showStaffMenu() {
        if (!authenticateUser("staff")) {
            return;
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Staff Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        JButton viewRoomBtn = new JButton("View Assigned Room");
        viewRoomBtn.addActionListener(e -> showAssignedRoomDialog());
        panel.add(viewRoomBtn, gbc);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> showMainMenu());
        panel.add(backBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    private void showPharmacyMenu() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Pharmacy Menu");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        JButton buyMedicineBtn = new JButton("Buy Medicine");
        buyMedicineBtn.addActionListener(e -> new PharmacyGUI());
        panel.add(buyMedicineBtn, gbc);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> showMainMenu());
        panel.add(backBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    private void showAdminMenu() {
        if (!authenticateUser("admin")) {
            return;
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Admin Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        JButton managePatientsBtn = new JButton("Manage Patients");
        managePatientsBtn.addActionListener(e -> showPatientManagement());
        panel.add(managePatientsBtn, gbc);

        JButton manageDoctorsBtn = new JButton("Manage Doctors");
        manageDoctorsBtn.addActionListener(e -> showDoctorManagement());
        panel.add(manageDoctorsBtn, gbc);

        JButton manageStaffBtn = new JButton("Manage Staff");
        manageStaffBtn.addActionListener(e -> showStaffManagement());
        panel.add(manageStaffBtn, gbc);

        JButton managePharmacyBtn = new JButton("Manage Pharmacy");
        managePharmacyBtn.addActionListener(e -> showPharmacyManagement());
        panel.add(managePharmacyBtn, gbc);

        // Add the new Order History button
        JButton orderHistoryBtn = new JButton("Order History");
        orderHistoryBtn.addActionListener(e -> showOrderHistory());
        panel.add(orderHistoryBtn, gbc);

        JButton backBtn = new JButton("Back to Main Menu");
        backBtn.addActionListener(e -> showMainMenu());
        panel.add(backBtn, gbc);

        currentPanel = panel;
        mainFrame.setContentPane(panel);
        mainFrame.revalidate();
    }

    // Authentication method
    private boolean authenticateUser(String userType) {
        String passkey = JOptionPane.showInputDialog(mainFrame, "Enter " + userType + " passkey:");
        if (passkey == null) return false; // User clicked cancel

        String correctPasskey = "";
        switch (userType) {
            case "doctor":
                correctPasskey = "doctor123";
                break;
            case "staff":
                correctPasskey = "staff123";
                break;
            case "admin":
                correctPasskey = "admin123";
                break;
        }

        if (!passkey.equals(correctPasskey)) {
            JOptionPane.showMessageDialog(mainFrame, "Incorrect passkey. Access denied.",
                    "Authentication Failed", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // Other dialog methods would be implemented similarly
    private void showPatientDetailsDialog() {
        String patientIdStr = JOptionPane.showInputDialog(mainFrame, "Enter Patient ID:");
        if (patientIdStr == null || patientIdStr.trim().isEmpty()) return;

        try {
            int patientId = Integer.parseInt(patientIdStr);
            StringBuilder details = new StringBuilder();

            // Query database for patient details
            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM patient WHERE id = " + patientId)) {

                if (rs.next()) {
                    details.append("Patient Details:\n");
                    details.append("ID: ").append(rs.getInt("id")).append("\n");
                    details.append("Name: ").append(rs.getString("name")).append("\n");
                    details.append("Age: ").append(rs.getString("age")).append("\n");
                    details.append("Gender: ").append(rs.getString("gender")).append("\n");
                    details.append("Contact: ").append(rs.getString("contactNum")).append("\n");
                    details.append("Address: ").append(rs.getString("address")).append("\n");
                    details.append("Medical Issue: ").append(rs.getString("medicalissue")).append("\n");

                    // Get doctor details
                    int doctorId = rs.getInt("doctor_id");
                    try (Statement doctorStmt = connection.createStatement();
                         ResultSet doctorRs = doctorStmt.executeQuery("SELECT * FROM doctor WHERE id = " + doctorId)) {

                        if (doctorRs.next()) {
                            details.append("\nAppointed Doctor:\n");
                            details.append("ID: ").append(doctorRs.getInt("id")).append("\n");
                            details.append("Name: ").append(doctorRs.getString("name")).append("\n");
                            details.append("Specialist: ").append(doctorRs.getString("specialist")).append("\n");
                        }
                    }

                    // Get room details if available
                    String roomId = rs.getString("room_id");
                    if (roomId != null && !roomId.equals("None")) {
                        details.append("\nAppointed Room: ").append(roomId).append("\n");

                        // Get staff details if available
                        int staffId = rs.getInt("staff_id");
                        if (staffId > 0) {
                            try (Statement staffStmt = connection.createStatement();
                                 ResultSet staffRs = staffStmt.executeQuery("SELECT * FROM staff WHERE id = " + staffId)) {

                                if (staffRs.next()) {
                                    details.append("\nRoom Assistant:\n");
                                    details.append("ID: ").append(staffRs.getInt("id")).append("\n");
                                    details.append("Name: ").append(staffRs.getString("name")).append("\n");
                                }
                            }
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "Patient not found with ID: " + patientId,
                            "Not Found", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            JTextArea textArea = new JTextArea(details.toString(), 20, 50);
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            JOptionPane.showMessageDialog(mainFrame, scrollPane, "Patient Details", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "Invalid Patient ID format",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame, "Database error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showBillingDialog() {
        String patientIdStr = JOptionPane.showInputDialog(mainFrame, "Enter Patient ID:");
        if (patientIdStr == null || patientIdStr.trim().isEmpty()) return;

        String daysStr = JOptionPane.showInputDialog(mainFrame, "Enter Days Stayed/Visited:");
        if (daysStr == null || daysStr.trim().isEmpty()) return;

        try {
            int patientId = Integer.parseInt(patientIdStr);
            int days = Integer.parseInt(daysStr);

            // Get patient's room type
            String roomType = "None";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT room_id FROM patient WHERE id = " + patientId);

            if (rs.next()) {
                String roomId = rs.getString("room_id");
                if (roomId != null && !roomId.equals("None")) {
                    if (roomId.contains("ICU")) {
                        roomType = "ICU";
                    } else if (roomId.contains("OT")) {
                        roomType = "Operation Theatre";
                    } else if (roomId.contains("Regular")) {
                        roomType = "Regular Room";
                    }
                }
            }

            // Calculate bill
            int roomRent = 0;
            if (!roomType.equals("None")) {
                ResultSet roomRs = stmt.executeQuery("SELECT cost FROM room WHERE type = '" + roomType + "'");
                if (roomRs.next()) {
                    roomRent = roomRs.getInt("cost");
                }
            }

            int doctorFee = 1200 + (500 * (Math.max(0, days - 1)));
            int totalRoomRent = roomRent * days;
            int totalBill = doctorFee + totalRoomRent;

            // Display bill
            StringBuilder bill = new StringBuilder();
            bill.append("=== Billing Summary ===\n\n");
            bill.append("Doctor Fee: ").append(doctorFee).append(" taka\n");
            bill.append("  (1200 for the first day, 500 for subsequent days)\n");
            bill.append("Room Rent (").append(roomType).append("): ").append(totalRoomRent).append(" taka\n");
            bill.append("Total Bill: ").append(totalBill).append(" taka");

            JTextArea textArea = new JTextArea(bill.toString(), 10, 40);
            textArea.setEditable(false);
            JOptionPane.showMessageDialog(mainFrame, textArea, "Patient Bill", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "Invalid number format",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame, "Database error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAssignedPatientsDialog() {
        // First get doctor ID
        String doctorIdStr = JOptionPane.showInputDialog(mainFrame, "Enter Your Doctor ID:");
        if (doctorIdStr == null || doctorIdStr.trim().isEmpty()) return;

        try {
            int doctorId = Integer.parseInt(doctorIdStr);

            // Show list of patients first
            StringBuilder patientsList = new StringBuilder();
            patientsList.append("Patients under your care:\n\n");

            boolean hasPatients = false;
            ArrayList<Object> patientIds = new ArrayList<>();

            try (Statement stmt = connection.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, name FROM patient WHERE doctor_id = " + doctorId)) {

                while (rs.next()) {
                    hasPatients = true;
                    patientIds.add(rs.getInt("id"));
                    patientsList.append("ID: ").append(rs.getInt("id"))
                            .append(" | Name: ").append(rs.getString("name"))
                            .append("\n");
                }
            }

            if (!hasPatients) {
                JOptionPane.showMessageDialog(mainFrame, "No patients currently assigned to you.",
                        "No Patients", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            // Show the list of patients
            JTextArea listArea = new JTextArea(patientsList.toString(), 15, 40);
            listArea.setEditable(false);
            JScrollPane listScrollPane = new JScrollPane(listArea);
            JOptionPane.showMessageDialog(mainFrame, listScrollPane, "Your Patients", JOptionPane.INFORMATION_MESSAGE);

            // Ask for patient ID to view details (single selection, no loop)
            String patientIdStr = JOptionPane.showInputDialog(mainFrame,
                    "Enter Patient ID to view full details:");
            if (patientIdStr == null || patientIdStr.trim().isEmpty()) return;

            try {
                int patientId = Integer.parseInt(patientIdStr);

                // Verify patient belongs to this doctor
                boolean validPatient = false;
                try (Statement verifyStmt = connection.createStatement();
                     ResultSet verifyRs = verifyStmt.executeQuery(
                             "SELECT id FROM patient WHERE id = " + patientId +
                                     " AND doctor_id = " + doctorId)) {
                    validPatient = verifyRs.next();
                }

                if (!validPatient) {
                    JOptionPane.showMessageDialog(mainFrame,
                            "Error: This patient is not under your care.",
                            "Invalid Patient", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Get full patient details
                StringBuilder details = new StringBuilder();
                details.append("Patient Details:\n\n");

                try (Statement detailStmt = connection.createStatement();
                     ResultSet detailRs = detailStmt.executeQuery(
                             "SELECT * FROM patient WHERE id = " + patientId)) {

                    if (detailRs.next()) {
                        details.append("ID: ").append(detailRs.getInt("id")).append("\n");
                        details.append("Name: ").append(detailRs.getString("name")).append("\n");
                        details.append("Age: ").append(detailRs.getString("age")).append("\n");
                        details.append("Gender: ").append(detailRs.getString("gender")).append("\n");
                        details.append("Contact Number: ").append(detailRs.getString("contactNum")).append("\n");
                        details.append("Patient Problem: ").append(detailRs.getString("medicalissue")).append("\n");
                        details.append("Appointed Room ID: ").append(
                                detailRs.getString("room_id") != null ? detailRs.getString("room_id") : "null").append("\n");
                        details.append("Appointed Room Assistant: \n");

                        if (detailRs.getObject("staff_id") != null) {
                            int staffId = detailRs.getInt("staff_id");
                            try (Statement staffStmt = connection.createStatement();
                                 ResultSet staffRs = staffStmt.executeQuery(
                                         "SELECT id, name FROM staff WHERE id = " + staffId)) {

                                if (staffRs.next()) {
                                    details.append("ID: ").append(staffRs.getInt("id")).append("\n");
                                    details.append("Name: ").append(staffRs.getString("name")).append("\n");
                                }
                            }
                        } else {
                            details.append("ID: None\n");
                            details.append("Name: None\n");
                        }
                    }
                }

                // Show the details
                JTextArea detailsArea = new JTextArea(details.toString(), 20, 40);
                detailsArea.setEditable(false);
                JScrollPane detailsScrollPane = new JScrollPane(detailsArea);
                JOptionPane.showMessageDialog(mainFrame, detailsScrollPane,
                        "Patient Details", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(mainFrame, "Please enter a valid patient ID",
                        "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "Invalid Doctor ID format",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame, "Database error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAssignedRoomDialog() {
        String staffIdStr = JOptionPane.showInputDialog(mainFrame, "Enter Your Staff ID:");
        if (staffIdStr == null || staffIdStr.trim().isEmpty()) return;

        try {
            int staffId = Integer.parseInt(staffIdStr);

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT name, age, gender, contactNum, room FROM staff WHERE id = " + staffId);

            if (rs.next()) {
                StringBuilder details = new StringBuilder();
                details.append("Staff Information:\n\n");
                details.append("ID: ").append(staffId).append("\n");
                details.append("Name: ").append(rs.getString("name")).append("\n");
                details.append("Age: ").append(rs.getString("age")).append("\n");
                details.append("Gender: ").append(rs.getString("gender")).append("\n");
                details.append("Contact: ").append(rs.getString("contactNum")).append("\n\n");
                details.append("Assigned Room: ").append(
                        rs.getString("room") != null ? rs.getString("room") : "None");

                JTextArea textArea = new JTextArea(details.toString(), 10, 30);
                textArea.setEditable(false);
                JOptionPane.showMessageDialog(mainFrame, textArea, "Staff Details", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(mainFrame, "Staff not found with ID: " + staffId,
                        "Not Found", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(mainFrame, "Invalid Staff ID format",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(mainFrame, "Database error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showPatientManagement() {
        JFrame patientFrame = new JFrame("Patient Management");
        patientFrame.setSize(1000, 600);
        patientFrame.setLocationRelativeTo(mainFrame);

        // Table setup with staff_id column
        String[] columns = {"ID", "Name", "Age", "Gender", "Contact", "Address", "Medical Issue", "Doctor ID", "Staff ID", "Room ID"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load initial data
        refreshPatientTable(model);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Add button
        JButton addBtn = new JButton("Add Patient");
        addBtn.addActionListener(e -> {
            JDialog addDialog = new JDialog(patientFrame, "Add New Patient", true);
            addDialog.setLayout(new GridLayout(0, 2, 10, 10));
            addDialog.setSize(500, 550);

            // Form fields
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
            JTextField contactField = new JTextField();
            JTextField addressField = new JTextField();
            JTextField problemField = new JTextField();
            JTextField doctorIdField = new JTextField();
            JTextField staffIdField = new JTextField();
            JTextField roomIdField = new JTextField();

            // Add fields to dialog
            addDialog.add(new JLabel("Name:"));
            addDialog.add(nameField);
            addDialog.add(new JLabel("Age:"));
            addDialog.add(ageField);
            addDialog.add(new JLabel("Gender:"));
            addDialog.add(genderCombo);
            addDialog.add(new JLabel("Contact:"));
            addDialog.add(contactField);
            addDialog.add(new JLabel("Address:"));
            addDialog.add(addressField);
            addDialog.add(new JLabel("Medical Issue:"));
            addDialog.add(problemField);
            addDialog.add(new JLabel("Doctor ID:"));
            addDialog.add(doctorIdField);
            addDialog.add(new JLabel("Staff ID (optional):"));
            addDialog.add(staffIdField);
            addDialog.add(new JLabel("Room ID (optional):"));
            addDialog.add(roomIdField);

            JButton saveBtn = new JButton("Save");
            saveBtn.addActionListener(ev -> {
                try {
                    String sql = "INSERT INTO patient (name, age, gender, contactNum, address, medicalissue, " +
                            "doctor_id, staff_id, room_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                    PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    pstmt.setString(1, nameField.getText());
                    pstmt.setInt(2, Integer.parseInt(ageField.getText()));
                    pstmt.setString(3, (String) genderCombo.getSelectedItem());
                    pstmt.setString(4, contactField.getText());
                    pstmt.setString(5, addressField.getText());
                    pstmt.setString(6, problemField.getText());
                    pstmt.setInt(7, Integer.parseInt(doctorIdField.getText()));
                    pstmt.setObject(8, staffIdField.getText().isEmpty() ? null : Integer.parseInt(staffIdField.getText()));
                    pstmt.setString(9, roomIdField.getText().isEmpty() ? null : roomIdField.getText());

                    pstmt.executeUpdate();

                    // Get generated ID
                    ResultSet rs = pstmt.getGeneratedKeys();
                    if (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt(1),
                                nameField.getText(),
                                ageField.getText(),
                                genderCombo.getSelectedItem(),
                                contactField.getText(),
                                addressField.getText(),
                                problemField.getText(),
                                doctorIdField.getText(),
                                staffIdField.getText().isEmpty() ? null : staffIdField.getText(),
                                roomIdField.getText().isEmpty() ? null : roomIdField.getText()
                        });
                    }

                    JOptionPane.showMessageDialog(addDialog, "Patient added successfully!");
                    addDialog.dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(addDialog, "Error adding patient: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addDialog, "Please enter valid numbers for age, doctor ID, and staff ID",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            addDialog.add(saveBtn);
            addDialog.setVisible(true);
        });
        buttonPanel.add(addBtn);

        // Edit button
        JButton editBtn = new JButton("Edit Patient");
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int patientId = (int) table.getValueAt(selectedRow, 0);

                JDialog editDialog = new JDialog(patientFrame, "Edit Patient", true);
                editDialog.setLayout(new GridLayout(0, 2, 10, 10));
                editDialog.setSize(500, 550);

                // Form fields with current values
                JTextField nameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
                JTextField ageField = new JTextField(table.getValueAt(selectedRow, 2).toString());
                JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
                genderCombo.setSelectedItem(table.getValueAt(selectedRow, 3));
                JTextField contactField = new JTextField(table.getValueAt(selectedRow, 4).toString());
                JTextField addressField = new JTextField(table.getValueAt(selectedRow, 5).toString());
                JTextField problemField = new JTextField(table.getValueAt(selectedRow, 6).toString());
                JTextField doctorIdField = new JTextField(table.getValueAt(selectedRow, 7).toString());
                JTextField staffIdField = new JTextField(
                        table.getValueAt(selectedRow, 8) != null ? table.getValueAt(selectedRow, 8).toString() : "");
                JTextField roomIdField = new JTextField(
                        table.getValueAt(selectedRow, 9) != null ? table.getValueAt(selectedRow, 9).toString() : "");

                // Add fields to dialog
                editDialog.add(new JLabel("Name:"));
                editDialog.add(nameField);
                editDialog.add(new JLabel("Age:"));
                editDialog.add(ageField);
                editDialog.add(new JLabel("Gender:"));
                editDialog.add(genderCombo);
                editDialog.add(new JLabel("Contact:"));
                editDialog.add(contactField);
                editDialog.add(new JLabel("Address:"));
                editDialog.add(addressField);
                editDialog.add(new JLabel("Medical Issue:"));
                editDialog.add(problemField);
                editDialog.add(new JLabel("Doctor ID:"));
                editDialog.add(doctorIdField);
                editDialog.add(new JLabel("Staff ID:"));
                editDialog.add(staffIdField);
                editDialog.add(new JLabel("Room ID:"));
                editDialog.add(roomIdField);

                JButton saveBtn = new JButton("Save");
                saveBtn.addActionListener(ev -> {
                    try {
                        String sql = "UPDATE patient SET name = ?, age = ?, gender = ?, contactNum = ?, " +
                                "address = ?, medicalissue = ?, doctor_id = ?, staff_id = ?, room_id = ? WHERE id = ?";

                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setString(1, nameField.getText());
                        pstmt.setInt(2, Integer.parseInt(ageField.getText()));
                        pstmt.setString(3, (String) genderCombo.getSelectedItem());
                        pstmt.setString(4, contactField.getText());
                        pstmt.setString(5, addressField.getText());
                        pstmt.setString(6, problemField.getText());
                        pstmt.setInt(7, Integer.parseInt(doctorIdField.getText()));
                        pstmt.setObject(8, staffIdField.getText().isEmpty() ? null : Integer.parseInt(staffIdField.getText()));
                        pstmt.setString(9, roomIdField.getText().isEmpty() ? null : roomIdField.getText());
                        pstmt.setInt(10, patientId);

                        pstmt.executeUpdate();

                        // Update table row
                        table.setValueAt(nameField.getText(), selectedRow, 1);
                        table.setValueAt(ageField.getText(), selectedRow, 2);
                        table.setValueAt(genderCombo.getSelectedItem(), selectedRow, 3);
                        table.setValueAt(contactField.getText(), selectedRow, 4);
                        table.setValueAt(addressField.getText(), selectedRow, 5);
                        table.setValueAt(problemField.getText(), selectedRow, 6);
                        table.setValueAt(doctorIdField.getText(), selectedRow, 7);
                        table.setValueAt(staffIdField.getText().isEmpty() ? null : staffIdField.getText(), selectedRow, 8);
                        table.setValueAt(roomIdField.getText().isEmpty() ? null : roomIdField.getText(), selectedRow, 9);

                        JOptionPane.showMessageDialog(editDialog, "Patient updated successfully!");
                        editDialog.dispose();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(editDialog, "Error updating patient: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(editDialog, "Please enter valid numbers for age, doctor ID, and staff ID",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });

                editDialog.add(saveBtn);
                editDialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(patientFrame, "Please select a patient first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(editBtn);

        // Delete button
        JButton deleteBtn = new JButton("Delete Patient");
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int patientId = (int) table.getValueAt(selectedRow, 0);

                int confirm = JOptionPane.showConfirmDialog(patientFrame,
                        "Are you sure you want to delete patient with ID " + patientId + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        String sql = "DELETE FROM patient WHERE id = ?";
                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setInt(1, patientId);

                        int rowsAffected = pstmt.executeUpdate();
                        if (rowsAffected > 0) {
                            model.removeRow(selectedRow);
                            JOptionPane.showMessageDialog(patientFrame, "Patient deleted successfully");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(patientFrame, "Error deleting patient: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(patientFrame, "Please select a patient first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(deleteBtn);

        // Refresh button
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshPatientTable(model));
        buttonPanel.add(refreshBtn);

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout());
        JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> {
            String searchTerm = searchField.getText().trim();
            if (!searchTerm.isEmpty()) {
                try {
                    String sql = "SELECT * FROM patient WHERE name LIKE ? OR contactNum LIKE ? OR medicalissue LIKE ?";
                    PreparedStatement pstmt = connection.prepareStatement(sql);
                    pstmt.setString(1, "%" + searchTerm + "%");
                    pstmt.setString(2, "%" + searchTerm + "%");
                    pstmt.setString(3, "%" + searchTerm + "%");

                    ResultSet rs = pstmt.executeQuery();
                    model.setRowCount(0); // Clear table

                    while (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getString("age"),
                                rs.getString("gender"),
                                rs.getString("contactNum"),
                                rs.getString("address"),
                                rs.getString("medicalissue"),
                                rs.getInt("doctor_id"),
                                rs.getObject("staff_id"),
                                rs.getString("room_id")
                        });
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            } else {
                refreshPatientTable(model);
            }
        });
        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        patientFrame.add(mainPanel);
        patientFrame.setVisible(true);
    }

    // Updated refresh method to include staff_id
    private void refreshPatientTable(DefaultTableModel model) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM patient");
            model.setRowCount(0); // Clear table

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("age"),
                        rs.getString("gender"),
                        rs.getString("contactNum"),
                        rs.getString("address"),
                        rs.getString("medicalissue"),
                        rs.getInt("doctor_id"),
                        rs.getObject("staff_id"),
                        rs.getString("room_id")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    private void showDoctorManagement() {
        JFrame doctorFrame = new JFrame("Doctor Management");
        doctorFrame.setSize(800, 500);
        doctorFrame.setLocationRelativeTo(mainFrame);

        // Table setup
        String[] columns = {"ID", "Name", "Specialist", "Age", "Gender", "Contact"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load initial data
        refreshDoctorTable(model);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Add button
        JButton addBtn = new JButton("Add Doctor");
        addBtn.addActionListener(e -> {
            JDialog addDialog = new JDialog(doctorFrame, "Add New Doctor", true);
            addDialog.setLayout(new GridLayout(0, 2, 10, 10));
            addDialog.setSize(400, 300);

            // Form fields
            JTextField nameField = new JTextField();
            JTextField specialistField = new JTextField();
            JTextField ageField = new JTextField();
            JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
            JTextField contactField = new JTextField();

            // Add fields to dialog
            addDialog.add(new JLabel("Name:"));
            addDialog.add(nameField);
            addDialog.add(new JLabel("Specialist:"));
            addDialog.add(specialistField);
            addDialog.add(new JLabel("Age:"));
            addDialog.add(ageField);
            addDialog.add(new JLabel("Gender:"));
            addDialog.add(genderCombo);
            addDialog.add(new JLabel("Contact:"));
            addDialog.add(contactField);

            JButton saveBtn = new JButton("Save");
            saveBtn.addActionListener(ev -> {
                try {
                    String sql = "INSERT INTO doctor (name, specialist, age, gender, contactNum) " +
                            "VALUES (?, ?, ?, ?, ?)";

                    PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    pstmt.setString(1, nameField.getText());
                    pstmt.setString(2, specialistField.getText());
                    pstmt.setInt(3, Integer.parseInt(ageField.getText()));
                    pstmt.setString(4, (String) genderCombo.getSelectedItem());
                    pstmt.setString(5, contactField.getText());

                    pstmt.executeUpdate();

                    // Get generated ID
                    ResultSet rs = pstmt.getGeneratedKeys();
                    if (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt(1),
                                nameField.getText(),
                                specialistField.getText(),
                                ageField.getText(),
                                genderCombo.getSelectedItem(),
                                contactField.getText()
                        });
                    }

                    JOptionPane.showMessageDialog(addDialog, "Doctor added successfully!");
                    addDialog.dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(addDialog, "Error adding doctor: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addDialog, "Please enter a valid number for age",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            addDialog.add(saveBtn);
            addDialog.setVisible(true);
        });
        buttonPanel.add(addBtn);

        // Edit button
        JButton editBtn = new JButton("Edit Doctor");
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int doctorId = (int) table.getValueAt(selectedRow, 0);

                JDialog editDialog = new JDialog(doctorFrame, "Edit Doctor", true);
                editDialog.setLayout(new GridLayout(0, 2, 10, 10));
                editDialog.setSize(400, 300);

                // Form fields with current values
                JTextField nameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
                JTextField specialistField = new JTextField(table.getValueAt(selectedRow, 2).toString());
                JTextField ageField = new JTextField(table.getValueAt(selectedRow, 3).toString());
                JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
                genderCombo.setSelectedItem(table.getValueAt(selectedRow, 4));
                JTextField contactField = new JTextField(table.getValueAt(selectedRow, 5).toString());

                // Add fields to dialog
                editDialog.add(new JLabel("Name:"));
                editDialog.add(nameField);
                editDialog.add(new JLabel("Specialist:"));
                editDialog.add(specialistField);
                editDialog.add(new JLabel("Age:"));
                editDialog.add(ageField);
                editDialog.add(new JLabel("Gender:"));
                editDialog.add(genderCombo);
                editDialog.add(new JLabel("Contact:"));
                editDialog.add(contactField);

                JButton saveBtn = new JButton("Save");
                saveBtn.addActionListener(ev -> {
                    try {
                        String sql = "UPDATE doctor SET name = ?, specialist = ?, age = ?, " +
                                "gender = ?, contactNum = ? WHERE id = ?";

                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setString(1, nameField.getText());
                        pstmt.setString(2, specialistField.getText());
                        pstmt.setInt(3, Integer.parseInt(ageField.getText()));
                        pstmt.setString(4, (String) genderCombo.getSelectedItem());
                        pstmt.setString(5, contactField.getText());
                        pstmt.setInt(6, doctorId);

                        pstmt.executeUpdate();

                        // Update table row
                        table.setValueAt(nameField.getText(), selectedRow, 1);
                        table.setValueAt(specialistField.getText(), selectedRow, 2);
                        table.setValueAt(ageField.getText(), selectedRow, 3);
                        table.setValueAt(genderCombo.getSelectedItem(), selectedRow, 4);
                        table.setValueAt(contactField.getText(), selectedRow, 5);

                        JOptionPane.showMessageDialog(editDialog, "Doctor updated successfully!");
                        editDialog.dispose();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(editDialog, "Error updating doctor: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(editDialog, "Please enter a valid number for age",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });

                editDialog.add(saveBtn);
                editDialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(doctorFrame, "Please select a doctor first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(editBtn);

        // Delete button
        JButton deleteBtn = new JButton("Delete Doctor");
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int doctorId = (int) table.getValueAt(selectedRow, 0);

                int confirm = JOptionPane.showConfirmDialog(doctorFrame,
                        "Are you sure you want to delete doctor with ID " + doctorId + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        String sql = "DELETE FROM doctor WHERE id = ?";
                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setInt(1, doctorId);

                        int rowsAffected = pstmt.executeUpdate();
                        if (rowsAffected > 0) {
                            model.removeRow(selectedRow);
                            JOptionPane.showMessageDialog(doctorFrame, "Doctor deleted successfully");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(doctorFrame, "Error deleting doctor: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(doctorFrame, "Please select a doctor first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(deleteBtn);

        // Refresh button
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshDoctorTable(model));
        buttonPanel.add(refreshBtn);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        doctorFrame.add(mainPanel);
        doctorFrame.setVisible(true);
    }

    private void refreshDoctorTable(DefaultTableModel model) {
        try {
            model.setRowCount(0); // Clear table

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM doctor");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialist"),
                        rs.getString("age"),
                        rs.getString("gender"),
                        rs.getString("contactNum")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading doctors: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showStaffManagement() {
        JFrame staffFrame = new JFrame("Staff Management");
        staffFrame.setSize(800, 500);
        staffFrame.setLocationRelativeTo(mainFrame);

        // Table setup
        String[] columns = {"ID", "Name", "Age", "Gender", "Contact", "Assigned Room"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load initial data
        refreshStaffTable(model);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Add button
        JButton addBtn = new JButton("Add Staff");
        addBtn.addActionListener(e -> {
            JDialog addDialog = new JDialog(staffFrame, "Add New Staff", true);
            addDialog.setLayout(new GridLayout(0, 2, 10, 10));
            addDialog.setSize(400, 300);

            // Form fields
            JTextField nameField = new JTextField();
            JTextField ageField = new JTextField();
            JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
            JTextField contactField = new JTextField();
            JTextField roomField = new JTextField();

            // Add fields to dialog
            addDialog.add(new JLabel("Name:"));
            addDialog.add(nameField);
            addDialog.add(new JLabel("Age:"));
            addDialog.add(ageField);
            addDialog.add(new JLabel("Gender:"));
            addDialog.add(genderCombo);
            addDialog.add(new JLabel("Contact:"));
            addDialog.add(contactField);
            addDialog.add(new JLabel("Assigned Room (optional):"));
            addDialog.add(roomField);

            JButton saveBtn = new JButton("Save");
            saveBtn.addActionListener(ev -> {
                try {
                    String sql = "INSERT INTO staff (name, age, gender, contactNum, room) " +
                            "VALUES (?, ?, ?, ?, ?)";

                    PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    pstmt.setString(1, nameField.getText());
                    pstmt.setInt(2, Integer.parseInt(ageField.getText()));
                    pstmt.setString(3, (String) genderCombo.getSelectedItem());
                    pstmt.setString(4, contactField.getText());
                    pstmt.setString(5, roomField.getText().isEmpty() ? null : roomField.getText());

                    pstmt.executeUpdate();

                    // Get generated ID
                    ResultSet rs = pstmt.getGeneratedKeys();
                    if (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt(1),
                                nameField.getText(),
                                ageField.getText(),
                                genderCombo.getSelectedItem(),
                                contactField.getText(),
                                roomField.getText().isEmpty() ? null : roomField.getText()
                        });
                    }

                    JOptionPane.showMessageDialog(addDialog, "Staff member added successfully!");
                    addDialog.dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(addDialog, "Error adding staff: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addDialog, "Please enter a valid number for age",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            addDialog.add(saveBtn);
            addDialog.setVisible(true);
        });
        buttonPanel.add(addBtn);

        // Edit button
        JButton editBtn = new JButton("Edit Staff");
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int staffId = (int) table.getValueAt(selectedRow, 0);

                JDialog editDialog = new JDialog(staffFrame, "Edit Staff", true);
                editDialog.setLayout(new GridLayout(0, 2, 10, 10));
                editDialog.setSize(400, 300);

                // Form fields with current values
                JTextField nameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
                JTextField ageField = new JTextField(table.getValueAt(selectedRow, 2).toString());
                JComboBox<String> genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
                genderCombo.setSelectedItem(table.getValueAt(selectedRow, 3));
                JTextField contactField = new JTextField(table.getValueAt(selectedRow, 4).toString());
                JTextField roomField = new JTextField(
                        table.getValueAt(selectedRow, 5) != null ? table.getValueAt(selectedRow, 5).toString() : "");

                // Add fields to dialog
                editDialog.add(new JLabel("Name:"));
                editDialog.add(nameField);
                editDialog.add(new JLabel("Age:"));
                editDialog.add(ageField);
                editDialog.add(new JLabel("Gender:"));
                editDialog.add(genderCombo);
                editDialog.add(new JLabel("Contact:"));
                editDialog.add(contactField);
                editDialog.add(new JLabel("Assigned Room:"));
                editDialog.add(roomField);

                JButton saveBtn = new JButton("Save");
                saveBtn.addActionListener(ev -> {
                    try {
                        String sql = "UPDATE staff SET name = ?, age = ?, gender = ?, " +
                                "contactNum = ?, room = ? WHERE id = ?";

                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setString(1, nameField.getText());
                        pstmt.setInt(2, Integer.parseInt(ageField.getText()));
                        pstmt.setString(3, (String) genderCombo.getSelectedItem());
                        pstmt.setString(4, contactField.getText());
                        pstmt.setString(5, roomField.getText().isEmpty() ? null : roomField.getText());
                        pstmt.setInt(6, staffId);

                        pstmt.executeUpdate();

                        // Update table row
                        table.setValueAt(nameField.getText(), selectedRow, 1);
                        table.setValueAt(ageField.getText(), selectedRow, 2);
                        table.setValueAt(genderCombo.getSelectedItem(), selectedRow, 3);
                        table.setValueAt(contactField.getText(), selectedRow, 4);
                        table.setValueAt(roomField.getText().isEmpty() ? null : roomField.getText(), selectedRow, 5);

                        JOptionPane.showMessageDialog(editDialog, "Staff member updated successfully!");
                        editDialog.dispose();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(editDialog, "Error updating staff: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(editDialog, "Please enter a valid number for age",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });

                editDialog.add(saveBtn);
                editDialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(staffFrame, "Please select a staff member first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(editBtn);

        // Delete button
        JButton deleteBtn = new JButton("Delete Staff");
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int staffId = (int) table.getValueAt(selectedRow, 0);

                int confirm = JOptionPane.showConfirmDialog(staffFrame,
                        "Are you sure you want to delete staff member with ID " + staffId + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        String sql = "DELETE FROM staff WHERE id = ?";
                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setInt(1, staffId);

                        int rowsAffected = pstmt.executeUpdate();
                        if (rowsAffected > 0) {
                            model.removeRow(selectedRow);
                            JOptionPane.showMessageDialog(staffFrame, "Staff member deleted successfully");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(staffFrame, "Error deleting staff: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(staffFrame, "Please select a staff member first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(deleteBtn);

        // Refresh button
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshStaffTable(model));
        buttonPanel.add(refreshBtn);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        staffFrame.add(mainPanel);
        staffFrame.setVisible(true);
    }

    private void refreshStaffTable(DefaultTableModel model) {
        try {
            model.setRowCount(0); // Clear table

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM staff");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("age"),
                        rs.getString("gender"),
                        rs.getString("contactNum"),
                        rs.getString("room")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading staff: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showPharmacyManagement() {
        JFrame pharmacyFrame = new JFrame("Pharmacy Management");
        pharmacyFrame.setSize(800, 500);
        pharmacyFrame.setLocationRelativeTo(mainFrame);

        // Table setup
        String[] columns = {"ID", "Name", "Type", "Cost"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load initial data
        refreshPharmacyTable(model);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Add button
        JButton addBtn = new JButton("Add Medicine");
        addBtn.addActionListener(e -> {
            JDialog addDialog = new JDialog(pharmacyFrame, "Add New Medicine", true);
            addDialog.setLayout(new GridLayout(0, 2, 10, 10));
            addDialog.setSize(400, 250);

            // Form fields
            JTextField nameField = new JTextField();
            JComboBox<String> typeCombo = new JComboBox<>(
                    new String[]{"Fever", "Gastric", "Cough", "Pain Relief", "Skin Care", "Antibiotics"});
            JTextField costField = new JTextField();

            // Add fields to dialog
            addDialog.add(new JLabel("Name:"));
            addDialog.add(nameField);
            addDialog.add(new JLabel("Type:"));
            addDialog.add(typeCombo);
            addDialog.add(new JLabel("Cost:"));
            addDialog.add(costField);

            JButton saveBtn = new JButton("Save");
            saveBtn.addActionListener(ev -> {
                try {
                    String sql = "INSERT INTO medicine (name, type, cost) VALUES (?, ?, ?)";

                    PreparedStatement pstmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                    pstmt.setString(1, nameField.getText());
                    pstmt.setString(2, (String) typeCombo.getSelectedItem());
                    pstmt.setDouble(3, Double.parseDouble(costField.getText()));

                    pstmt.executeUpdate();

                    // Get generated ID
                    ResultSet rs = pstmt.getGeneratedKeys();
                    if (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt(1),
                                nameField.getText(),
                                typeCombo.getSelectedItem(),
                                costField.getText()
                        });
                    }

                    JOptionPane.showMessageDialog(addDialog, "Medicine added successfully!");
                    addDialog.dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(addDialog, "Error adding medicine: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(addDialog, "Please enter a valid number for cost",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            addDialog.add(saveBtn);
            addDialog.setVisible(true);
        });
        buttonPanel.add(addBtn);

        // Edit button
        JButton editBtn = new JButton("Edit Medicine");
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int medicineId = (int) table.getValueAt(selectedRow, 0);

                JDialog editDialog = new JDialog(pharmacyFrame, "Edit Medicine", true);
                editDialog.setLayout(new GridLayout(0, 2, 10, 10));
                editDialog.setSize(400, 250);

                // Form fields with current values
                JTextField nameField = new JTextField(table.getValueAt(selectedRow, 1).toString());
                JComboBox<String> typeCombo = new JComboBox<>(
                        new String[]{"Fever", "Gastric", "Cough", "Pain Relief", "Skin Care", "Antibiotics"});
                typeCombo.setSelectedItem(table.getValueAt(selectedRow, 2));
                JTextField costField = new JTextField(table.getValueAt(selectedRow, 3).toString());

                // Add fields to dialog
                editDialog.add(new JLabel("Name:"));
                editDialog.add(nameField);
                editDialog.add(new JLabel("Type:"));
                editDialog.add(typeCombo);
                editDialog.add(new JLabel("Cost:"));
                editDialog.add(costField);

                JButton saveBtn = new JButton("Save");
                saveBtn.addActionListener(ev -> {
                    try {
                        String sql = "UPDATE medicine SET name = ?, type = ?, cost = ? WHERE id = ?";

                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setString(1, nameField.getText());
                        pstmt.setString(2, (String) typeCombo.getSelectedItem());
                        pstmt.setDouble(3, Double.parseDouble(costField.getText()));
                        pstmt.setInt(4, medicineId);

                        pstmt.executeUpdate();

                        // Update table row
                        table.setValueAt(nameField.getText(), selectedRow, 1);
                        table.setValueAt(typeCombo.getSelectedItem(), selectedRow, 2);
                        table.setValueAt(costField.getText(), selectedRow, 3);

                        JOptionPane.showMessageDialog(editDialog, "Medicine updated successfully!");
                        editDialog.dispose();
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(editDialog, "Error updating medicine: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(editDialog, "Please enter a valid number for cost",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                });

                editDialog.add(saveBtn);
                editDialog.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(pharmacyFrame, "Please select a medicine first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(editBtn);

        // Delete button
        JButton deleteBtn = new JButton("Delete Medicine");
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int medicineId = (int) table.getValueAt(selectedRow, 0);

                int confirm = JOptionPane.showConfirmDialog(pharmacyFrame,
                        "Are you sure you want to delete medicine with ID " + medicineId + "?",
                        "Confirm Delete", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    try {
                        String sql = "DELETE FROM medicine WHERE id = ?";
                        PreparedStatement pstmt = connection.prepareStatement(sql);
                        pstmt.setInt(1, medicineId);

                        int rowsAffected = pstmt.executeUpdate();
                        if (rowsAffected > 0) {
                            model.removeRow(selectedRow);
                            JOptionPane.showMessageDialog(pharmacyFrame, "Medicine deleted successfully");
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(pharmacyFrame, "Error deleting medicine: " + ex.getMessage(),
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(pharmacyFrame, "Please select a medicine first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(deleteBtn);

        // Refresh button
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshPharmacyTable(model));
        buttonPanel.add(refreshBtn);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        pharmacyFrame.add(mainPanel);
        pharmacyFrame.setVisible(true);
    }

    private void refreshPharmacyTable(DefaultTableModel model) {
        try {
            model.setRowCount(0); // Clear table

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM medicine");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getDouble("cost")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading medicines: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void showOrderHistory() {
        JFrame orderFrame = new JFrame("Order History");
        orderFrame.setSize(900, 600);
        orderFrame.setLocationRelativeTo(mainFrame);

        // Table setup
        String[] columns = {"Order ID", "Item ID", "Quantity", "Item Cost", "Order Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Load initial data
        refreshOrderTable(model);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Refresh button
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refreshOrderTable(model));
        buttonPanel.add(refreshBtn);

        // Search panel - updated to only search by order_id
        JPanel searchPanel = new JPanel(new FlowLayout());
        JTextField searchField = new JTextField(20);
        JButton searchBtn = new JButton("Search");
        searchBtn.addActionListener(e -> {
            String searchTerm = searchField.getText().trim();
            if (!searchTerm.isEmpty()) {
                try {
                    String sql = "SELECT o.order_id, oi.item_id, oi.quantity, oi.cost, o.order_date " +
                            "FROM orders o JOIN ordered_item oi ON o.order_id = oi.order_id " +
                            "WHERE o.order_id = ?";  // Changed to exact match for order_id

                    PreparedStatement pstmt = connection.prepareStatement(sql);
                    try {
                        pstmt.setInt(1, Integer.parseInt(searchTerm));  // Parse as integer for order_id
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(orderFrame, "Please enter a valid Order ID (number)",
                                "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    ResultSet rs = pstmt.executeQuery();
                    model.setRowCount(0); // Clear table

                    while (rs.next()) {
                        model.addRow(new Object[]{
                                rs.getInt("order_id"),
                                rs.getInt("item_id"),
                                rs.getInt("quantity"),
                                rs.getDouble("cost"),
                                rs.getDate("order_date")
                        });
                    }

                    if (model.getRowCount() == 0) {
                        JOptionPane.showMessageDialog(orderFrame, "No orders found with ID: " + searchTerm,
                                "No Results", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(orderFrame, "Error searching orders: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                refreshOrderTable(model);
            }
        });
        searchPanel.add(new JLabel("Search by Order ID:"));
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);

        // Main layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        orderFrame.add(mainPanel);
        orderFrame.setVisible(true);
    }

    private void refreshOrderTable(DefaultTableModel model) {
        try {
            String sql = "SELECT o.order_id, oi.item_id, oi.quantity, oi.cost, o.order_date " +
                    "FROM orders o JOIN ordered_item oi ON o.order_id = oi.order_id " +
                    "ORDER BY o.order_date DESC, o.order_id";

            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            model.setRowCount(0); // Clear table

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("order_id"),
                        rs.getInt("item_id"),
                        rs.getInt("quantity"),
                        rs.getDouble("cost"),
                        rs.getDate("order_date")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error loading order history: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> new HospitalManagementGUI());
    }
}