package com.example.individualresturant;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private Button cancelBtn;

    @FXML
    private Button loginBtn;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signupBtn;

    @FXML
    private TextField usernameField;


    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    @FXML
    void cancel(ActionEvent event) {

    }

    @FXML
    void login(ActionEvent event) {


        String username = usernameField.getText();
        String password = passwordField.getText();

        ConnectPostgreSql other = new ConnectPostgreSql(); // Assuming OtherClass is the class containing the getPasswordFromDatabase method
        String storedPassword = other.getPasswordFromDatabase(username);



        if (username.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Empty Fields", "Please enter your username and password.");
        } else if (storedPassword != null && password.equals(storedPassword)) {
            showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome, " + username + "!");

            try {
                // Load the FXML file of the new scene

                Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
                Stage window = (Stage) loginBtn.getScene().getWindow();
                window.setScene(new Scene(root, 600,400));

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
        }






    }


    @FXML
    void signingup(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("SignUp.fxml"));
        Stage window = (Stage) signupBtn.getScene().getWindow();
        window.setScene(new Scene(root, 600,400));

    }

}

