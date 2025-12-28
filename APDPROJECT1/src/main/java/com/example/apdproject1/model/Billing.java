package com.example.apdproject1.model;

public class Billing {
    private int billID;
    private int reservationID;
    private float amount;
    private float tax;
    private float totalAmount;
    private float discount;

    public Billing(int billID, int reservationID, float amount, float tax, float discount) {
        this.billID = billID;
        this.reservationID = reservationID;
        this.amount = amount;
        this.tax = tax;
        this.discount = discount;
        this.totalAmount = (amount + tax) - discount;
    }

    // Getters and Setters
    public int getBillID() { return billID; }
    public void setBillID(int billID) { this.billID = billID; }

    public int getReservationID() { return reservationID; }
    public void setReservationID(int reservationID) { this.reservationID = reservationID; }

    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }

    public float getTax() { return tax; }
    public void setTax(float tax) { this.tax = tax; }

    public float getDiscount() { return discount; }
    public void setDiscount(float discount) { this.discount = discount; }

    public float getTotalAmount() { return totalAmount; }
    public void setTotalAmount(float totalAmount) { this.totalAmount = totalAmount; }
}
