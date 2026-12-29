package Services;
import java.sql.*;
import java.util.Scanner;


public class UserSystem {
    Connection connection = null;
    public RoomSystem roomSystem = new RoomSystem();
    Scanner sc = new Scanner(System.in);
    public void appointment(){

        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }

        int patientID = 1;
        String name;
        int age;
        String gender;
        String contactNumber;
        String address;
        String patientProblem;
        int doctorID;
        String roomType;
        String roomID = "";
        int staffID = 0;

        // Fetch patient ID from file
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT MAX(id) FROM patient");
            if(resultSet.next()){
                if(resultSet.getObject("MAX(id)") != null){
                    patientID = resultSet.getInt("MAX(id)") + 1;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }





        if(patientID >= 30){
            System.out.println("\033[1;31mSorry, the hospital is currently at full capacity. We cannot accept any new appointments at this time. Please check back later.\033[0m");
        }else{
            // Gather patient information
            System.out.print("\033[1mMaking an appointment\033[0m");

            for (int i = 0; i < 3; i++) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.print("\033[1m.\033[0m");
            }

            System.out.println("\n\033[1mPlease fill up these informations!\033[0m");
            System.out.print("\033[1mYour Full Name: \033[0m");
            name = sc.nextLine();

            System.out.print("\033[1mYour Age: \033[0m");
            age = sc.nextInt();
            sc.nextLine();

            System.out.print("\033[1mYour Gender: \033[0m");
            gender = sc.nextLine();

            System.out.print("\033[1mYour Contact Number: \033[0m");
            contactNumber = sc.nextLine();

            System.out.print("\033[1mYour Address: \033[0m");
            address = sc.nextLine();

            System.out.print("\033[1mYour Medical Issue: \033[0m");
            patientProblem = sc.nextLine();
            System.out.println();



            System.out.println("\033[1m\033[4mAvailable doctors in our hospital:\033[0m");
            viewDoctorInfo();


            System.out.print("\033[1mSelect doctor by ID: \033[0m");
            doctorID = sc.nextInt();
            while(doctorID < 1 || doctorID > 10) {
                System.out.println("Invalid doctor ID. It must be between 1 and 10.");
                System.out.print("\033[1mPlease enter again: \033[0m");
                doctorID = sc.nextInt();
                String buff = sc.nextLine();
            }


            System.out.println("\033[1mDo you want to admit yourself to the hospital?\033[0m");
            System.out.println("\033[1m1. Yes\033[0m");
            System.out.println("\033[1m2. No\033[0m");
            System.out.print("\033[1mInput: \033[0m");
            int admitChoice = sc.nextInt();
            String buff = sc.nextLine();

            int icuNum = roomSystem.icuNUM();
            int otNum = roomSystem.otNUM();
            int roomNum = roomSystem.roomNUM();


            if (admitChoice == 1) {
                this.roomSystem.viewRoomInfo();

                System.out.print("\n\033[1mEnter room type (ICU/Operation Theater/Regular) or type 'E' for exit: \033[0m");
                roomType = sc.nextLine();


                while((roomType.equals("ICU") && icuNum <= 0) || (roomType.equals("Operation Theater") && otNum <= 0) || (roomType.equals("Regular") && roomNum <= 0)){
                    System.out.println("\033[1;31m\nUnfortunately, all rooms of the type '" + roomType + "' are currently booked. Please consider choosing another room type.\n\033[0m");
                    System.out.print("\033[1mEnter room type (ICU/Operation Theater/Regular) or type 'E' for exit: :\033[0m ");
                    roomType = sc.nextLine();
                }

                if(roomType.equals("E")){
                    roomType = "None";
                    staffID = 0;
                    roomID = "None";
                    roomType = "None";

                }else{

                    if (roomType.equals("Regular")) {
                        int num = 0;

                        try{
                            connection = DriverManager.getConnection(
                                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                                    "root",
                                    "1234"
                            );
                            Statement statement = connection.createStatement();
                            ResultSet resultSet = statement.executeQuery("SELECT * FROM room WHERE type = 'Regular Room'");
                            while(resultSet.next()){
                                num = resultSet.getInt("available");
                            }
                            String sql = "UPDATE room SET available = available - 1 WHERE type = 'Regular Room'";
                            statement.executeUpdate(sql);
                            connection.close();
                        }catch (SQLException e){
                            e.printStackTrace();
                        }

                        --num;
                        staffID = 20 - num;
                        roomID = "Regular" + (20 - num);

                    } else if (roomType.equals("Operation Theater")) {
                        int num = 0;
                        try{
                            connection = DriverManager.getConnection(
                                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                                    "root",
                                    "1234"
                            );
                            Statement statement = connection.createStatement();
                            ResultSet resultSet = statement.executeQuery("SELECT * FROM room WHERE type = 'Operation Theatre'");
                            while(resultSet.next()){
                                num = resultSet.getInt("available");
                            }
                            String sql = "UPDATE room SET available = available - 1 WHERE type = 'Operation Theatre'";
                            statement.executeUpdate(sql);
                            connection.close();
                        }catch (SQLException e){
                            e.printStackTrace();
                        }

                        --num;
                        staffID = 20 + 7 - num;
                        roomID = "OT" + (7 - num);

                    } else if (roomType.equals("ICU")) {
                        int num = 0;
                        try{
                            connection = DriverManager.getConnection(
                                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                                    "root",
                                    "1234"
                            );
                            Statement statement = connection.createStatement();
                            ResultSet resultSet = statement.executeQuery("SELECT * FROM room WHERE type = 'ICU'");
                            while(resultSet.next()){
                                num = resultSet.getInt("available");
                            }
                            String sql = "UPDATE room SET available = available - 1 WHERE type = 'ICU'";
                            statement.executeUpdate(sql);
                            connection.close();
                        }catch (SQLException e){
                            e.printStackTrace();
                        }

                        --num;
                        staffID = 27 + 3 - num;
                        roomID = "ICU" + (3 - num);
                    }
                }

            } else {
                staffID = 0;
                roomID = "None";
                roomType = "None";
            }


            System.out.print("\033[1mProcessing\033[0m");
            for (int i = 0; i < 3; i++) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.print("\033[1m.\033[0m");
            }
            System.out.println("\nCompleted!");
            System.out.println("\033[1;32m\nAppointment Successfully Confirmed. Please remember your Patient ID [" + patientID + "] for future reference.\n\033[0m");



