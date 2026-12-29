package Rooms;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class RegularRoom{
    public void viewInfo(){
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
                    "root",
                    "1234"
            );
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM room WHERE type = 'Regular Room'");
            while(resultSet.next()){
                System.out.println("\033[1mType of Room:\033[0m " + resultSet.getString("type"));
                System.out.println("\033[1mCost per night:\033[0m " + resultSet.getString("cost"));
                System.out.println("\033[1mAvailable Regular Rooms:\033[0m " + resultSet.getString("available"));
            }
            connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }



    }


}
