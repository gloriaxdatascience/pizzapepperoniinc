package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {

        welcomeText.setText("What are you saving for?");


    }

/*    @FXML
    private Label addTransactionText;

    @FXML
    protected void onSetthebudgetButtonClick() {

        addTransactionText.setText("How would you like to save?");


    }  */
}