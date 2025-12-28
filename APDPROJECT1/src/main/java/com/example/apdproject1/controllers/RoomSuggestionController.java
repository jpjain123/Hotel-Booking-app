package com.example.apdproject1.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.Node;
import com.example.apdproject1.utils.LoggerUtil;

import java.io.IOException;

public class RoomSuggestionController {

    @FXML
    private Label suggestionLabel;

    @FXML
    private Label priceEstimateLabel;

    // Example pricing (can later be dynamic or fetched from DB)
    private static final float SINGLE_PRICE = 100.0f;
    private static final float DOUBLE_PRICE = 180.0f;
    private static final float TAX_RATE = 0.13f;

    @FXML
    public void initialize() {
        // For now, let's simulate we retrieved guest count from a static/shared variable
        int guestCount = 3; // TODO: Replace with actual session/shared value

        StringBuilder suggestionText = new StringBuilder();
        float estimatedPrice = 0.0f;

        if (guestCount == 1 || guestCount == 2) {
            suggestionText.append("We recommend 1 Single Room.");
            estimatedPrice = SINGLE_PRICE;
        } else if (guestCount == 3 || guestCount == 4) {
            suggestionText.append("We recommend 1 Double Room.");
            estimatedPrice = DOUBLE_PRICE;
        } else {
            int doubles = guestCount / 4;
            int remainder = guestCount % 4;
            int singles = (remainder + 1) / 2;

            suggestionText.append("We recommend: ")
                    .append(doubles).append(" Double Room(s)");

            if (singles > 0) {
                suggestionText.append(" and ").append(singles).append(" Single Room(s)");
            }

            estimatedPrice = doubles * DOUBLE_PRICE + singles * SINGLE_PRICE;
        }

        float tax = estimatedPrice * TAX_RATE;
        float total = estimatedPrice + tax;

        suggestionLabel.setText(suggestionText.toString());
        priceEstimateLabel.setText(String.format("Total Estimate: $%.2f (Incl. Tax)", total));

        LoggerUtil.logger.info("Room suggestion generated for " + guestCount + " guest(s).");
    }

    @FXML
    public void confirmBooking(ActionEvent event) {
        try {
            LoggerUtil.logger.info("Booking confirmed. Redirecting to confirmation screen.");
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/confirmation.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Booking Confirmed");
            stage.show();
        } catch (IOException e) {
            LoggerUtil.logger.severe("Error loading confirmation.fxml: " + e.getMessage());
        }
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            LoggerUtil.logger.info("Returning to guest details screen.");
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/guest_details.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Details");
            stage.show();
        } catch (IOException e) {
            LoggerUtil.logger.severe("Error loading guest_details.fxml: " + e.getMessage());
        }
    }
}
