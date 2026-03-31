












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

public class SignupController {

    @FXML
    private Button ExitBtn;

    @FXML Button continueBtn;

    @FXML
    private TextField firstnameField;

    @FXML
    private TextField lastnameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signButton;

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
    public void continue1(ActionEvent event) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("Login.fxml"));
        Stage window = (Stage) continueBtn.getScene().getWindow();
        window.setScene(new Scene(root, 600,400));


    }

    @FXML
    void exit(ActionEvent event) {

    }

    @FXML
    public void signup(ActionEvent event) {
        System.out.println(firstnameField.getText());
        System.out.println(lastnameField.getText());
        System.out.println(usernameField.getText());
        System.out.println(passwordField.getText());
        ConnectPostgreSql.writeToDatabase(firstnameField.getText(), lastnameField.getText(), usernameField.getText(), passwordField.getText());


        showAlert(Alert.AlertType.INFORMATION, "Sign up Successful", "You have Successfully signed up!");
   }

//   if (firstnameField.getText().isEmpty() ||
//            lastnameField.getText().isEmpty() ||
//            usernameField.getText().isEmpty() ||
//            passwordField.getText().isEmpty()) {
//
//        showAlert(Alert.AlertType.WARNING, "Error", "All fields are required!");
//        return;
//    }
//

}

