package com.example.apdproject1.model;

public class Room {
    private int roomID;
    private RoomType roomType;
    private int numberOfBeds;
    private float price;
    private String status;

    public Room(int roomID, RoomType roomType, int numberOfBeds, float price, String status) {
        this.roomID = roomID;
        this.roomType = roomType;
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.status = status;
    }

    // Getters and Setters
    public int getRoomID() { return roomID; }
    public void setRoomID(int roomID) { this.roomID = roomID; }

    public RoomType getRoomType() { return roomType; }
    public void setRoomType(RoomType roomType) { this.roomType = roomType; }

    public int getNumberOfBeds() { return numberOfBeds; }
    public void setNumberOfBeds(int numberOfBeds) { this.numberOfBeds = numberOfBeds; }

    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
