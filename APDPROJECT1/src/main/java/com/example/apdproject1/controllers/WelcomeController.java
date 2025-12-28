package com.example.apdproject1.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import com.example.apdproject1.utils.LoggerUtil;

public class WelcomeController {

    public void startBooking(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/RoomSelection.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Select Room");
        stage.show();
        LoggerUtil.logger.info("Navigated to Room Selection.");
    }

    public void adminLogin(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/admin_login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Admin Login");
        stage.show();
        LoggerUtil.logger.info("Navigated to Admin Login.");
    }

    public void openFeedback(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/feedback.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Feedback");
        stage.show();
        LoggerUtil.logger.info("Navigated to Feedback screen.");
    }
}
