package GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class AdminManagementGUI extends JFrame {
    private JTabbedPane tabbedPane;
    private Connection connection;

    public AdminManagementGUI() {
        setTitle("Admin Management");
        setSize(1000, 700);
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

        tabbedPane = new JTabbedPane();

        // Add all management tabs
        tabbedPane.addTab("Patients", createManagementPanel("patient",
                new String[]{"id", "name", "age", "gender", "medicalissue", "doctor_id", "room_id"}));
        tabbedPane.addTab("Doctors", createManagementPanel("doctor",
                new String[]{"id", "name", "specialist", "age", "gender", "contactNum"}));
        tabbedPane.addTab("Staff", createManagementPanel("staff",
                new String[]{"id", "name", "age", "gender", "contactNum", "room"}));
        tabbedPane.addTab("Pharmacy", createManagementPanel("medicine",
                new String[]{"id", "name", "type", "cost"}));

        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createManagementPanel(String tableName, String[] columns) {
        JPanel panel = new JPanel(new BorderLayout());

        // Table model
        DefaultTableModel model = new DefaultTableModel();
        for (String column : columns) {
            model.addColumn(column);
        }

        // Load data
        loadTableData(tableName, columns, model);

        JTable table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> showAddDialog(tableName, columns, model));
        buttonPanel.add(addBtn);

        JButton editBtn = new JButton("Edit");
        editBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                showEditDialog(tableName, columns, model, selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a record first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(editBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                deleteRecord(tableName, model, selectedRow);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a record first",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        buttonPanel.add(deleteBtn);

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadTableData(tableName, columns, model));
        buttonPanel.add(refreshBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void loadTableData(String tableName, String[] columns, DefaultTableModel model) {
        model.setRowCount(0); // Clear existing data

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName);

            while (rs.next()) {
                Object[] row = new Object[columns.length];
                for (int i = 0; i < columns.length; i++) {
                    row[i] = rs.getObject(columns[i]);
                }
                model.addRow(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddDialog(String tableName, String[] columns, DefaultTableModel model) {
        JDialog dialog = new JDialog(this, "Add New " + capitalize(tableName), true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(500, 400);

        // Create fields for each column (skip ID as it's auto-generated)
        JTextField[] fields = new JTextField[columns.length - 1];
        for (int i = 1; i < columns.length; i++) {
            dialog.add(new JLabel(capitalize(columns[i]) + ":"));
            fields[i-1] = new JTextField();
            dialog.add(fields[i-1]);
        }

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                // Build SQL query
                StringBuilder sql = new StringBuilder("INSERT INTO " + tableName + " (");
                StringBuilder values = new StringBuilder("VALUES (");

                for (int i = 1; i < columns.length; i++) {
                    if (i > 1) {
                        sql.append(", ");
                        values.append(", ");
                    }
                    sql.append(columns[i]);
                    values.append("?");
                }

                sql.append(") ").append(values).append(")");

                // Prepare statement
                PreparedStatement pstmt = connection.prepareStatement(sql.toString());
                for (int i = 0; i < fields.length; i++) {
                    if (fields[i].getText().isEmpty()) {
                        pstmt.setNull(i+1, Types.NULL);
                    } else {
                        // Handle different data types
                        String columnName = columns[i+1];
                        if (columnName.equals("age") || columnName.equals("doctor_id") ||
                                columnName.equals("staff_id") || columnName.equals("id")) {
                            pstmt.setInt(i+1, Integer.parseInt(fields[i].getText()));
                        } else if (columnName.equals("cost")) {
                            pstmt.setDouble(i+1, Double.parseDouble(fields[i].getText()));
                        } else {
                            pstmt.setString(i+1, fields[i].getText());
                        }
                    }
                }

                pstmt.executeUpdate();

                // Refresh table
                loadTableData(tableName, columns, model);
                JOptionPane.showMessageDialog(dialog, "Record added successfully!");
                dialog.dispose();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(dialog, "Error adding record: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for numeric fields",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(saveBtn);
        dialog.setVisible(true);
    }

    private void showEditDialog(String tableName, String[] columns, DefaultTableModel model, int selectedRow) {
        JDialog dialog = new JDialog(this, "Edit " + capitalize(tableName), true);
        dialog.setLayout(new GridLayout(0, 2, 10, 10));
        dialog.setSize(500, 400);

        // Create fields for each column
        JTextField[] fields = new JTextField[columns.length];
        Object idValue = model.getValueAt(selectedRow, 0);

        for (int i = 0; i < columns.length; i++) {
            dialog.add(new JLabel(capitalize(columns[i]) + ":"));
            fields[i] = new JTextField(model.getValueAt(selectedRow, i).toString());
            fields[i].setEditable(i != 0); // Don't allow editing ID
            dialog.add(fields[i]);
        }

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> {
            try {
                // Build SQL query
                StringBuilder sql = new StringBuilder("UPDATE " + tableName + " SET ");
                for (int i = 1; i < columns.length; i++) {
                    if (i > 1) sql.append(", ");
                    sql.append(columns[i]).append(" = ?");
                }
                sql.append(" WHERE ").append(columns[0]).append(" = ?");

                // Prepare statement
                PreparedStatement pstmt = connection.prepareStatement(sql.toString());
                for (int i = 1; i < columns.length; i++) {
                    if (fields[i].getText().isEmpty()) {
                        pstmt.setNull(i, Types.NULL);
                    } else {
                        // Handle different data types
                        String columnName = columns[i];
                        if (columnName.equals("age") || columnName.equals("doctor_id") ||
                                columnName.equals("staff_id") || columnName.equals("id")) {
                            pstmt.setInt(i, Integer.parseInt(fields[i].getText()));
                        } else if (columnName.equals("cost")) {
                            pstmt.setDouble(i, Double.parseDouble(fields[i].getText()));
                        } else {
                            pstmt.setString(i, fields[i].getText());
                        }
                    }
                }
                // Set ID for WHERE clause
                if (idValue instanceof Integer) {
                    pstmt.setInt(columns.length, (Integer) idValue);
                } else {
                    pstmt.setString(columns.length, idValue.toString());
                }

                pstmt.executeUpdate();

                // Update table model
                for (int i = 0; i < columns.length; i++) {
                    Object value;
                    if (fields[i].getText().isEmpty()) {
                        value = null;
                    } else if (columns[i].equals("age") || columns[i].equals("doctor_id") ||
                            columns[i].equals("staff_id") || columns[i].equals("id")) {
                        value = Integer.parseInt(fields[i].getText());
                    } else if (columns[i].equals("cost")) {
                        value = Double.parseDouble(fields[i].getText());
                    } else {
                        value = fields[i].getText();
                    }
                    model.setValueAt(value, selectedRow, i);
                }

                JOptionPane.showMessageDialog(dialog, "Record updated successfully!");
                dialog.dispose();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(dialog, "Error updating record: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Please enter valid numbers for numeric fields",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.add(saveBtn);
        dialog.setVisible(true);
    }

    private void deleteRecord(String tableName, DefaultTableModel model, int selectedRow) {
        Object idValue = model.getValueAt(selectedRow, 0);
        String idColumn = model.getColumnName(0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this record?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                String sql = "DELETE FROM " + tableName + " WHERE " + idColumn + " = ?";
                PreparedStatement pstmt = connection.prepareStatement(sql);

                if (idValue instanceof Integer) {
                    pstmt.setInt(1, (Integer) idValue);
                } else {
                    pstmt.setString(1, idValue.toString());
                }

                int rowsAffected = pstmt.executeUpdate();

                if (rowsAffected > 0) {
                    model.removeRow(selectedRow);
                    JOptionPane.showMessageDialog(this, "Record deleted successfully");
                } else {
                    JOptionPane.showMessageDialog(this, "Record not found",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error deleting record: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).replace("_", " ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminManagementGUI());
    }
}