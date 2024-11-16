package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.control.Label;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class HelloController {



    @FXML
    private TextField inputField;

    @FXML
    private Text monthlyBudgetText;

    @FXML
    private Text monthlyExpensesText;

    @FXML
    private Label financiallyResponsibleStatus;

    private double monthlyBudget = 0;
    private double monthlyExpenses = 0;



    @FXML
    protected void onHelloButtonClick() {

        try {
            String userInput = inputField.getText();
            double monthlyBudget = Double.parseDouble(userInput);
            monthlyBudgetText.setText("Your monthly budget: " + monthlyBudget);
        } catch(NumberFormatException e){
            monthlyBudgetText.setText("Invalid input. Please enter a valid number.");
        }
    }



    @FXML
    protected void onSecondButtonClick() {
        try {
            String userInput = inputField.getText();
            double oneExpense = Double.parseDouble(userInput);

            monthlyExpenses += oneExpense;
            monthlyExpensesText.setText("Your monthly Expenses: " + monthlyExpenses);

            if (monthlyBudget < monthlyExpenses) {
                financiallyResponsibleStatus.setText("Good Job");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: green;");
            } else {
                financiallyResponsibleStatus.setText("No Good Job");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: red;");
            }

        } catch (NumberFormatException e) {
            monthlyExpensesText.setText("Invalid input. Please enter a valid number.");
        }
    }



    @FXML
    private Button myButton;
    public void secondScreenButton() throws IOException {
        // Load the FXML for the second screen
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("screen2.fxml"));
        Scene secondScene = new Scene(loader.load());

        // Get the stage from the current scene
        Stage stage = (Stage) this.myButton.getScene().getWindow();

        // Set the new scene .on the stage
        stage.setScene(secondScene);
    }
}