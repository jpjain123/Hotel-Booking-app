package com.example.apdproject1.model;

public class BookingSession {
    public static String roomType;
    public static int adultCount;
    public static int kidCount;

    // Old guest info (you may keep or replace guestName if splitting into first/last etc.)
    public static String guestName;
    public static String guestPhone;
    public static String guestEmail;
    public static String guestAddress;

    // New detailed guest info fields
    public static String title;
    public static String firstName;
    public static String middleName;
    public static String lastName;
    public static String city;
    public static String province;
    public static String country;

    public static double totalPrice;
    public static int bookingId;
    public static String checkInDate;
    public static String checkOutDate;

    // Room counts
    public static int standardRooms;
    public static int deluxeRooms;
    public static int premiumRooms;
    public static int suiteRooms;
}
