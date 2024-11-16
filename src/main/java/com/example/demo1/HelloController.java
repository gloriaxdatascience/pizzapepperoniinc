package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class HelloController {

    @FXML
    private Label secondButtonText;

    @FXML
    private TextField inputField;

    @FXML
    private Text monthlyBudgetText;

    @FXML
    protected void onHelloButtonClick() {

        String userInput = inputField.getText();
        int monthlyBudget = Integer.parseInt(userInput);
        monthlyBudgetText.setText("Your monthly budget: " + monthlyBudget);
    }

    @FXML
    private Text monthlyExpensesText;

    @FXML
    protected void onSecondButtonClick() {

        String userInput = inputField.getText();
        int monthlyExpenses = Integer.parseInt(userInput);
        monthlyExpensesText.setText("Your monthly Expenses: " + monthlyExpenses);
    }
}