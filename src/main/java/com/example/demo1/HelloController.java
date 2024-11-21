package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.control.Label;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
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

    @FXML
    private Label BalanceLabel;

    private double monthlyBudget;
    private double monthlyExpenses;

    private final LinkedList<String> inputHistory = new LinkedList<>();



    @FXML
    protected void onHelloButtonClick() { //The function of the first Button

        try {
            String userInput = inputField.getText(); //Get the data from the user input
            monthlyBudget = Double.parseDouble(userInput); //Conversion from String to Double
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

            double balanceDouble = monthlyBudget - monthlyExpenses;
            BalanceLabel.setText("Your Balance: "+ balanceDouble);

            if (monthlyBudget > monthlyExpenses) {
                financiallyResponsibleStatus.setText("Good Job");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: green;");
            } else if(monthlyBudget == monthlyExpenses) {
                financiallyResponsibleStatus.setText("Breaking even.");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: black;");
            } else {
                financiallyResponsibleStatus.setText("No Good Job");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: red;");
            }

            updateInputHistory(userInput);

        } catch (NumberFormatException e) {
            monthlyExpensesText.setText("Invalid input. Please enter a valid number.");
        }
    }

    private void updateInputHistory(String input) {
        if (inputHistory.size() == 10) {
            inputHistory.removeFirst();
        }
        inputHistory.add(input);
    }

    public List<String> getInputHistory() {
        return inputHistory;
    }

    @FXML
    private Button myButton;
    public void secondScreenButton() throws IOException {
        // Load the FXML for the second screen
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("second_screen.fxml"));
        Scene secondScene = new Scene(loader.load());

        second_screenController controller = loader.getController();
        controller.setInputHistory(inputHistory);

        // Get the stage from the current scene
        Stage stage = (Stage) this.myButton.getScene().getWindow();

        // Set the new scene .on the stage
        stage.setScene(secondScene);
    }
}