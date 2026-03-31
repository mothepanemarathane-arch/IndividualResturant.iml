package com.example.individualresturant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;


public class HelloController {

//    @FXML public void calrbBeef(){}
//    @FXML public void calrbChicken(){}
//    @FXML public void calrbMarcaron(){}
//    @FXML public void calrbCustard(){}
//    @FXML public void calrbChocolate(){}
//    @FXML public void calrbCupcake(){}




    @FXML
    private String selectedDrink = "";

    @FXML
    private RadioButton rbBeef;
    @FXML
    private RadioButton rbChicken;
    @FXML
    private RadioButton rbMarcaron;
//    @FXML
////    private MenuButton chooseDrink;
    @FXML
    private RadioButton rbCustard;
    @FXML
    private RadioButton rbChocolate;
    @FXML
    private RadioButton rbCupcakes;
    @FXML
    private TextField totalAmount;
    @FXML
    private TextField amountTendered;
    @FXML
    private TextField change;
    @FXML
    private Button totalAmountBtn;
    @FXML
    private Button changeButton;
    @FXML
    private Button resetButton;
    @FXML
    private Button exitButton;
    double total = 0.0;

    @FXML public void calrbBeef(){
        if (rbBeef.isSelected()) {


            total += 26.50;
        }
    }
    @FXML public void calrbChicken(){
        if (rbChicken.isSelected()) {
            total += 21.70;
        }

    }

    @FXML public void calrbMarcaron(){
        if (rbMarcaron.isSelected()){


            total += 30.50;
        }
    }

    @FXML public void calrbCustard() {
        if (rbCustard.isSelected()) {

            total += 16.50;

    }
    }

    @FXML public void calrbChocolate() {
        if (rbChocolate.isSelected()) {
            total += 24.50;

    }
    }

    @FXML public void calrbCupcake() {
        if (rbCupcakes.isSelected()) {
            total += 35.50;

    }
    }
    @FXML
    public void selectDrink(ActionEvent event) {
        MenuItem item = (MenuItem) event.getSource();
        selectedDrink = item.getText();

        // Add price to total
        if (selectedDrink.contains("123")) {
            total += 123;
        } else if (selectedDrink.contains("109")) {
            total += 109;
        }
    }


    private double calculateTotal() {
        double total = 0;

        if (rbBeef.isSelected()) total += 26.50;
        if (rbChicken.isSelected()) total += 21.70;
        if (rbMarcaron.isSelected()) total += 30.50;
        if (rbCustard.isSelected()) total += 16.50;
        if (rbChocolate.isSelected()) total += 24.50;
        if (rbCupcakes.isSelected()) total += 35.50;

        return total;
    }


    public void calculateAllTotalAmount() {




        totalAmount.setText(String.valueOf(total));
    }




//    @FXML
//    private void calTotalAmount(ActionEvent event) {
//       // double total = calculateAllTotalAmount();
////        double changeAmount = Double.parseDouble(change.getText());
////        totalAmount.setText(String.format("%.2f", total + changeAmount));
//        totalAmount.setText(String.valueOf(total));
//        calrbBeef();
//        calrbChicken();
//
//    }
@FXML
private void calTotalAmount(ActionEvent event) {

    total = 0;

    if (rbBeef.isSelected()) total += 26.50;
    if (rbChicken.isSelected()) total += 21.70;
    if (rbMarcaron.isSelected()) total += 30.50;

    if (rbCustard.isSelected()) total += 16.50;
    if (rbChocolate.isSelected()) total += 24.50;
    if (rbCupcakes.isSelected()) total += 35.50;

    // include drink
    if (selectedDrink.contains("123")) total += 123;
    if (selectedDrink.contains("109")) total += 109;

    totalAmount.setText(String.format("%.2f", total));
}



    @FXML
    private void change(ActionEvent event) {
//        double changeAmount = calculateChange();
//        totalAmount.setText("");
//        change.setText("");
//
////        amountTendered.setText(String.format("%.2f", changeAmount));
//        amountTendered.setText(String.valueOf(changeAmount));
//        try {
//            double total = Double.parseDouble(totalAmount.getText());
//            double amount = Double.parseDouble(amountTendered.getText());
//
//            double changeAmount = amount - total;
//
//            if (changeAmount < 0) {
//                change.setText("Invalid amount tendered");
//            } else {
//                change.setText(String.format("%.2f", changeAmount));
//            }
//        } catch (NumberFormatException e) {
//            change.setText("Invalid input");
//        }

        try {
            double totalValue = Double.parseDouble(totalAmount.getText());
            double amountValue = Double.parseDouble(amountTendered.getText());

            double changeAmount = amountValue - totalValue;

            if (changeAmount < 0) {
                change.setText("Invalid amount tendered");
            } else {
                change.setText(String.format("%.2f", changeAmount));

                // 🟢 GET SELECTED ITEMS
                String dinner = "";
                if (rbBeef.isSelected()) dinner += "Beef ";
                if (rbChicken.isSelected()) dinner += "Chicken ";
                if (rbMarcaron.isSelected()) dinner += "Marcaron ";

                String dessert = "";
                if (rbCustard.isSelected()) dessert += "Custard ";
                if (rbChocolate.isSelected()) dessert += "Chocolate ";
                if (rbCupcakes.isSelected()) dessert += "Cupcake ";




                String drinks = selectedDrink;

                if (drinks.isEmpty()) {
                    drinks = "None";
                }

                // 🟢 SAVE TO DATABASE
                saveTransactionToDB(
                        dinner.trim(),
                        dessert.trim(),
                        drinks,
                        totalValue,
                        amountValue,
                        changeAmount
                );
            }

        } catch (NumberFormatException e) {
            change.setText("Invalid input");
        }


    }


    @FXML
    private void reset(ActionEvent event) {
        rbBeef.setSelected(false);
        rbChicken.setSelected(false);
        rbMarcaron.setSelected(false);
        rbCustard.setSelected(false);
        rbChocolate.setSelected(false);
        rbCupcakes.setSelected(false);
//        chooseDrink.getItems().clear();
        change.setText("");
        amountTendered.setText("");
        totalAmount.setText("");
        total = 0;

    }

    @FXML
    private void exit(ActionEvent event) {
        System.exit(0);

    }


    public Button getTotalAmountBtn() {
        return totalAmountBtn;
    }

    public void setTotalAmountBtn(Button totalAmountBtn) {
        this.totalAmountBtn = totalAmountBtn;
    }

    public Button getChangeButton() {
        return changeButton;
    }

    public void setChangeButton(Button changeButton) {
        this.changeButton = changeButton;
    }

    public Button getResetButton() {
        return resetButton;
    }

    public void setResetButton(Button resetButton) {
        this.resetButton = resetButton;
    }

    public Button getExitButton() {
        return exitButton;
    }

    public void setExitButton(Button exitButton) {
        this.exitButton = exitButton;
    }




    private void saveTransactionToDB(String dinner, String dessert, String drinks,
                                     double total, double tendered, double changeAmount) {

        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";

        String query = "INSERT INTO transactions(dinner, dessert, drinks, total_amount, amount_tendered, change) VALUES(?,?,?,?,?,?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = conn.prepareStatement(query)) {

            pst.setString(1, dinner);
            pst.setString(2, dessert);
            pst.setString(3, drinks);
            pst.setDouble(4, total);
            pst.setDouble(5, tendered);
            pst.setDouble(6, changeAmount);

            pst.executeUpdate();
            System.out.println("Transaction saved!");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }




}
