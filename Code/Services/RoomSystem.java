package Services;
import Rooms.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RoomSystem {
    ICU icu = new ICU();
    OperationTheater ot = new OperationTheater();
    RegularRoom rRoom = new RegularRoom();

    public void viewRoomInfo(){
        RoomSystem roomSystem = new RoomSystem();
        System.out.println("\033[1mTypes of Rooms Available in the Hospital:\n\033[0m");

        System.out.print("\033[1m1. \033[0m");
        roomSystem.rRoom.viewInfo();
        System.out.println("");
        System.out.print("\033[1m2. \033[0m");
        roomSystem.ot.viewInfo();
        System.out.println("");
        System.out.print("\033[1m3. \033[0m");
        roomSystem.icu.viewInfo();

    }


    public int icuNUM(){
        int num = 0;
        Connection connection = null;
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
            connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return num;
    }

    public int otNUM(){
        int num = 0;
        Connection connection = null;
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
            connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return num;
    }

    public int roomNUM(){
        int num = 0;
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
                num = resultSet.getInt("available");
            }
            connection.close();
        }catch (SQLException e){
            e.printStackTrace();
        }
        return num;
    }

  
}


