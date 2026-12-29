import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class test {
    public static void main(String[] args) {

        try{
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testing",
                    "root",
                    "1234"
            );

            Statement statement = connection.createStatement();

            ResultSet resultSet = statement.executeQuery("SELECT * FROM student");

            while(resultSet.next()){
                System.out.println(resultSet.getString("name"));
            }

//            String name = "maruf";
//
//
//            String sql = "INSERT INTO student VALUES(3, '" + name + "')";
//            statement.executeUpdate(sql);

        }catch (SQLException e){
            e.printStackTrace();
        }































//        try{
//            Connection connection = DriverManager.getConnection(
//                    "jdbc:mysql://localhost:3306/Hospitalmanagementsystem",
//                    "root",
//                    "1234"
//            );
//
//            Statement statement = connection.createStatement();
//
//
//            ResultSet resultSet = statement.executeQuery("SELECT MAX(id) FROM patient");
//
//            while(resultSet.next()){
//                System.out.println(resultSet.getString("MAX(id)"));
//            }
//
////            String name = "Dr. John Doe";
////            String specialist = "Cardiology";
////            String contactNum = "0123456789";
////
////            String sql = "INSERT INTO doctor (name, specialist, contactNum) VALUES " + "('" + name + "', '" + specialist + "', '" + contactNum + "')";
////            statement.executeUpdate(sql);
//
//
//        }catch (SQLException e){
//            e.printStackTrace();
//        }



    }
    }


