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


    // Declare and annotate the UI components using @FXML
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

    private double monthlyBudget;// Variable to store the monthly budget
    private double monthlyExpenses;// Variable to store the total monthly expenses


    private final LinkedList<String> inputHistory = new LinkedList<>();



    @FXML
    protected void onHelloButtonClick() { //The function of the first Button

        try {
            String userInput = inputField.getText(); //Get the data from the user input
            monthlyBudget = Double.parseDouble(userInput); //Conversion from String to Double
            monthlyBudgetText.setText("Your monthly budget: " + monthlyBudget);// Update the text to show the budget
        } catch(NumberFormatException e){// Handle invalid number input
            monthlyBudgetText.setText("Invalid input. Please enter a valid number.");// Display error message
        }
    }


    // This method is triggered when the second button is clicked (for expenses)
    @FXML
    protected void onSecondButtonClick() {
        try {
            String userInput = inputField.getText();// Get the user input for the expense
            double oneExpense = Double.parseDouble(userInput);// Convert the input into a double

            monthlyExpenses += oneExpense;// Add the expense to the total monthly expenses
            monthlyExpensesText.setText("Your monthly Expenses: " + monthlyExpenses);// Display updated expenses

            double balanceDouble = monthlyBudget - monthlyExpenses;// Calculate the remaining balance
            BalanceLabel.setText("Your Balance: "+ balanceDouble);// Display the remaining balance

            // Check if the user is financially responsible based on budget and expenses
            if (monthlyBudget > monthlyExpenses) {
                financiallyResponsibleStatus.setText("Good Job");// Positive feedback
                financiallyResponsibleStatus.setStyle("-fx-text-fill: green;");// Green color for good performance
            } else if(monthlyBudget == monthlyExpenses) {
                financiallyResponsibleStatus.setText("Breaking even.");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: black;");
            } else {
                financiallyResponsibleStatus.setText("No Good Job");
                financiallyResponsibleStatus.setStyle("-fx-text-fill: red;");
            }

            // Update input history after processing the expense input
            updateInputHistory(userInput);

        } catch (NumberFormatException e) {// Handle invalid number input
            monthlyExpensesText.setText("Invalid input. Please enter a valid number.");
        }
    }

    // This method adds the user's input to the input history list, maintaining a limit of 10 items
    private void updateInputHistory(String input) {
        if (inputHistory.size() == 10) {// Check if the history size exceeds the limit
            inputHistory.removeFirst();// Remove the oldest input if limit is reached
        }
        inputHistory.add(input);// Add the new input to the history
    }

    // Getter method to access the input history from outside the controller
    public List<String> getInputHistory() {
        return inputHistory;
    }

    @FXML
    private Button myButton;// A button to navigate to the second screen

    // This method switches to the second screen when the button is clicked
    public void secondScreenButton() throws IOException {
        // Load the FXML for the second screen
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("second_screen.fxml"));
        Scene secondScene = new Scene(loader.load());// Create a new scene with the loaded FXML

        // Get the controller for the second screen
        second_screenController controller = loader.getController();
        controller.setInputHistory(inputHistory);// Pass the input history to the second screen controller

        // Get the stage from the current scene
        Stage stage = (Stage) this.myButton.getScene().getWindow();

        // Set the new scene .on the stage
        stage.setScene(secondScene);
    }
}