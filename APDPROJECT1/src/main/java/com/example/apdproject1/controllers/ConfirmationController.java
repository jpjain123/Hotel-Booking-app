package com.example.apdproject1.controllers;

import com.example.apdproject1.model.BookingSession;
import com.example.apdproject1.utils.LoggerUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class ConfirmationController {

    @FXML
    private Label confirmationMessage;

    @FXML
    private Label guestDetailsLabel;

    @FXML
    private Label roomDetailsLabel;

    @FXML
    private Label bookingIdLabel;

    @FXML
    public void initialize() {
        confirmationMessage.setText("Thank you for choosing Hotel ABC!");

        guestDetailsLabel.setText(
                "Name: " + BookingSession.guestName +
                        "\nPhone: " + BookingSession.guestPhone +
                        "\nEmail: " + BookingSession.guestEmail +
                        "\nAddress: " + BookingSession.guestAddress
        );

        roomDetailsLabel.setText(
                "Room Type: " + BookingSession.roomType +
                        "\nAdults: " + BookingSession.adultCount +
                        "\nKids: " + BookingSession.kidCount +
                        "\nCheck-in: " + BookingSession.checkInDate +
                        "\nCheck-out: " + BookingSession.checkOutDate
        );

        bookingIdLabel.setText("Your Booking ID: " + BookingSession.bookingId);
    }

    @FXML
    public void goToWelcome(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/welcome.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Welcome");
            stage.show();

            LoggerUtil.logger.info("Navigated to Welcome screen from Confirmation.");
        } catch (IOException e) {
            LoggerUtil.logger.severe("Error loading welcome.fxml: " + e.getMessage());
        }
    }
}
