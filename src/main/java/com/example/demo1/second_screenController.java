package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class second_screenController {

    @FXML
    private Button myButton;

    @FXML
    private TextArea historyArea; // Use a TextArea to display the history

    private List<String> inputHistory;

    @FXML
    private void goBack() throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene firstScene = new Scene(loader.load());
        Stage stage = (Stage) myButton.getScene().getWindow();
        stage.setScene(firstScene);
    }

    public void setInputHistory(List<String> inputHistory) {
        this.inputHistory = inputHistory;
        updateHistoryDisplay();
    }

    private void updateHistoryDisplay() {
        if (inputHistory != null && !inputHistory.isEmpty()) {
            StringBuilder historyBuilder = new StringBuilder("Last 10 Inputs:\n");
            for (String input : inputHistory) {
                historyBuilder.append(input).append("\n");
            }
            historyArea.setText(historyBuilder.toString());
        }
    }
}