package com.example.apdproject1.controllers;

import com.example.apdproject1.database.BookingDAO;
import com.example.apdproject1.model.BookingWithGuest;
import com.example.apdproject1.utils.LoggerUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.example.apdproject1.utils.SceneManager;


public class AdminDashboardController {

    @FXML private TextField searchField;
    @FXML private TableView<BookingWithGuest> guestTable;
    @FXML private TableColumn<BookingWithGuest, String> idCol;
    @FXML private TableColumn<BookingWithGuest, String> nameCol;
    @FXML private TableColumn<BookingWithGuest, String> phoneCol;
    @FXML private TableColumn<BookingWithGuest, String> checkinCol;
    @FXML private TableColumn<BookingWithGuest, String> checkoutCol;

    private ObservableList<BookingWithGuest> bookingList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        LoggerUtil.logger.info("Admin dashboard initialized.");

        idCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(cellData.getValue().getBookingId())));
        nameCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getGuestName()));
        phoneCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getGuestPhone()));
        checkinCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getCheckIn()));
        checkoutCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(
                cellData.getValue().getCheckOut()));

        loadBookings();
    }

    private void loadBookings() {
        bookingList.setAll(BookingDAO.getAllBookingsForAdmin());
        guestTable.setItems(bookingList);
    }

    @FXML
    public void searchGuest(ActionEvent event) {
        String search = searchField.getText().trim().toLowerCase();
        ObservableList<BookingWithGuest> filtered = FXCollections.observableArrayList();

        for (BookingWithGuest b : bookingList) {
            if (b.getGuestName().toLowerCase().contains(search) || b.getGuestPhone().toLowerCase().contains(search)) {
                filtered.add(b);
            }
        }
        guestTable.setItems(filtered);
    }

    @FXML
    public void checkoutGuest(ActionEvent event) {
        BookingWithGuest selected = guestTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Guest " + selected.getGuestName() + " checked out!", ButtonType.OK);
            alert.showAndWait();
            LoggerUtil.logger.info("Checked out booking ID: " + selected.getBookingId());
        }
    }

    @FXML
    public void cancelBooking(ActionEvent event) {
        BookingWithGuest selected = guestTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            BookingDAO.cancelBooking(selected.getBookingId());
            loadBookings();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Select a booking to cancel.", ButtonType.OK);
            alert.showAndWait();
        }
    }

    @FXML
    public void modifyBooking(ActionEvent event) {
        BookingWithGuest selected = guestTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/apdproject1/views/edit_booking.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                stage.setTitle("Modify Booking");

                // Pass booking to edit controller
                EditBookingController controller = loader.getController();
                controller.setBooking(selected);

                // Refresh admin table after closing edit window
                stage.setOnHidden(e -> loadBookings());

                stage.show();
            } catch (Exception e) {
                LoggerUtil.logger.severe("Failed to open modify booking window: " + e.getMessage());
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Select a booking to modify.", ButtonType.OK);
            alert.showAndWait();
        }
    }
    @FXML
    public void handleLogout(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/apdproject1/views/welcome.fxml"));
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Welcome");
            stage.show();
        } catch (Exception e) {
            LoggerUtil.logger.severe("Error navigating to welcome: " + e.getMessage());
        }
    }
    @FXML
    public void viewAllFeedbacks(ActionEvent event) {
        SceneManager.switchTo("feedback_admin.fxml", "View Feedbacks");
    }



}
