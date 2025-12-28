package com.example.apdproject1.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.Node;
import javafx.stage.Stage;
import com.example.apdproject1.utils.LoggerUtil;

import java.io.IOException;
import java.time.LocalDate;

public class BookingController {

    @FXML
    private Spinner<Integer> guestCountSpinner;

    @FXML
    private DatePicker checkInDate;

    @FXML
    private DatePicker checkOutDate;

    // Page 1: Visibility of components
    @FXML
    private javafx.scene.layout.VBox page1;

    // Page 2: Visibility of components
    @FXML
    private javafx.scene.layout.VBox page2;

    @FXML
    public void initialize() {
        guestCountSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 2, 1));

        // Initially, show page 1 (number of guests), hide page 2 (dates selection)
        page1.setVisible(true);
        page2.setVisible(false);
    }

    // Transition from page 1 to page 2
    @FXML
    public void nextStep(ActionEvent event) {
        int guests = guestCountSpinner.getValue();
        LoggerUtil.logger.info("Guests: " + guests);

        // Validate number of guests (1 or 2)
        if (guests < 1 || guests > 2) {
            LoggerUtil.logger.warning("Invalid number of guests. Please select between 1 and 2.");
            return; // Optionally show an error message to the user
        }

        // Hide Page 1 and Show Page 2
        page1.setVisible(false);
        page2.setVisible(true);
    }

    // Transition from page 2 to the next step (room selection)
    @FXML
    public void confirmDates(ActionEvent event) {
        LocalDate checkIn = checkInDate.getValue();
        LocalDate checkOut = checkOutDate.getValue();

        LoggerUtil.logger.info("Check-in: " + checkIn);
        LoggerUtil.logger.info("Check-out: " + checkOut);

        // Validate the check-in and check-out dates
        if (checkIn == null || checkOut == null || checkIn.isAfter(checkOut)) {
            LoggerUtil.logger.warning("Invalid dates entered.");
            return; // Optionally show an error message to the user
        }

        // TODO: Store this data (e.g., in a shared class or singleton)

        // Transition to the next page (room selection)
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/room_suggestion.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Room Selection");
            stage.show();
        } catch (IOException e) {
            LoggerUtil.logger.severe("Failed to load room_suggestion.fxml: " + e.getMessage());
        }
    }

    // Go back to the welcome screen
    @FXML
    public void goBack(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/welcome.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Welcome");
        stage.show();
    }
}
