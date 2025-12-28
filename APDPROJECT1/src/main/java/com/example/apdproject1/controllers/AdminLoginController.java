package com.example.apdproject1.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import com.example.apdproject1.utils.LoggerUtil;
import com.example.apdproject1.database.Database;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    public void handleLogin(ActionEvent event) {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        LoggerUtil.logger.info("Admin attempting login: " + username);

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM admins WHERE username = ? AND password = ?")) {

            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                LoggerUtil.logger.info("Admin login successful.");
                errorLabel.setText("");

                Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/admin_dashboard.fxml"));
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Admin Dashboard");
                stage.show();
            } else {
                errorLabel.setText("Invalid username or password.");
                LoggerUtil.logger.warning("Failed admin login attempt.");
            }

        } catch (Exception e) {
            LoggerUtil.logger.severe("Login error: " + e.getMessage());
            errorLabel.setText("Something went wrong. Try again.");
        }
    }
}
