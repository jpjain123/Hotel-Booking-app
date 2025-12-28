package com.example.apdproject1.controllers;

import com.example.apdproject1.database.BookingDAO;
import com.example.apdproject1.model.BookingWithGuest;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EditBookingController {

    @FXML private TextField guestNameField;
    @FXML private TextField phoneField;
    @FXML private ComboBox<String> roomTypeBox;
    @FXML private Spinner<Integer> adultsSpinner;
    @FXML private Spinner<Integer> kidsSpinner;
    @FXML private TextField totalPriceField;
    @FXML private TextField taxField;
    @FXML private TextField finalPriceField;
    @FXML private DatePicker checkInDate;
    @FXML private DatePicker checkOutDate;

    private BookingWithGuest booking;

    @FXML
    public void initialize() {
        roomTypeBox.getItems().addAll("Standard", "Deluxe", "Premium");

        adultsSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
        kidsSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 0));
    }

    public void setBooking(BookingWithGuest booking) {
        this.booking = booking;

        guestNameField.setText(booking.getGuestName());
        phoneField.setText(booking.getGuestPhone());
        roomTypeBox.setValue(booking.getRoomType());
        adultsSpinner.getValueFactory().setValue(booking.getAdults());
        kidsSpinner.getValueFactory().setValue(booking.getKids());
        totalPriceField.setText(String.valueOf(booking.getTotalPrice()));
        taxField.setText(String.valueOf(booking.getTax()));
        finalPriceField.setText(String.valueOf(booking.getFinalPrice()));

        if (booking.getCheckIn() != null) {
            checkInDate.setValue(java.time.LocalDate.parse(booking.getCheckIn()));
        }
        if (booking.getCheckOut() != null) {
            checkOutDate.setValue(java.time.LocalDate.parse(booking.getCheckOut()));
        }
    }

    @FXML
    public void saveChanges() {
        booking.setGuestName(guestNameField.getText());
        booking.setGuestPhone(phoneField.getText());
        booking.setRoomType(roomTypeBox.getValue());
        booking.setAdults(adultsSpinner.getValue());
        booking.setKids(kidsSpinner.getValue());

        try {
            booking.setTotalPrice(Double.parseDouble(totalPriceField.getText()));
            booking.setTax(Double.parseDouble(taxField.getText()));
            booking.setFinalPrice(Double.parseDouble(finalPriceField.getText()));
        } catch (NumberFormatException e) {
            showAlert("Invalid price input", "Please enter valid numbers for price, tax, and final price.");
            return;
        }

        if (checkInDate.getValue() != null) {
            booking.setCheckIn(checkInDate.getValue().toString());
        }
        if (checkOutDate.getValue() != null) {
            booking.setCheckOut(checkOutDate.getValue().toString());
        }

        BookingDAO.updateBooking(booking);

        showAlert("Success", "Booking updated successfully.");
        // Optionally close window or refresh table in parent controller
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
