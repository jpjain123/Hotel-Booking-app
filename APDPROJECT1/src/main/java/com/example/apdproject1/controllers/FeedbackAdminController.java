package com.example.apdproject1.controllers;

import com.example.apdproject1.database.FeedbackDAO;
import com.example.apdproject1.model.Feedback;
import com.example.apdproject1.utils.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FeedbackAdminController {

    @FXML private TableView<Feedback> feedbackTable;
    @FXML private TableColumn<Feedback, String> idCol;
    @FXML private TableColumn<Feedback, String> bookingIdCol;
    @FXML private TableColumn<Feedback, String> ratingCol;
    @FXML private TableColumn<Feedback, String> commentCol;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(data.getValue().getFeedbackID())));
        bookingIdCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(data.getValue().getReservationID())));
        ratingCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                String.valueOf(data.getValue().getRating())));
        commentCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getComments()));

        ObservableList<Feedback> feedbackList = FXCollections.observableArrayList(FeedbackDAO.getAllFeedbacks());
        feedbackTable.setItems(feedbackList);
    }

    @FXML
    public void goBack() {
        SceneManager.switchTo("admin_dashboard.fxml", "Admin Dashboard");
    }
}
