package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class PatientAppointmentGUI extends JFrame {
    private JTextField nameField, ageField, genderField, contactField, addressField, problemField;
    private JComboBox<String> doctorComboBox;
    private Connection connection;

    public PatientAppointmentGUI() {
        setTitle("Patient Appointment");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database connection failed: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Patient Appointment Form");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(titleLabel, gbc);

        // Personal Information
        panel.add(new JLabel("Personal Information:"), gbc);

        nameField = new JTextField(20);
        addLabelAndField(panel, "Full Name:", nameField, gbc);

        ageField = new JTextField(20);
        addLabelAndField(panel, "Age:", ageField, gbc);

        genderField = new JTextField(20);
        addLabelAndField(panel, "Gender (Male/Female):", genderField, gbc);

        contactField = new JTextField(20);
        addLabelAndField(panel, "Contact Number:", contactField, gbc);

        addressField = new JTextField(20);
        addLabelAndField(panel, "Address:", addressField, gbc);

        problemField = new JTextField(20);
        addLabelAndField(panel, "Medical Issue:", problemField, gbc);

        // Doctor Selection
        panel.add(new JLabel("Select Doctor:"), gbc);
        doctorComboBox = new JComboBox<>();
        loadDoctors();
        panel.add(doctorComboBox, gbc);

        // Submit Button
        JButton submitBtn = new JButton("Submit Appointment");
        submitBtn.addActionListener(e -> submitAppointment());
        panel.add(submitBtn, gbc);

        add(panel);
        setVisible(true);
    }

    private void addLabelAndField(JPanel panel, String labelText, JTextField field, GridBagConstraints gbc) {
        panel.add(new JLabel(labelText), gbc);
        panel.add(field, gbc);
    }

    private void loadDoctors() {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id, name, specialist FROM doctor");
            while (rs.next()) {
                doctorComboBox.addItem(rs.getInt("id") + ": " + rs.getString("name") +
                        " (" + rs.getString("specialist") + ")");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void submitAppointment() {
        // Validate inputs
        if (nameField.getText().isEmpty() || ageField.getText().isEmpty() ||
                genderField.getText().isEmpty() || contactField.getText().isEmpty() ||
                addressField.getText().isEmpty() || problemField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Get the selected doctor ID
            String selectedDoctor = (String) doctorComboBox.getSelectedItem();
            int doctorId = Integer.parseInt(selectedDoctor.split(":")[0]);

            // Generate patient ID
            int patientId = 1;
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(id) FROM patient");
            if (rs.next() && rs.getObject(1) != null) {
                patientId = rs.getInt(1) + 1;
            }

            // Insert patient into database
            String sql = "INSERT INTO patient (id, name, age, gender, contactNum, address, " +
                    "medicalissue, doctor_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, patientId);
            pstmt.setString(2, nameField.getText());
            pstmt.setString(3, ageField.getText());
            pstmt.setString(4, genderField.getText());
            pstmt.setString(5, contactField.getText());
            pstmt.setString(6, addressField.getText());
            pstmt.setString(7, problemField.getText());
            pstmt.setInt(8, doctorId);

            pstmt.executeUpdate();

            // Build success message
            StringBuilder message = new StringBuilder();
            message.append("Appointment successfully created!\n")
                    .append("Patient ID: ").append(patientId).append("\n")
                    .append("Doctor: ").append(selectedDoctor.split(":")[1].trim());

            JOptionPane.showMessageDialog(this, message.toString(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            dispose();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error creating appointment: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid doctor selection",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}