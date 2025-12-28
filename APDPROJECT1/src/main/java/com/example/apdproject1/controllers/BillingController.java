package com.example.apdproject1.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import com.example.apdproject1.utils.LoggerUtil;

public class BillingController {

    @FXML
    private TextField reservationIdField;

    @FXML
    private TextField discountField;

    @FXML
    private Label amountLabel;

    @FXML
    private Label taxLabel;

    @FXML
    private Label totalAmountLabel;

    @FXML
    public void applyDiscount() {
        LoggerUtil.logger.info("Apply Discount clicked");
        // dummy logic (replace with real one)
        double amount = 200.0;
        double tax = 20.0;
        double discount = 0;

        try {
            discount = Double.parseDouble(discountField.getText());
        } catch (NumberFormatException e) {
            LoggerUtil.logger.warning("Invalid discount entered");
            discount = 0;
        }

        double discountedAmount = amount - (amount * discount / 100);
        double total = discountedAmount + tax;

        amountLabel.setText("$" + amount);
        taxLabel.setText("$" + tax);
        totalAmountLabel.setText("$" + String.format("%.2f", total));
    }

    @FXML
    public void printBill() {
        LoggerUtil.logger.info("Print Bill clicked");
        // Just log or show print logic later
    }

    @FXML
    public void confirmCheckout() {
        LoggerUtil.logger.info("Confirm Checkout clicked");
        // Release room, finalize checkout, store data
    }
}
