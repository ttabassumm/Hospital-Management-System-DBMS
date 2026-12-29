package Services;
import java.sql.*;
import java.util.Scanner;

public class Admin {
    Connection connection = null;
    Scanner sc = new Scanner(System.in);


    public void editDoctor() {
        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }

        try {
            // Step 1: Show all doctors and select ID
            System.out.println("\nCurrent Doctors:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, specialist FROM doctor");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ": " + rs.getString("name") +
                        " (" + rs.getString("specialist") + ")");
            }

            // Step 2: Choose doctor to edit
            System.out.print("\nEnter Doctor ID to edit: ");
            int doctorId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Step 3: Fetch current data
            Statement fetchStmt = connection.createStatement();
            ResultSet doctorData = fetchStmt.executeQuery("SELECT * FROM doctor WHERE id = " + doctorId);

            if (!doctorData.next()) {
                System.out.println("Doctor not found!");
                return;
            }

            // Step 4: Choose field to edit
            System.out.println("\nWhich field to update?");
            System.out.println("1. Name");
            System.out.println("2. Specialty");
            System.out.println("3. Contact Number");
            System.out.println("4. Age");
            System.out.print("Your choice: ");
            int fieldChoice = sc.nextInt();
            sc.nextLine();

            // Step 5: Enter new value
            String columnName = "";
            String currentValue = "";
            switch (fieldChoice) {
                case 1 -> {
                    columnName = "name";
                    currentValue = doctorData.getString("name");
                }
                case 2 -> {
                    columnName = "specialist";
                    currentValue = doctorData.getString("specialist");
                }
                case 3 -> {
                    columnName = "contactNum";
                    currentValue = doctorData.getString("contactNum");
                }
                case 4 -> {
                    columnName = "age";
                    currentValue = doctorData.getString("age");
                }
                default -> {
                    System.out.println("Invalid choice!");
                    return;
                }
            }

            System.out.printf("Current %s: %s\n", columnName, currentValue);
            System.out.print("Enter new value: ");
            String newValue = sc.nextLine();


            System.out.printf("\nChange %s from '%s' to '%s'? (y/n): ",columnName, currentValue, newValue);
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement updateStmt = connection.createStatement();
                String sql = String.format(
                        "UPDATE doctor SET %s = '%s' WHERE id = %d", columnName, newValue, doctorId);
                updateStmt.executeUpdate(sql);
                System.out.println("Update successful!");
            } else {
                System.out.println("Update cancelled.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void editStaff() {
        try {
            // Establish connection (same as your editDoctor method)
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );


            System.out.println("\nCurrent Staff Members:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, age, contactNum, room FROM staff");
            while (rs.next()) {
                System.out.printf("%d: %s (Age: %s, Contact: %s, Room: %s)\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("age"),
                        rs.getString("contactNum"),
                        rs.getString("room"));
            }


            System.out.print("\nEnter Staff ID to edit: ");
            int staffId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Step 3: Fetch current data
            Statement fetchStmt = connection.createStatement();
            ResultSet staffData = fetchStmt.executeQuery("SELECT * FROM staff WHERE id = " + staffId);

            if (!staffData.next()) {
                System.out.println("Staff member not found!");
                return;
            }

            // Step 4: Choose field to edit
            System.out.println("\nWhich field to update?");
            System.out.println("1. Name");
            System.out.println("2. Age");
            System.out.println("3. Contact Number");
            System.out.println("4. Assigned Room");
            System.out.print("Your choice: ");
            int fieldChoice = sc.nextInt();
            sc.nextLine();

            // Step 5: Enter new value
            String columnName = "";
            String currentValue = "";
            switch (fieldChoice) {
                case 1 -> {
                    columnName = "name";
                    currentValue = staffData.getString("name");
                }
                case 2 -> {
                    columnName = "age";
                    currentValue = staffData.getString("age");
                }
                case 3 -> {
                    columnName = "contactNum";
                    currentValue = staffData.getString("contactNum");
                }
                case 4 -> {
                    columnName = "room";
                    currentValue = staffData.getString("room");
                }
                default -> {
                    System.out.println("Invalid choice!");
                    return;
                }
            }

            System.out.printf("Current %s: %s\n", columnName, currentValue);
            System.out.print("Enter new value: ");
            String newValue = sc.nextLine();


            System.out.printf("\nChange %s from '%s' to '%s'? (y/n): ",
                    columnName, currentValue, newValue);
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement updateStmt = connection.createStatement();
                String sql = String.format(
                        "UPDATE staff SET %s = '%s' WHERE id = %d",
                        columnName, newValue, staffId);
                updateStmt.executeUpdate(sql);
                System.out.println("Update successful!");
            } else {
                System.out.println("Update cancelled.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void editPatient() {
        try {
            // Establish connection
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Step 1: Show all patients
            System.out.println("\nCurrent Patients:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, age, medicalissue FROM patient");
            while (rs.next()) {
                System.out.printf("%d: %s (Age: %s, Issue: %s)\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("age"),
                        rs.getString("medicalissue"));
            }

            // Step 2: Choose patient to edit
            System.out.print("\nEnter Patient ID to edit: ");
            int patientId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Step 3: Fetch current data
            Statement fetchStmt = connection.createStatement();
            ResultSet patientData = fetchStmt.executeQuery("SELECT * FROM patient WHERE id = " + patientId);

            if (!patientData.next()) {
                System.out.println("Patient not found!");
                return;
            }

            // Step 4: Choose field to edit
            System.out.println("\nWhich field to update?");
            System.out.println("1. Name");
            System.out.println("2. Age");
            System.out.println("3. Gender");
            System.out.println("4. Contact Number");
            System.out.println("5. Address");
            System.out.println("6. Medical Issue");
            System.out.println("7. Assigned Doctor");
            System.out.println("8. Assigned Staff");
            System.out.println("9. Assigned Room");
            System.out.print("Your choice: ");
            int fieldChoice = sc.nextInt();
            sc.nextLine();

            // Step 5: Enter new value
            String columnName = "";
            String currentValue = "";
            switch (fieldChoice) {
                case 1 -> {
                    columnName = "name";
                    currentValue = patientData.getString("name");
                }
                case 2 -> {
                    columnName = "age";
                    currentValue = patientData.getString("age");
                }
                case 3 -> {
                    columnName = "gender";
                    currentValue = patientData.getString("gender");
                }
                case 4 -> {
                    columnName = "contactNum";
                    currentValue = patientData.getString("contactNum");
                }
                case 5 -> {
                    columnName = "address";
                    currentValue = patientData.getString("address");
                }
                case 6 -> {
                    columnName = "medicalissue";
                    currentValue = patientData.getString("medicalissue");
                }
                case 7 -> {
                    columnName = "doctor_id";
                    currentValue = patientData.getString("doctor_id");
                }
                case 8 -> {
                    columnName = "staff_id";
                    currentValue = patientData.getString("staff_id");
                }
                case 9 -> {
                    columnName = "room_id";
                    currentValue = patientData.getString("room_id");
                }
                default -> {
                    System.out.println("Invalid choice!");
                    return;
                }
            }

            System.out.printf("Current %s: %s\n", columnName, currentValue);
            System.out.print("Enter new value: ");
            String newValue = sc.nextLine();

            // Step 6: Confirm and update
            System.out.printf("\nChange %s from '%s' to '%s'? (y/n): ",
                    columnName, currentValue, newValue);
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                // Additional validation for ID fields
                if (columnName.endsWith("_id") && !newValue.isEmpty()) {
                    try {
                        Integer.parseInt(newValue);
                    } catch (NumberFormatException e) {
                        System.out.println("ID must be a number!");
                        return;
                    }
                }

                Statement updateStmt = connection.createStatement();
                String sql = String.format(
                        "UPDATE patient SET %s = '%s' WHERE id = %d",
                        columnName, newValue, patientId);
                updateStmt.executeUpdate(sql);
                System.out.println("Update successful!");
            } else {
                System.out.println("Update cancelled.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void editMedicine() {
        try {
            // Establish connection
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Step 1: Show all medicines
            System.out.println("\nCurrent Medicines:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, type, cost FROM medicine");
            while (rs.next()) {
                System.out.printf("%d: %s (Type: %s, Cost: %.2f)\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getDouble("cost"));
            }

            // Step 2: Choose medicine to edit
            System.out.print("\nEnter Medicine ID to edit: ");
            int medicineId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Step 3: Fetch current data
            Statement fetchStmt = connection.createStatement();
            ResultSet medicineData = fetchStmt.executeQuery("SELECT * FROM medicine WHERE id = " + medicineId);

            if (!medicineData.next()) {
                System.out.println("Medicine not found!");
                return;
            }

            // Step 4: Choose field to edit
            System.out.println("\nWhich field to update?");
            System.out.println("1. Name");
            System.out.println("2. Type");
            System.out.println("3. Cost");
            System.out.print("Your choice: ");
            int fieldChoice = sc.nextInt();
            sc.nextLine();

            // Step 5: Enter new value
            String columnName = "";
            String currentValue = "";
            switch (fieldChoice) {
                case 1 -> {
                    columnName = "name";
                    currentValue = medicineData.getString("name");
                }
                case 2 -> {
                    columnName = "type";
                    currentValue = medicineData.getString("type");
                }
                case 3 -> {
                    columnName = "cost";
                    currentValue = String.valueOf(medicineData.getDouble("cost"));
                }
                default -> {
                    System.out.println("Invalid choice!");
                    return;
                }
            }

            System.out.printf("Current %s: %s\n", columnName, currentValue);
            System.out.print("Enter new value: ");
            String newValue = sc.nextLine();

            // Step 6: Confirm and update
            System.out.printf("\nChange %s from '%s' to '%s'? (y/n): ",
                    columnName, currentValue, newValue);
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                // Additional validation for cost field
                if (columnName.equals("cost")) {
                    try {
                        Double.parseDouble(newValue);
                    } catch (NumberFormatException e) {
                        System.out.println("Cost must be a number!");
                        return;
                    }
                }

                Statement updateStmt = connection.createStatement();
                String sql = String.format(
                        "UPDATE medicine SET %s = '%s' WHERE id = %d",
                        columnName, newValue, medicineId);
                updateStmt.executeUpdate(sql);
                System.out.println("Update successful!");
            } else {
                System.out.println("Update cancelled.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public void addPatient() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAdd New Patient");

            // Get patient details
            System.out.print("Enter patient name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            String age = sc.nextLine();

            System.out.print("Enter gender (M/F/O): ");
            String gender = sc.nextLine();

            System.out.print("Enter contact number: ");
            String contactNum = sc.nextLine();

            System.out.print("Enter address: ");
            String address = sc.nextLine();

            System.out.print("Enter medical issue: ");
            String medicalIssue = sc.nextLine();

            System.out.print("Enter assigned doctor ID: ");
            String doctorId = sc.nextLine();

            System.out.print("Enter assigned staff ID: ");
            String staffId = sc.nextLine();

            System.out.print("Enter assigned room ID: ");
            String roomId = sc.nextLine();


            try {
                Integer.parseInt(age);
                Integer.parseInt(doctorId);
                if (!staffId.isEmpty()) Integer.parseInt(staffId);
                if (!roomId.isEmpty()) Integer.parseInt(roomId);
            } catch (NumberFormatException e) {
                System.out.println("Age and ID fields must be numbers!");
                return;
            }

            System.out.println("\nAdd this patient?");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Contact: " + contactNum);
            System.out.println("Address: " + address);
            System.out.println("Medical Issue: " + medicalIssue);
            System.out.println("Doctor ID: " + doctorId);
            System.out.println("Staff ID: " + (staffId.isEmpty() ? "None" : staffId));
            System.out.println("Room ID: " + (roomId.isEmpty() ? "None" : roomId));
            System.out.print("Confirm (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                String sql = "INSERT INTO patient (name, age, gender, contactNum, address, medicalissue, doctor_id, staff_id, room_id) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, age);
                pstmt.setString(3, gender);
                pstmt.setString(4, contactNum);
                pstmt.setString(5, address);
                pstmt.setString(6, medicalIssue);
                pstmt.setString(7, doctorId);
                pstmt.setString(8, staffId.isEmpty() ? null : staffId);
                pstmt.setString(9, roomId.isEmpty() ? null : roomId);

                pstmt.executeUpdate();
                System.out.println("Patient added successfully!");
            } else {
                System.out.println("Patient addition cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addDoctor() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAdd New Doctor");


            System.out.print("Enter doctor name: ");
            String name = sc.nextLine();

            System.out.print("Enter specialist field: ");
            String specialist = sc.nextLine();

            System.out.print("Enter age: ");
            String age = sc.nextLine();

            System.out.print("Enter gender (M/F/O): ");
            String gender = sc.nextLine();

            System.out.print("Enter contact number: ");
            String contactNum = sc.nextLine();

            // Validate age
            try {
                Integer.parseInt(age);
            } catch (NumberFormatException e) {
                System.out.println("Age must be a number!");
                return;
            }


            System.out.println("\nAdd this doctor?");
            System.out.println("Name: " + name);
            System.out.println("Specialist: " + specialist);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Contact: " + contactNum);
            System.out.print("Confirm (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                String sql = "INSERT INTO doctor (name, specialist, age, gender, contactNum) " +
                        "VALUES (?, ?, ?, ?, ?)";

                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, specialist);
                pstmt.setString(3, age);
                pstmt.setString(4, gender);
                pstmt.setString(5, contactNum);

                pstmt.executeUpdate();
                System.out.println("Doctor added successfully!");
            } else {
                System.out.println("Doctor addition cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addStaff() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAdd New Staff Member");

            // Get staff details
            System.out.print("Enter staff name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            String age = sc.nextLine();

            System.out.print("Enter gender (M/F/O): ");
            String gender = sc.nextLine();

            System.out.print("Enter contact number: ");
            String contactNum = sc.nextLine();

            System.out.print("Enter assigned room ID (leave empty if none): ");
            String roomId = sc.nextLine();


            try {
                Integer.parseInt(age);
                if (!roomId.isEmpty()) Integer.parseInt(roomId);
            } catch (NumberFormatException e) {
                System.out.println("Age and Room ID must be numbers!");
                return;
            }


            System.out.println("\nAdd this staff member?");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Gender: " + gender);
            System.out.println("Contact: " + contactNum);
            System.out.println("Room ID: " + (roomId.isEmpty() ? "None" : roomId));
            System.out.print("Confirm (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                String sql = "INSERT INTO staff (name, age, gender, contactNum, room) " +
                        "VALUES (?, ?, ?, ?, ?)";

                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, age);
                pstmt.setString(3, gender);
                pstmt.setString(4, contactNum);
                pstmt.setString(5, roomId.isEmpty() ? null : roomId);

                pstmt.executeUpdate();
                System.out.println("Staff member added successfully!");
            } else {
                System.out.println("Staff addition cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addMedicine() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAdd New Medicine");


            System.out.print("Enter medicine name: ");
            String name = sc.nextLine();

            System.out.print("Enter medicine type: ");
            String type = sc.nextLine();

            System.out.print("Enter cost: ");
            String cost = sc.nextLine();

            // Validate cost
            try {
                Double.parseDouble(cost);
            } catch (NumberFormatException e) {
                System.out.println("Cost must be a number!");
                return;
            }


            System.out.println("\nAdd this medicine?");
            System.out.println("Name: " + name);
            System.out.println("Type: " + type);
            System.out.println("Cost: " + cost);
            System.out.print("Confirm (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                String sql = "INSERT INTO medicine (name, type, cost) VALUES (?, ?, ?)";

                PreparedStatement pstmt = connection.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, type);
                pstmt.setDouble(3, Double.parseDouble(cost));

                pstmt.executeUpdate();
                System.out.println("Medicine added successfully!");
            } else {
                System.out.println("Medicine addition cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deletePatient() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Show all patients first
            System.out.println("\nCurrent Patients:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name FROM patient");
            while (rs.next()) {
                System.out.printf("%d: %s\n", rs.getInt("id"), rs.getString("name"));
            }

            System.out.print("\nEnter Patient ID to delete: ");
            int patientId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Verify patient exists
            Statement checkStmt = connection.createStatement();
            ResultSet patientData = checkStmt.executeQuery("SELECT * FROM patient WHERE id = " + patientId);

            if (!patientData.next()) {
                System.out.println("Patient not found!");
                return;
            }

            // Show patient details
            System.out.println("\nPatient to be deleted:");
            System.out.println("ID: " + patientData.getInt("id"));
            System.out.println("Name: " + patientData.getString("name"));
            System.out.println("Age: " + patientData.getString("age"));
            System.out.println("Medical Issue: " + patientData.getString("medicalissue"));

            // Confirm deletion
            System.out.print("\nAre you sure you want to delete this patient? (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement deleteStmt = connection.createStatement();
                int rowsAffected = deleteStmt.executeUpdate("DELETE FROM patient WHERE id = " + patientId);

                if (rowsAffected > 0) {
                    System.out.println("Patient deleted successfully!");
                } else {
                    System.out.println("Failed to delete patient.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteDoctor() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Show all doctors first
            System.out.println("\nCurrent Doctors:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, specialist FROM doctor");
            while (rs.next()) {
                System.out.printf("%d: %s (%s)\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("specialist"));
            }

            System.out.print("\nEnter Doctor ID to delete: ");
            int doctorId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Verify doctor exists
            Statement checkStmt = connection.createStatement();
            ResultSet doctorData = checkStmt.executeQuery("SELECT * FROM doctor WHERE id = " + doctorId);

            if (!doctorData.next()) {
                System.out.println("Doctor not found!");
                return;
            }

            // Show doctor details
            System.out.println("\nDoctor to be deleted:");
            System.out.println("ID: " + doctorData.getInt("id"));
            System.out.println("Name: " + doctorData.getString("name"));
            System.out.println("Specialist: " + doctorData.getString("specialist"));
            System.out.println("Contact: " + doctorData.getString("contactNum"));

            // Confirm deletion
            System.out.print("\nAre you sure you want to delete this doctor? (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement deleteStmt = connection.createStatement();
                int rowsAffected = deleteStmt.executeUpdate("DELETE FROM doctor WHERE id = " + doctorId);

                if (rowsAffected > 0) {
                    System.out.println("Doctor deleted successfully!");
                } else {
                    System.out.println("Failed to delete doctor.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteStaff() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Show all staff first
            System.out.println("\nCurrent Staff Members:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name FROM staff");
            while (rs.next()) {
                System.out.printf("%d: %s\n", rs.getInt("id"), rs.getString("name"));
            }

            System.out.print("\nEnter Staff ID to delete: ");
            int staffId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Verify staff exists
            Statement checkStmt = connection.createStatement();
            ResultSet staffData = checkStmt.executeQuery("SELECT * FROM staff WHERE id = " + staffId);

            if (!staffData.next()) {
                System.out.println("Staff member not found!");
                return;
            }


            // Show staff details
            System.out.println("\nStaff member to be deleted:");
            System.out.println("ID: " + staffData.getInt("id"));
            System.out.println("Name: " + staffData.getString("name"));
            System.out.println("Contact: " + staffData.getString("contactNum"));
            System.out.println("Room ID: " + staffData.getString("room"));

            // Confirm deletion
            System.out.print("\nAre you sure you want to delete this staff member? (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement deleteStmt = connection.createStatement();
                int rowsAffected = deleteStmt.executeUpdate("DELETE FROM staff WHERE id = " + staffId);

                if (rowsAffected > 0) {
                    System.out.println("Staff member deleted successfully!");
                } else {
                    System.out.println("Failed to delete staff member.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void deleteMedicine() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            // Show all medicines first
            System.out.println("\nCurrent Medicines:");
            Statement viewStmt = connection.createStatement();
            ResultSet rs = viewStmt.executeQuery("SELECT id, name, type FROM medicine");
            while (rs.next()) {
                System.out.printf("%d: %s (%s)\n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("type"));
            }

            System.out.print("\nEnter Medicine ID to delete: ");
            int medicineId = sc.nextInt();
            sc.nextLine();  // Consume newline

            // Verify medicine exists
            Statement checkStmt = connection.createStatement();
            ResultSet medicineData = checkStmt.executeQuery("SELECT * FROM medicine WHERE id = " + medicineId);

            if (!medicineData.next()) {
                System.out.println("Medicine not found!");
                return;
            }

            // Show medicine details
            System.out.println("\nMedicine to be deleted:");
            System.out.println("ID: " + medicineData.getInt("id"));
            System.out.println("Name: " + medicineData.getString("name"));
            System.out.println("Type: " + medicineData.getString("type"));
            System.out.println("Cost: " + medicineData.getDouble("cost"));

            // Confirm deletion
            System.out.print("\nAre you sure you want to delete this medicine? (y/n): ");
            String confirm = sc.nextLine();

            if (confirm.equalsIgnoreCase("y")) {
                Statement deleteStmt = connection.createStatement();
                int rowsAffected = deleteStmt.executeUpdate("DELETE FROM medicine WHERE id = " + medicineId);

                if (rowsAffected > 0) {
                    System.out.println("Medicine deleted successfully!");
                } else {
                    System.out.println("Failed to delete medicine.");
                }
            } else {
                System.out.println("Deletion cancelled.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllPatients() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAll Patients:");
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM patient");

            while (rs.next()) {
                System.out.println("\033[1m" +
                        "ID: " + rs.getString("id") +
                        ", Name: " + rs.getString("name") +
                        ", Age: " + rs.getString("age") +
                        ", Gender: " + rs.getString("gender") +
                        ", Contact: " + rs.getString("contactNum") +
                        ", Address: " + rs.getString("address") +
                        ", Medical Issue: " + rs.getString("medicalissue") +
                        ", Doctor ID: " + (rs.getString("doctor_id") == null ? "None" : rs.getString("doctor_id")) +
                        ", Staff ID: " + (rs.getString("staff_id") == null ? "None" : rs.getString("staff_id")) +
                        ", Room ID: " + (rs.getString("room_id") == null ? "None" : rs.getString("room_id")) +
                        "\033[0m");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public void viewAllDoctors() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAll Doctors:");
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM doctor");

            while (rs.next()) {
                System.out.println("\033[1m" +
                        "ID: " + rs.getString("id") +
                        ", Name: " + rs.getString("name") +
                        ", Specialist: " + rs.getString("specialist") +
                        ", Age: " + rs.getString("age") +
                        ", Gender: " + rs.getString("gender") +
                        ", Contact: " + rs.getString("contactNum") +
                        "\033[0m");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllStaff() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAll Staff Members:");
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM staff");

            while (rs.next()) {
                System.out.println("\033[1m" +
                        "ID: " + rs.getString("id") +
                        ", Name: " + rs.getString("name") +
                        ", Age: " + rs.getString("age") +
                        ", Gender: " + rs.getString("gender") +
                        ", Contact: " + rs.getString("contactNum") +
                        ", Room ID: " + (rs.getString("room") == null ? "None" : rs.getString("room")) +
                        "\033[0m");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllMedicines() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );

            System.out.println("\nAll Medicines:");
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM medicine");

            while (rs.next()) {
                System.out.println("\033[1m" +
                        "ID: " + rs.getString("id") +
                        ", Name: " + rs.getString("name") +
                        ", Type: " + rs.getString("type") +
                        ", Cost: " + rs.getString("cost") +
                        "\033[0m");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }





    public static void main(String[] args){
        Admin admin = new Admin();
        admin.viewAllStaff();
    }

}
