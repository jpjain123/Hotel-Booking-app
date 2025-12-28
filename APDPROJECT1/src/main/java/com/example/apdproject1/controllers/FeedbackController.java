package com.example.apdproject1.controllers;

import com.example.apdproject1.database.BookingDAO;
import com.example.apdproject1.database.FeedbackDAO;
import com.example.apdproject1.utils.LoggerUtil;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FeedbackController {

    @FXML private TextField bookingIdField;
    @FXML private Label errorLabel;
    @FXML private TextArea commentField;
    @FXML private Slider ratingSlider;
    @FXML private Label thankYouLabel;

    @FXML
    public void submitFeedback(ActionEvent event) {
        String comment = commentField.getText().trim();
        int rating = (int) ratingSlider.getValue();

        String bookingIdText = bookingIdField.getText().trim();
        if (bookingIdText.isEmpty()) {
            errorLabel.setText("Booking ID is required.");
            return;
        }

        int bookingId;
        try {
            bookingId = Integer.parseInt(bookingIdText);
        } catch (NumberFormatException e) {
            errorLabel.setText("Invalid Booking ID format.");
            return;
        }

        if (!BookingDAO.bookingExists(bookingId)) {
            errorLabel.setText("No booking found with that ID.");
            return;
        }

        // Save feedback to DB
        FeedbackDAO.insertFeedback(bookingId, rating, comment);

        LoggerUtil.logger.info("Feedback submitted | Booking ID: " + bookingId + " | Rating: " + rating + " | Comment: " + comment);

        thankYouLabel.setText("Thank you for your feedback!");
        commentField.clear();
        ratingSlider.setValue(3);
        bookingIdField.clear();
        errorLabel.setText("");
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/apdproject1/views/welcome.fxml"));
            Stage stage = (Stage) bookingIdField.getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Welcome");
            stage.show();
        } catch (Exception e) {
            LoggerUtil.logger.severe("Error going back to welcome: " + e.getMessage());
        }
    }
}
