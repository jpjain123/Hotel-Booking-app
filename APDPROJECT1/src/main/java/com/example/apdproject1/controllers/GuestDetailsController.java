package com.example.apdproject1.controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import com.example.apdproject1.utils.LoggerUtil;
import com.example.apdproject1.model.BookingSession;
import com.example.apdproject1.database.GuestDAO;
import javafx.collections.FXCollections;

import java.io.IOException;

public class GuestDetailsController {

    @FXML private ComboBox<String> titleComboBox;
    @FXML private TextField firstNameField;
    @FXML private TextField middleNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField cityField;
    @FXML private TextField provinceField;
    @FXML private TextField countryField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;
    @FXML private Label roomSummaryLabel;

    @FXML
    public void initialize() {
        // Populate title combo box with options
        titleComboBox.setItems(FXCollections.observableArrayList("Mr.", "Mrs.", "Ms.", "Dr.", "Prof."));

        roomSummaryLabel.setText(
                "Rooms booked | Adults: " + BookingSession.adultCount +
                        " | Kids: " + BookingSession.kidCount
        );
    }

    @FXML
    public void submitGuestDetails(ActionEvent event) {
        String title = titleComboBox.getValue();
        String firstName = firstNameField.getText().trim();
        String middleName = middleNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String city = cityField.getText().trim();
        String province = provinceField.getText().trim();
        String country = countryField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        // Basic validation for required fields
        if (title == null || title.isEmpty() ||
                firstName.isEmpty() || lastName.isEmpty() ||
                city.isEmpty() || province.isEmpty() || country.isEmpty() ||
                phone.isEmpty() || email.isEmpty() || address.isEmpty()) {

            LoggerUtil.logger.warning("Guest details incomplete. Please fill all required fields.");
            return;
        }

        // Save guest info in BookingSession (concatenate full name)
        BookingSession.guestName = title + " " + firstName +
                (middleName.isEmpty() ? " " : " " + middleName + " ") +
                lastName;
        BookingSession.guestPhone = phone;
        BookingSession.guestEmail = email;
        BookingSession.guestAddress = address;

        // ** Save all individual guest details as well **
        BookingSession.title = title;
        BookingSession.firstName = firstName;
        BookingSession.middleName = middleName;
        BookingSession.lastName = lastName;
        BookingSession.city = city;
        BookingSession.province = province;
        BookingSession.country = country;

        // Insert guest into DB
        int guestId = GuestDAO.insertGuest(title, firstName, middleName, lastName,
                city, province, country,
                phone, email, address);

        if (guestId == -1) {
            LoggerUtil.logger.severe("Failed to insert guest in database.");
            return;
        }

        BookingSession.bookingId = guestId;

        LoggerUtil.logger.info("Guest Info saved with ID " + guestId);

        // Navigate to review page
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/review.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Review Booking");
            stage.show();
        } catch (IOException e) {
            LoggerUtil.logger.severe("Error loading review.fxml: " + e.getMessage());
        }
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/roomselection.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Room Selection");
            stage.show();
        } catch (IOException e) {
            LoggerUtil.logger.severe("Error returning to roomselection.fxml: " + e.getMessage());
        }
    }
}
