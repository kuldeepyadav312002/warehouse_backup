package com.warehouse.models;

public class WarehouseDistanceRequest {

    private double userLatitude; // User's latitude
    private double userLongitude; // User's longitude
    private String whouseAddress; // Warehouse address to be converted to lat/lon

    // Getters and Setters
    public double getUserLatitude() {
        return userLatitude;
    }

    public void setUserLatitude(double userLatitude) {
        this.userLatitude = userLatitude;
    }

    public double getUserLongitude() {
        return userLongitude;
    }

    public void setUserLongitude(double userLongitude) {
        this.userLongitude = userLongitude;
    }

    public String getWhouseAddress() {
        return whouseAddress;
    }

    public void setWhouseAddress(String whouseAddress) {
        this.whouseAddress = whouseAddress;
    }
}
