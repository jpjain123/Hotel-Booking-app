package com.example.apdproject1.model;

public class BookingWithGuest {
    private int bookingId;
    private String guestName;
    private String guestPhone;
    private String roomType;
    private String status;
    private String checkIn;
    private String checkOut;

    private int adults;
    private int kids;
    private double totalPrice;
    private double tax;
    private double finalPrice;

    public BookingWithGuest(int bookingId, String guestName, String guestPhone, String roomType, String status,
                            String checkIn, String checkOut, int adults, int kids,
                            double totalPrice, double tax, double finalPrice) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.guestPhone = guestPhone;
        this.roomType = roomType;
        this.status = status;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.adults = adults;
        this.kids = kids;
        this.totalPrice = totalPrice;
        this.tax = tax;
        this.finalPrice = finalPrice;
    }

    // Getters
    public int getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public String getGuestPhone() { return guestPhone; }
    public String getRoomType() { return roomType; }
    public String getStatus() { return status; }
    public String getCheckIn() { return checkIn; }
    public String getCheckOut() { return checkOut; }
    public int getAdults() { return adults; }
    public int getKids() { return kids; }
    public double getTotalPrice() { return totalPrice; }
    public double getTax() { return tax; }
    public double getFinalPrice() { return finalPrice; }

    // Setters
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public void setGuestPhone(String guestPhone) { this.guestPhone = guestPhone; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setCheckIn(String checkIn) { this.checkIn = checkIn; }
    public void setCheckOut(String checkOut) { this.checkOut = checkOut; }
    public void setAdults(int adults) { this.adults = adults; }
    public void setKids(int kids) { this.kids = kids; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }
    public void setTax(double tax) { this.tax = tax; }
    public void setFinalPrice(double finalPrice) { this.finalPrice = finalPrice; }
}
