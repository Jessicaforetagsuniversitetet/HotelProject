package com.example.HotelProject.model;

//hotell rum och antal lediga
public class Room {

    private String roomType;
    private int available;

    //konstruktor används när vi skapar rum
    public Room(String roomType, int available) {
        this.roomType = roomType;
        this.available = available;
    }

    public String getRoomType() {

        return roomType; }

    public int getAvailable() {

        return available; }
}