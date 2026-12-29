package Services;

import java.sql.*;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Scanner;

public class Pharmacy {
    Connection connection = null;

    public void buyMedicines() {
        Scanner scanner = new Scanner(System.in);

        String boldWhite = "\033[1;37m";  
        String reset = "\033[0m";

        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }
        int orderID = 1;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT MAX(order_id) FROM orders");
            if(resultSet.next()){
                if(resultSet.getObject("MAX(order_id)") != null){
                    orderID = resultSet.getInt("MAX(order_id)") + 1;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    

        System.out.println(boldWhite + "What kind of medicines do you need?" + reset);
        System.out.println(boldWhite + "1. Fever Medicines" + reset);
        System.out.println(boldWhite + "2. Gastric Medicines" + reset);
        System.out.println(boldWhite + "3. Cough Syrups" + reset);
        System.out.println(boldWhite + "4. Pain Relief" + reset);
        System.out.println(boldWhite + "5. Skin Care" + reset);
        System.out.println(boldWhite + "6. Antibiotics" + reset);
        System.out.print(boldWhite + "Enter the type of medicine (1-6): " + reset);
        int medicineTypeChoice = scanner.nextInt();

        String selectedType;

        switch (medicineTypeChoice) {
            case 1:
                selectedType = "Fever";
                break;
            case 2:
                selectedType = "Gastric";
                break;
            case 3:
                selectedType = "Cough";
                break;
            case 4:
                selectedType = "Pain Relief";
                break;
            case 5:
                selectedType = "Skin Care";
                break;
            case 6:
                selectedType = "Antibiotics";
                break;
            default:
                System.out.println(boldWhite + "Invalid choice. Please try again." + reset);
                return;
        }


        System.out.println(boldWhite + "\nSelect the medicine you want to buy:" + reset);

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM medicine WHERE type = '" + selectedType + "'");

            while (resultSet.next()) {
                System.out.println(boldWhite + resultSet.getInt("id") + ". " + resultSet.getString("name") + " - " + resultSet.getString("cost") + " Taka"  + reset);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        System.out.print(boldWhite + "\nEnter the number of the medicine you want to buy: " + reset);
        int selectedMedicine = scanner.nextInt();
        System.out.print(boldWhite + "\nHow many you want to buy this medicine: " + reset);
        int quantity = scanner.nextInt();

        Double selectedMedicinePrice = 0.0;

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM medicine WHERE id = " + selectedMedicine);

            while (resultSet.next()) {
               selectedMedicinePrice = resultSet.getDouble("cost") ;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        selectedMedicinePrice = selectedMedicinePrice * quantity;

        LocalDate today = LocalDate.now();
        String todayDate = today.toString();

        try{
            Statement statement = connection.createStatement();
            String sql = "INSERT INTO ordered_item (order_id, item_id, quantity, cost) VALUES (" + orderID + ", " + selectedMedicine + ", " + quantity + ", " + selectedMedicinePrice + ")";
            statement.executeUpdate(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.print(boldWhite + "\nDo you want to buy more medicines? (yes/no): " + reset);
        scanner.nextLine();
        String continueBuying = scanner.nextLine();

        if (continueBuying.equalsIgnoreCase("yes")) {
            buyMedicines();
        } else {
            Double total = 0.0;
            try{
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT SUM(cost) FROM ordered_item WHERE order_id = " + orderID);
                while (resultSet.next()) {
                    total = resultSet.getDouble("SUM(cost)") ;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            try{
                Statement statement = connection.createStatement();
                String sql = "INSERT INTO orders (order_id, totalCost, order_date)  VALUES (" + orderID + ", " + total + ", '" + todayDate + "')";
                statement.executeUpdate(sql);
            } catch (SQLException e) {
                e.printStackTrace();
            }


            System.out.println("\033[1;32m\n\nYour Order ID [" + orderID + "] for future reference.\033[0m");
            System.out.println(boldWhite + "=== Your Cart ===" + reset);


            try{
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT medicine.name, ordered_item.quantity, ordered_item.cost FROM medicine INNER JOIN ordered_item ON id = item_id WHERE order_id = " + orderID);
                while (resultSet.next()) {
                    System.out.println(boldWhite + resultSet.getString("name") + " - " + resultSet.getDouble("quantity") + " Pis" + " - " + resultSet.getDouble("cost") + " Taka" + reset);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            System.out.println(boldWhite + "\nTotal Price: " + total + " Taka" + reset);
            System.out.println("");
        }
    }

}