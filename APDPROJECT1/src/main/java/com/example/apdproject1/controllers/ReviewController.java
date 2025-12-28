package com.example.apdproject1.controllers;

import com.example.apdproject1.model.BookingSession;
import com.example.apdproject1.utils.LoggerUtil;
import com.example.apdproject1.database.GuestDAO;
import com.example.apdproject1.database.BookingDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class ReviewController {

    @FXML
    private Label guestDetailsLabel;

    @FXML
    private Label roomDetailsLabel;

    @FXML
    public void initialize() {
        // Build full name properly
        String fullName = BookingSession.title + " " + BookingSession.firstName +
                (BookingSession.middleName == null || BookingSession.middleName.isEmpty() ? " " : " " + BookingSession.middleName + " ") +
                BookingSession.lastName;

        // Prepare guest info display
        String guestInfo = "Guest Details:\n" +
                "Name: " + fullName.trim() + "\n" +
                "City: " + BookingSession.city + "\n" +
                "Province: " + BookingSession.province + "\n" +
                "Country: " + BookingSession.country + "\n" +
                "Phone: " + BookingSession.guestPhone + "\n" +
                "Email: " + BookingSession.guestEmail + "\n" +
                "Address: " + BookingSession.guestAddress;

        guestDetailsLabel.setText(guestInfo);

        // Calculate price components
        double basePrice = switch (BookingSession.roomType) {
            case "Deluxe Room" -> 100;
            case "Premium Room" -> 150;
            case "Suite Room" -> 200;
            case "Standard Room" -> 80;
            default -> 0;
        };

        double adultPrice = BookingSession.adultCount * 50;
        double kidPrice = BookingSession.kidCount * 25;
        double subtotal = basePrice + adultPrice + kidPrice;
        double gst = subtotal * 0.05;   // example GST 5%
        double hst = subtotal * 0.08;   // example HST 8%
        double total = subtotal + gst + hst;

        // Prepare room and price details display
        String roomInfo = "Booking Details:\n" +
                "Room Type: " + BookingSession.roomType + "\n" +
                "Adults: " + BookingSession.adultCount + "\n" +
                "Kids: " + BookingSession.kidCount + "\n" +
                "Check-in: " + BookingSession.checkInDate + "\n" +
                "Check-out: " + BookingSession.checkOutDate + "\n\n" +
                String.format("Rates:\nBase Price: $%.2f\nAdults: $%.2f\nKids: $%.2f\n", basePrice, adultPrice, kidPrice) +
                String.format("GST (5%%): $%.2f\nHST (8%%): $%.2f\n", gst, hst) +
                String.format("Total Price: $%.2f", total);

        roomDetailsLabel.setText(roomInfo);

        // Save the total price in session if needed
        BookingSession.totalPrice = total;
    }


    @FXML
    public void confirmBooking(ActionEvent event) {
        LoggerUtil.logger.info("User confirmed booking.");

        try {
            int guestId = GuestDAO.insertGuest(
                    BookingSession.title,
                    BookingSession.firstName,
                    BookingSession.middleName,
                    BookingSession.lastName,
                    BookingSession.city,
                    BookingSession.province,
                    BookingSession.country,
                    BookingSession.guestPhone,
                    BookingSession.guestEmail,
                    BookingSession.guestAddress
            );

            // Calculate GST and HST (example rates)
            double gst = BookingSession.totalPrice * 0.05;  // 5% GST
            double hst = BookingSession.totalPrice * 0.08;  // 8% HST
            double totalTax = gst + hst;

            // Calculate final total including tax
            double finalTotal = BookingSession.totalPrice + totalTax;

            // Pass combined tax (totalTax), not separate GST and HST
            int bookingId = BookingDAO.insertBooking(
                    guestId,
                    BookingSession.roomType,
                    BookingSession.adultCount,
                    BookingSession.kidCount,
                    BookingSession.totalPrice,
                    totalTax,       // Combined tax
                    finalTotal,
                    BookingSession.checkInDate,
                    BookingSession.checkOutDate
            );

            BookingSession.bookingId = bookingId;

            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/confirmation.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Booking Confirmed");
            stage.show();

        } catch (Exception e) {
            LoggerUtil.logger.severe("Error during booking confirmation: " + e.getMessage());
        }
    }

    @FXML
    public void goBack(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/apdproject1/views/guest_details.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Edit Guest Info");
            stage.show();
        } catch (Exception e) {
            LoggerUtil.logger.severe("Error navigating back: " + e.getMessage());
        }
    }
}
