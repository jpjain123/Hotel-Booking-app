package com.example.apdproject1.controllers;

import com.example.apdproject1.model.BookingSession;
import com.example.apdproject1.utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;


public class RoomSelectionController {

    @FXML private Spinner<Integer> standardSpinner;
    @FXML private Spinner<Integer> deluxeSpinner;
    @FXML private Spinner<Integer> premiumSpinner;
    @FXML private Spinner<Integer> suiteSpinner;

    @FXML private TextField adultCountField;
    @FXML private TextField kidCountField;

    @FXML private DatePicker checkInPicker;
    @FXML private DatePicker checkOutPicker;

    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        // Initialize spinners: min=0, max=10, initial=0
        standardSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
        deluxeSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
        premiumSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
        suiteSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
    }

    @FXML
    public void proceedToGuestInfo(ActionEvent event) {
        try {
            int standardRooms = standardSpinner.getValue();
            int deluxeRooms = deluxeSpinner.getValue();
            int premiumRooms = premiumSpinner.getValue();
            int suiteRooms = suiteSpinner.getValue();

            int totalRooms = standardRooms + deluxeRooms + premiumRooms + suiteRooms;

            int adults = Integer.parseInt(adultCountField.getText().trim());
            int kids = Integer.parseInt(kidCountField.getText().trim());

            if (totalRooms == 0) {
                errorLabel.setText("Please select at least one room.");
                return;
            }
            if (adults < 1) {
                errorLabel.setText("Please enter at least 1 adult.");
                return;
            }
            if (checkInPicker.getValue() == null || checkOutPicker.getValue() == null) {
                errorLabel.setText("Please select check-in and check-out dates.");
                return;
            }
            if (checkOutPicker.getValue().isBefore(checkInPicker.getValue()) || checkOutPicker.getValue().isEqual(checkInPicker.getValue())) {
                errorLabel.setText("Check-out date must be after check-in date.");
                return;
            }

            // Business rule: max 4 people per room
            int maxPeoplePerRoom = 4;
            int totalGuests = adults + kids;
            int maxCapacity = totalRooms * maxPeoplePerRoom;

            if (maxCapacity < totalGuests) {
                errorLabel.setText("Selected rooms cannot accommodate all guests.");
                return;
            }

            // Save to BookingSession
            BookingSession.standardRooms = standardRooms;
            BookingSession.deluxeRooms = deluxeRooms;
            BookingSession.premiumRooms = premiumRooms;
            BookingSession.suiteRooms = suiteRooms;

            BookingSession.adultCount = adults;
            BookingSession.kidCount = kids;

            BookingSession.checkInDate = checkInPicker.getValue().toString();
            BookingSession.checkOutDate = checkOutPicker.getValue().toString();

            // Optional: set roomType for pricing or summary, pick room type with max rooms
            int maxRoomCount = Math.max(Math.max(standardRooms, deluxeRooms), Math.max(premiumRooms, suiteRooms));
            if (maxRoomCount == 0) {
                BookingSession.roomType = "Standard Room";
            } else if (maxRoomCount == standardRooms) {
                BookingSession.roomType = "Standard Room";
            } else if (maxRoomCount == deluxeRooms) {
                BookingSession.roomType = "Deluxe Room";
            } else if (maxRoomCount == premiumRooms) {
                BookingSession.roomType = "Premium Room";
            } else {
                BookingSession.roomType = "Suite Room";
            }

            // Clear error
            errorLabel.setText("");

            // Navigate to Guest Details screen
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/guest_details.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Details");
            stage.show();

        } catch (NumberFormatException e) {
            errorLabel.setText("Please enter valid numbers for adults and kids.");
        } catch (Exception e) {
            errorLabel.setText("An unexpected error occurred: " + e.getMessage());
        }
    }

    @FXML
    public void goBack() {
        SceneManager.switchTo("welcome.fxml", "Welcome");
    }
}
