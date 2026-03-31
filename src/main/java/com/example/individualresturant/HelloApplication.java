package com.example.individualresturant;



import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;




public class HelloApplication extends Application {


    @Override

    public void start(Stage primaryStage) throws Exception{
        Parent root =FXMLLoader.load(getClass().getResource("Login.fxml"));
        primaryStage.setTitle("Resturant System");
        primaryStage.setScene(new Scene(root, 600,400));
        primaryStage.show();
    }



    public static void main(String[] args) {


        launch(args);
    }
}