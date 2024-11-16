package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private Label secondButtonText;

    @FXML
    private TextField inputField;

    @FXML
    protected void onHelloButtonClick() {

        String userInput = inputField.getText();
        welcomeText.setText("What are you saving for?");
    }

    @FXML
    protected void onSecondButtonClick() {

      //  secondButtonText.setText("This is the second button");
    }
}