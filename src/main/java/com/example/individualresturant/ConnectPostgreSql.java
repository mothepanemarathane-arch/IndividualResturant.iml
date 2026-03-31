package com.example.individualresturant;

import java.sql.*;

import java.util.logging.Level;
import java.util.logging.Logger;


//import javafx.scene.control.Alert;

public class ConnectPostgreSql {



    public static void writeToDatabase(String userFname, String userLname, String userName, String userPassword){
        String url ="jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";

        String firstname = userFname;
        String lastname = userLname;
        String usernam = userName;
        String pass = userPassword;


        String query = "INSERT INTO formyuser(firstname , lastname, username, password) VALUES(?,?,?,?)";



        try(Connection conn = DriverManager.getConnection(url,user,password);

            PreparedStatement pst = conn.prepareStatement(query)){

            pst.setString(1,firstname);
            pst.setString(2,lastname);
            pst.setString(3,usernam);
            pst.setString(4,pass);
            pst.executeUpdate();
            System.out.println("Successfully Signed Up");

            //Making Alerts
//            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
//            alert.setContentText("Successfully Created");
//            alert.showAndWait();

        }catch (SQLException ex){
   //         Logger lgr = System.Logger.getLogger(ConnectPostgreSql.class.getName());
    //        lgr.log(Level.SEVERE, ex.getMessage(), ex);
    //       System.Logger logger = System.getLogger(ConnectPostgreSql.class.getName());
     //      logger.log(System.Logger.Level.ERROR, ex.getMessage(), ex);

            Logger lgr = Logger.getLogger(ConnectPostgreSql.class.getName());
            lgr.log(Level.SEVERE, ex.getMessage(), ex);
        }
    }


    // ABOUT TRANSACTIONS
    public static void saveTransaction(String dinner, String dessert, String drink,
                                       double total, double cash, double change) {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";

        String query = "INSERT INTO transactions(dinner, dessert, drink, total, cash, change) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, dinner);
            pst.setString(2, dessert);
            pst.setString(3, drink);
            pst.setDouble(4, total);
            pst.setDouble(5, cash);
            pst.setDouble(6, change);

            pst.executeUpdate();

            System.out.println("Transaction saved!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }









    public String getPasswordFromDatabase(String username) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";

        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection(url, user, password);
            String query = "SELECT password FROM formyuser WHERE username = ?";
            statement = connection.prepareStatement(query);
            statement.setString(1, username);
            resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getString("password");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) {
                    resultSet.close();
                }
                if (statement != null) {
                    statement.close();
                }
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return null; // Return null if username is not found in the database or an error occurred
    }











}
