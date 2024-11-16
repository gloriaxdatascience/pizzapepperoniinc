package com.example.demo1;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;


import java.io.IOException;


public class second_screenController {
    @FXML
    private Button myButton;
    @FXML
    private void goBack() throws IOException {
        // Load the FXML for the second screen
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene secondScene = new Scene(loader.load());

        // Get the stage from the current scene
        Stage stage = (Stage) myButton.getScene().getWindow();

        // Set the new scene .on the stage
        stage.setScene(secondScene);
    }
}