            // Save patient information to file
            try{
                connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                        "root",
                        "1234"
                );
                Statement statement = connection.createStatement();
                String sql = "INSERT INTO patient (id, name, age, gender, contactNum, address, medicalIssue, doctor_id, staff_id, room_id) VALUES " + "(" + patientID + ", '" + name + "', " + age + ", '" + gender + "', '" + contactNumber + "', '" + address + "', '" + patientProblem + "', " + doctorID + ", " + (staffID == 0 ? "NULL" : staffID) + ", " + (roomID.equals("None") ? "NULL" : "'" + roomID + "'") + ")";
                statement.executeUpdate(sql);
                connection.close();
            }catch (SQLException e){
                e.printStackTrace();
            }

        }
    }

    public void viewAssignedPatients(int doctorID) {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        int max = 0;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT MAX(id) FROM doctor");

            if(resultSet.next()){
                max = resultSet.getInt("MAX(id)");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }


        while(doctorID < 1 || doctorID > 10) {
            System.out.println("Invalid doctor ID. It must be between 1 and " + max + ".");
            System.out.print("\033[1mPlease submit your doctor ID again: \033[0m");
            doctorID = sc.nextInt();
            sc.nextLine();
        }

        try {

            System.out.println("\033[1;4m\nPatients under your care:\033[0m");
            Statement listStatement = connection.createStatement();
            ResultSet listResult = listStatement.executeQuery(
                    "SELECT id, name FROM patient WHERE doctor_id = " + doctorID
            );

            boolean hasPatients = false;
            while(listResult.next()) {
                hasPatients = true;
                System.out.println("ID: " + listResult.getInt("id") + " | Name: " + listResult.getString("name"));
            }

            if (!hasPatients) {
                System.out.println("No patients currently assigned to you.\n\n");
                return;
            }


            System.out.print("\n\033[1mEnter Patient ID to view full details (0 to exit): \033[0m");
            int patientID = sc.nextInt();
            sc.nextLine();

            if (patientID == 0) return;

            // Verify the patient belongs to this doctor
            Statement verifyStmt = connection.createStatement();
            ResultSet verifyRs = verifyStmt.executeQuery(
                    "SELECT id FROM patient WHERE id = " + patientID +
                            " AND doctor_id = " + doctorID
            );

            if (!verifyRs.next()) {
                System.out.println("\033[31mError: This patient is not under your care.\033[0m");
                return;
            }


            System.out.println("\033[1;4m\nPatient Details:\033[0m");
            Statement detailStmt = connection.createStatement();
            ResultSet detailRs = detailStmt.executeQuery(
                    "SELECT * FROM patient WHERE id = " + patientID
            );

            if (detailRs.next()) {
                System.out.println("ID: " + detailRs.getInt("id"));
                System.out.println("Name: " + detailRs.getString("name"));
                System.out.println("Age: " + detailRs.getString("age"));
                System.out.println("Gender: " + detailRs.getString("gender"));
                System.out.println("Contact Number: " + detailRs.getString("contactNum"));
                System.out.println("Patient Problem: " + detailRs.getString("medicalissue"));
                System.out.println("Appointed Room ID: " + detailRs.getString("room_id"));
                System.out.println("Appointed Room Assistant: ");

                if (detailRs.getObject("staff_id") != null) {
                    int staffID = detailRs.getInt("staff_id");
                    Statement staffStmt = connection.createStatement();
                    ResultSet staffRs = staffStmt.executeQuery(
                            "SELECT id, name FROM staff WHERE id = " + staffID
                    );
                    if (staffRs.next()) {
                        System.out.println("ID: " + staffRs.getInt("id"));
                        System.out.println("Name: " + staffRs.getString("name"));
                    }
                } else {
                    System.out.println("ID: None");
                    System.out.println("Name: None");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void viewPatientInfo(int ID){
        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }

        int max = 0;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT MAX(id) FROM patient");

            if(resultSet.next()){
                max = resultSet.getInt("MAX(id)");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        while(ID < 1 || ID > max) {
            System.out.println("Invalid patient ID. It must be between 1 and " + max + ".");
            System.out.print("\033[1mPlease submit your patient ID again: \033[0m");
            ID = sc.nextInt();
            String buff = sc.nextLine();
        }

        System.out.println("\033[1m\033[4mPatient Details:\033[0m");

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM patient WHERE id = " + ID);

            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Name: " + resultSet.getString("name"));
                System.out.println("Age: " + resultSet.getString("age"));
                System.out.println("Gender: " + resultSet.getString("gender"));
                System.out.println("Contact Number: " + resultSet.getString("contactNum"));
                System.out.println("Address: " + resultSet.getString("address"));
                System.out.println("Patient Problem: " + resultSet.getString("medicalissue") + "\n");

                int docID = resultSet.getInt("patient.doctor_id");
                int staffID = resultSet.getInt("patient.staff_id");

                System.out.println("\u001B[1m\u001B[4mApppointed Doctor Details:\u001B[0m");
                Statement innerstament1 = connection.createStatement();
                ResultSet resultSet2 = innerstament1.executeQuery("SELECT * FROM doctor WHERE id = " + docID);
                while (resultSet2.next()){
                    System.out.println("ID: " + resultSet2.getInt("id"));
                    System.out.println("Name: " + resultSet2.getString("name"));
                    System.out.println("Specialist: " + resultSet2.getString("specialist"));
                    System.out.println("Age: " + resultSet2.getString("age"));
                    System.out.println("Gender: " + resultSet2.getString("gender"));
                    System.out.println("Contact Number: " + resultSet2.getString("contactNum") + "\n");
                }

                System.out.println("\u001B[1m\u001B[4mApppointed Room ID:\u001B[0m" + resultSet.getString("patient.room_id") + "\n");
                System.out.println("\u001B[1m\u001B[4mApppointed Room Assistant Details:\u001B[0m");


                if (resultSet.getObject("patient.staff_id") != null) {
                    Statement innerstatement2 = connection.createStatement();
                    ResultSet resultSet3 = innerstatement2.executeQuery("SELECT id, name FROM staff WHERE id = " + staffID);
                    while (resultSet3.next()) {
                        System.out.println("ID: " + resultSet3.getInt("staff.id"));
                        System.out.println("Name: " + resultSet3.getString("staff.name"));
                    }
                } else {
                    System.out.println("ID: " + "None");
                    System.out.println("Name: " + "None");
                }
                System.out.println();

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    public void viewDoctorInfo(){
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM doctor");
            while(resultSet.next()){
                System.out.println("\033[1m" + "ID: " +  resultSet.getString("id") + ", Name: " + resultSet.getString("name") + ", Specialist: " + resultSet.getString("specialist") + ", Age: " + resultSet.getString("age") + ", Contact Number: " + resultSet.getString("contactNum") + "\033[0m");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void viewAssignedRoom(int staffID){

        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }

        int max = 0;
        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT MAX(id) FROM staff");

            if(resultSet.next()){
                max = resultSet.getInt("MAX(id)");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        while(staffID < 1 || staffID > max) {
            System.out.println("Invalid staff ID. It must be between 1 and " + max + ".");
            System.out.print("\033[1mPlease submit your staff ID again: \033[0m");
            staffID = sc.nextInt();
            String buff = sc.nextLine();
        }

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM staff WHERE id = " + staffID);

            System.out.println("\033[1m\033[4m\nYour Info:\033[0m ");
            while (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Name: " + resultSet.getString("name"));
                System.out.println("Age: " + resultSet.getString("age"));
                System.out.println("Gender: " + resultSet.getString("gender"));
                System.out.println("Contact Number: " + resultSet.getString("contactNum") + "\n");

                System.out.print("\033[1m\033[4m\nYour Assigned Room:\033[0m "+ resultSet.getString("room") + "\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
