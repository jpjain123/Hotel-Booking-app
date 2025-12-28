package com.example.apdproject1.model;

public class Booking {
    private int bookingId;
    private int guestId;
    private String roomType;
    private int adults;
    private int kids;
    private double totalPrice;
    private double tax;
    private double finalPrice;
    private String checkIn;
    private String checkOut;

    public Booking(int bookingId, int guestId, String roomType, int adults, int kids,
                   double totalPrice, double tax, double finalPrice, String checkIn, String checkOut) {
        this.bookingId = bookingId;
        this.guestId = guestId;
        this.roomType = roomType;
        this.adults = adults;
        this.kids = kids;
        this.totalPrice = totalPrice;
        this.tax = tax;
        this.finalPrice = finalPrice;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public int getGuestId() { return guestId; }
    public String getRoomType() { return roomType; }
    public int getAdults() { return adults; }
    public int getKids() { return kids; }
    public double getTotalPrice() { return totalPrice; }
    public double getTax() { return tax; }
    public double getFinalPrice() { return finalPrice; }
    public String getCheckIn() { return checkIn; }
    public String getCheckOut() { return checkOut; }

    // Optionally add setters if needed
}
