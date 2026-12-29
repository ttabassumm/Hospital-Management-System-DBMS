package Services;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class BillingSystem {

    String roomType = "None";
    Connection connection = null;
    public void billing(int patientID, int daysStayed) {

        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
        }catch (SQLException e){
            e.printStackTrace();
        }

        try{
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM patient WHERE id = " + patientID);
            while(resultSet.next()){
                roomType = resultSet.getString("room_id");
                if(resultSet.wasNull()){
                    roomType = "None";
                }else if(roomType.contains("ICU")){
                    roomType = "ICU";
                }else if(roomType.contains("Regular")){
                    roomType = "Regular Room";
                }else if(roomType.contains("Operation")){
                    roomType = "Operation Theatre";
                }
            }

            System.out.println(roomType);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        generateBill(roomType, daysStayed);
    }

    public void generateBill(String roomType, int daysStayed) {
        int roomRent = 0;
        int doctorFee;

        if (daysStayed > 0) {
            doctorFee = 1200 + (500 * (daysStayed - 1));  
        } else {
            doctorFee = 1200;  
        }

        if(roomType.equals("None")){
            roomRent = 0;
        }else {
            try {
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM room WHERE type = '" + roomType + "'");
                while (resultSet.next()) {
                    roomRent = resultSet.getInt("cost");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }


        int totalRoomRent = roomRent * daysStayed;
        int totalBill = doctorFee + totalRoomRent;

        // Bolded print statements
        System.out.println("\n\u001B[1m\u001B[4mBilling Summary:\u001B[0m");
        System.out.println("\u001B[1mDoctor Fee: \u001B[0m" + doctorFee + " taka (1200 for the first day, 500 for subsequent days)");
        System.out.println("\u001B[1mRoom Rent (" + roomType + "): \u001B[0m" + totalRoomRent + " taka");
        System.out.println("\u001B[1mTotal Bill: \u001B[0m" + totalBill + " taka\n");
    }

}
