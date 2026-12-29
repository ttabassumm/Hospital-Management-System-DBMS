package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PharmacyGUI extends JFrame {
    private JComboBox<String> medicineTypeCombo;
    private JComboBox<String> medicineCombo;
    private JSpinner quantitySpinner;
    private JTextArea cartArea;
    private Map<Integer, MedicineItem> medicineMap;
    private List<CartItem> cartItems;
    private Connection connection;
    private int orderId;

    public PharmacyGUI() {
        setTitle("Pharmacy - Buy Medicines");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Get next order ID
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(order_id) FROM orders");
            if (rs.next() && rs.getObject(1) != null) {
                orderId = rs.getInt(1) + 1;
            } else {
                orderId = 1;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database connection failed: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            dispose();
            return;
        }

        medicineMap = new HashMap<>();
        cartItems = new ArrayList<>();

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Medicine selection panel
        JPanel selectionPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        JLabel titleLabel = new JLabel("Buy Medicines");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        selectionPanel.add(titleLabel, gbc);

        selectionPanel.add(new JLabel("Medicine Type:"), gbc);
        medicineTypeCombo = new JComboBox<>(new String[]{
                "Fever Medicines", "Gastric Medicines", "Cough Syrups",
                "Pain Relief", "Skin Care", "Antibiotics"
        });
        medicineTypeCombo.addActionListener(e -> loadMedicines());
        selectionPanel.add(medicineTypeCombo, gbc);

        selectionPanel.add(new JLabel("Select Medicine:"), gbc);
        medicineCombo = new JComboBox<>();
        selectionPanel.add(medicineCombo, gbc);

        selectionPanel.add(new JLabel("Quantity:"), gbc);
        quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        selectionPanel.add(quantitySpinner, gbc);

        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.addActionListener(e -> addToCart());
        selectionPanel.add(addToCartBtn, gbc);

        // Cart panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Your Cart"));
        cartArea = new JTextArea(10, 30);
        cartArea.setEditable(false);
        cartPanel.add(new JScrollPane(cartArea), BorderLayout.CENTER);

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.addActionListener(e -> checkout());
        cartPanel.add(checkoutBtn, BorderLayout.SOUTH);

        panel.add(selectionPanel, BorderLayout.NORTH);
        panel.add(cartPanel, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }

    private void loadMedicines() {
        String selectedType = (String) medicineTypeCombo.getSelectedItem();
        String type = "";

        switch (selectedType) {
            case "Fever Medicines": type = "Fever"; break;
            case "Gastric Medicines": type = "Gastric"; break;
            case "Cough Syrups": type = "Cough"; break;
            case "Pain Relief": type = "Pain Relief"; break;
            case "Skin Care": type = "Skin Care"; break;
            case "Antibiotics": type = "Antibiotics"; break;
        }

        medicineCombo.removeAllItems();
        medicineMap.clear();

        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(
                    "SELECT id, name, cost FROM medicine WHERE type = '" + type + "'");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double cost = rs.getDouble("cost");

                medicineCombo.addItem(id + ": " + name + " - " + cost + " Taka");
                medicineMap.put(id, new MedicineItem(id, name, cost));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void addToCart() {
        if (medicineCombo.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a medicine first",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String selectedMedicine = (String) medicineCombo.getSelectedItem();
        int medicineId = Integer.parseInt(selectedMedicine.split(":")[0].trim());
        int quantity = (int) quantitySpinner.getValue();

        MedicineItem medicine = medicineMap.get(medicineId);
        double totalCost = medicine.getCost() * quantity;

        cartItems.add(new CartItem(medicineId, medicine.getName(), quantity, totalCost));
        updateCartDisplay();
    }

    private void updateCartDisplay() {
        StringBuilder sb = new StringBuilder();
        double total = 0;

        for (CartItem item : cartItems) {
            sb.append(item.getName())
                    .append(" - ")
                    .append(item.getQuantity())
                    .append(" pcs - ")
                    .append(String.format("%.2f", item.getTotalCost()))
                    .append(" Taka\n");
            total += item.getTotalCost();
        }

        sb.append("\nTotal: ").append(String.format("%.2f", total)).append(" Taka");
        cartArea.setText(sb.toString());
    }

    private void checkout() {
        if (cartItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Save order items
            for (CartItem item : cartItems) {
                String sql = "INSERT INTO ordered_item (order_id, item_id, quantity, cost) " +
                        "VALUES (?, ?, ?, ?)";

                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setInt(1, orderId);
                pstmt.setInt(2, item.getMedicineId());
                pstmt.setInt(3, item.getQuantity());
                pstmt.setDouble(4, item.getTotalCost());
                pstmt.executeUpdate();
            }

            // Calculate total
            double total = cartItems.stream().mapToDouble(CartItem::getTotalCost).sum();

            // Save order
            String sql = "INSERT INTO orders (order_id, totalCost, order_date) " +
                    "VALUES (?, ?, CURRENT_DATE)";

            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, orderId);
            pstmt.setDouble(2, total);
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Order completed successfully!\nYour Order ID is: " + orderId +
                            "\nTotal: " + String.format("%.2f", total) + " Taka",
                    "Order Complete", JOptionPane.INFORMATION_MESSAGE);

            dispose();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error processing order: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper classes
    private static class MedicineItem {
        private int id;
        private String name;
        private double cost;

        public MedicineItem(int id, String name, double cost) {
            this.id = id;
            this.name = name;
            this.cost = cost;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public double getCost() { return cost; }
    }

    private static class CartItem {
        private int medicineId;
        private String name;
        private int quantity;
        private double totalCost;

        public CartItem(int medicineId, String name, int quantity, double totalCost) {
            this.medicineId = medicineId;
            this.name = name;
            this.quantity = quantity;
            this.totalCost = totalCost;
        }

        public int getMedicineId() { return medicineId; }
        public String getName() { return name; }
        public int getQuantity() { return quantity; }
        public double getTotalCost() { return totalCost; }
    }
}